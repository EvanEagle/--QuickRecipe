package com.myproject.cookingsystem.manager;

// import java.nio.channels.ScatteringByteChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
// import java.util.Scanner;

import com.myproject.cookingsystem.cuisine.AbstractCuisine;
import com.myproject.cookingsystem.cuisine.ChineseCuisine;
import com.myproject.cookingsystem.cuisine.CuisineType;
import com.myproject.cookingsystem.cuisine.JapaneseCuisine;
import com.myproject.cookingsystem.cuisine.WesternCuisine;
import com.myproject.cookingsystem.model.Recipe;

/**
 * RecipeManager是整個專案的大腦, 管理所有的搜尋/邏輯功能
 */
public class RecipeManager {

    private List<Recipe> favoriteRecipes = new ArrayList<>();
    private Map<String, AbstractCuisine> cuisineMap;
    private Map<String, Integer> typeScoreMap = new HashMap<>();

    public List<Recipe> getFavoriteRecipes() {
        return favoriteRecipes;
    }

    public RecipeManager() {

        cuisineMap = new LinkedHashMap<>();
        cuisineMap.put("中式料理", new ChineseCuisine());
        cuisineMap.put("日式料理", new JapaneseCuisine());
        cuisineMap.put("西式料理", new WesternCuisine());

    }

    // (關鍵)清單選項1: 取得所有食譜
    public List<Recipe> getAllRecipes() {
        List<Recipe> allRecipes = new ArrayList<>();

        for (CuisineType cuisineType : cuisineMap.values()) {
            allRecipes.addAll(cuisineType.getRecipes());
        }

        return allRecipes;
    }

    /**
     * 清單選項2: 依烹調時間搜尋食譜
     */
    public List<Recipe> searchByCookingTime(int maxTime) {
        List<Recipe> foundRecipes = new ArrayList<>();

        for (AbstractCuisine cuisine : cuisineMap.values()) {

            for (Recipe recipe : cuisine.getRecipes()) {
                if (recipe.getCookingTime() <= maxTime) {
                    foundRecipes.add(recipe);
                }
            }
        }
        foundRecipes.sort(Comparator.comparingInt(Recipe::getCookingTime));

        return foundRecipes;
    }

    /**
     * 清單選項3: 依關鍵字搜尋食譜
     */
    public List<Recipe> searchByKeyword(String keyword) {
        List<Recipe> result = new ArrayList<>();

        keyword = keyword.trim();

        for (Recipe recipe : getAllRecipes()) {

            boolean matched = false;

            for (String key : recipe.getKeywords()) {
                if (key.contains(keyword)) { // 為什麼使用contains -> 使用者輸入"蛋",也可以搜尋的到雞蛋
                    matched = true;
                    break; // 找到符合關鍵字的食譜就不用再找了,使用break一道菜搜尋一次就夠,避免重複加入
                }
            }

            if (!matched) {
                for (String recipe2 : recipe.getIngredients()) {
                    if (recipe2.contains(keyword)) {
                        matched = true;
                        break;
                    }
                }
            }
            if (matched) {
                result.add(recipe);
            }
        }
        return result;
    }

    /**
     * 清單選項4: 依料理類型搜尋食譜
     */
    public List<Recipe> searchByCuisineType(String type) {

        AbstractCuisine cuisine = cuisineMap.get(type);

        if (cuisine == null) {
            System.out.println("找不到此料理類型");
            return new ArrayList<>();
        }

        List<Recipe> recipes = cuisine.getRecipes();

        if (recipes.isEmpty()) {
            System.out.println("此類型目前沒有食譜");
            return new ArrayList<>();
        }
        for (int i = 0; i < recipes.size(); i++) {
            System.out.println((i + 1) + ". " + recipes.get(i).getName());
        }
        return recipes;
    }

    /**
     * (關鍵)清單選項5的新增食譜方法
     */
    public void addRecipeToCuisine(String cuisineName, Recipe recipe) {
        for (CuisineType cuisine : cuisineMap.values()) {
            if (cuisine.getCuisineName().equals(cuisineName)) {
                cuisine.addRecipe(recipe);
                return;
            }
        }
    }

    /**
     * 顯示該類型所有食譜
     */
    public List<Recipe> showRecipesByCuisine(String type) {

        AbstractCuisine cuisine = cuisineMap.get(type);

        List<Recipe> recipes = cuisine.getRecipes();

        for (int i = 0; i < recipes.size(); i++) {
            System.out.println((i + 1) + ". " + recipes.get(i).getName());
        }
        return recipes;
    }

    public void removeRecipe(String type, int id) {

        AbstractCuisine cuisine = cuisineMap.get(type);

        List<Recipe> recipes = cuisine.getRecipes();

        if (id < 1 || id > recipes.size()) {
            System.out.println("你選擇的編號不存在,請重新選擇");
            return;
        }

        String removeName = recipes.get(id - 1).getName();
        recipes.remove(id - 1);
        System.out.println("已成功刪除料理「" + removeName + "」\n");
    }

    public Recipe getRecipe(String type, int id) {

        AbstractCuisine cuisine = cuisineMap.get(type);

        List<Recipe> recipes = cuisine.getRecipes();

        if (id < 1 || id > recipes.size()) {
            return null;
        }
        return recipes.get(id - 1);
    }

    public boolean addFavoriteRecipes(Recipe recipe) {
        if (favoriteRecipes.contains(recipe)) {
            System.out.println("此料理已經在收藏清單囉！\n");
            return false;
        } else {
            favoriteRecipes.add(recipe);
            System.out.println("已收藏「" + recipe.getName() + "」\n");
            return true;
        }

    }

    public void removeFavorite(int id) {
        if (id < 1 || id > favoriteRecipes.size()) {
            System.out.println("你選擇的編號不存在,請重新選擇");
            return;
        }

        String removeName = favoriteRecipes.get(id - 1).getName();
        favoriteRecipes.remove(id - 1);
        System.out.println("已成功刪除料理「" + removeName + "」\n");
    }

    /**
     * 每次查看詳情時呼叫，累積權重
     */
    public void trackUserInterest(String type) {
        // 如果類別還沒在 Map 裡，給 0 分，然後 +1
        typeScoreMap.put(type, typeScoreMap.getOrDefault(type, 0) + 1);
        System.out.println("[系統側寫] 使用者對 " + type + " 的興趣提升了！");
    }

    public List<Recipe> getPersonalizedRecommendations() {
        List<Recipe> recommended = new ArrayList<>();

        // 1. 找到分數最高的類型 (這就是你的加權邏輯)
        String topType = getTopInterestType();

        if (topType == null) {
            // 冷啟動：隨機抓 3 道
            return getRandomRecipes(3);
        }

        // 2. 獲取該類型的清單並打亂順序 (使用 Collections.shuffle)
        List<Recipe> candidates = new ArrayList<>(cuisineMap.get(topType).getRecipes());
        Collections.shuffle(candidates);

        // 3. 取前 3 道
        for (int i = 0; i < Math.min(3, candidates.size()); i++) {
            recommended.add(candidates.get(i));
        }
        return recommended;
    }

    private String getTopInterestType() {
        // 1. 防禦性規劃：如果 Map 是空的（使用者還沒看過任何食譜），直接回傳 null
        if (typeScoreMap.isEmpty()) {
            return null;
        }

        String topType = null;
        int maxScore = -1; // 設為 -1，確保第一個遇到的分數 (至少為 1) 就能把它換掉

        // 2. 遍歷 Map 裡的每一個「記帳項目」
        // Entry 代表一個「Key-Value 對」（例如：中式料理 = 5）
        for (Map.Entry<String, Integer> entry : typeScoreMap.entrySet()) {

            // 3. 打擂台邏輯：如果當前的分數比目前紀錄的最高分還高
            if (entry.getValue() > maxScore) {
                maxScore = entry.getValue(); // 更新最高分
                topType = entry.getKey(); // 記住這個英雄的名字（類型）
            }
        }

        return topType; // 最後回傳最強的那個類型
    }

    /**
     * 隨機推薦指定數量的食譜 (用於冷啟動)
     */
    private List<Recipe> getRandomRecipes(int count) {
        List<Recipe> allRecipes = new ArrayList<>();

        // 1. 收集：把所有類型的食譜通通倒進大籃子裡
        for (AbstractCuisine cuisine : cuisineMap.values()) {
            allRecipes.addAll(cuisine.getRecipes());
        }

        // 2. 防禦性規劃：如果籃子是空的，直接回傳空清單
        if (allRecipes.isEmpty()) {
            return allRecipes;
        }

        // 3. 隨機化：使用 Java 內建工具把籃子裡的順序「洗牌」
        // 這就像是抽籤前先搖一搖籤筒
        Collections.shuffle(allRecipes);

        // 4. 截取：從洗牌後的籃子裡拿出前 count 個
        // 使用 Math.min 是為了防止要求的數量比總數還多 (預防遭遇戰)
        int limit = Math.min(count, allRecipes.size());
        return new ArrayList<>(allRecipes.subList(0, limit));
    }

    /**
     * 檢查使用者是否有任何瀏覽紀錄（用於判斷顯示「個人化」或「今日精選」）
     */
    public boolean hasUserInterests() {
        // 只要 Map 不是空的，就代表有興趣紀錄
        return !typeScoreMap.isEmpty();
    }

    public String findTypeByRecipe(Recipe target) {
        // 1. 遍歷 Map 裡所有的 Entry (包含 Key:類型 和 Value:料理類別)
        for (Map.Entry<String, AbstractCuisine> entry : cuisineMap.entrySet()) {

            // 2. 從該料理類別中取得食譜清單
            List<Recipe> recipes = entry.getValue().getRecipes();

            // 3. 檢查這份清單裡是否有我們要找的那道菜
            // 利用 List.contains() 或直接比對物件
            if (recipes.contains(target)) {
                return entry.getKey(); // 找到了，回傳類型名稱 (例如 "中式料理")
            }
        }
        return null; // 防禦性規劃：萬一真的找不到
    }
}