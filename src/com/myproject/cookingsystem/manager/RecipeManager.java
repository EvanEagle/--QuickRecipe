package com.myproject.cookingsystem.manager;

// import java.nio.channels.ScatteringByteChannel;
import java.util.ArrayList;
import java.util.Comparator;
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


//RecipeManager是整個專案的大腦, 管理所有的搜尋/邏輯功能
public class RecipeManager { 
    
    // private List<CuisineType> cuisines = new ArrayList<>();
    private Map<String, AbstractCuisine> cuisineMap; 


    public RecipeManager() {

        cuisineMap = new LinkedHashMap<>();
        cuisineMap.put("中式料理", new ChineseCuisine());
        cuisineMap.put("日式料理", new JapaneseCuisine());
        cuisineMap.put("西式料理", new WesternCuisine());
        
    }
   

    //(關鍵)清單選項1: 取得所有食譜
    public List<Recipe> getAllRecipes() {
        List<Recipe> allRecipes = new ArrayList<>();

        for (CuisineType cuisineType : cuisineMap.values()) {
            allRecipes.addAll(cuisineType.getRecipes());
        }

        return allRecipes;
    }

    //清單選項2: 依烹調時間搜尋食譜
    public List<Recipe> searchByCookingTime(int maxTime) {
        List<Recipe> foundRecipes = new ArrayList<>();

        for (AbstractCuisine cuisine : cuisineMap.values()) {

            for (Recipe recipe : cuisine.getRecipes()) {
                if (recipe.getCookingTime() <= maxTime) {
                    foundRecipes.add(recipe);
                }
            }
        }
        foundRecipes.sort(Comparator.comparingInt(Recipe :: getCookingTime));

        return foundRecipes;
    }
        
    

    //清單選項3: 依關鍵字搜尋食譜
    public List<Recipe> searchByKeyword(String keyword) {
        List<Recipe> result = new ArrayList<>();

        keyword = keyword.trim();

        for (Recipe recipe : getAllRecipes()) { 
            
            boolean matched = false;

            for (String key : recipe.getKeywords()) {
                if (key.contains(keyword)) { //為什麼使用contains -> 使用者輸入"蛋",也可以搜尋的到雞蛋
                    matched = true;
                    break; //找到符合關鍵字的食譜就不用再找了,使用break一道菜搜尋一次就夠,避免重複加入
                }
            }

            if (!matched) {
                for (String recipe2 : recipe.getIngredients()) {
                    if(recipe2.contains(keyword)) {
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

    //清單選項4: 依料理類型搜尋食譜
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
        for (int i = 0 ; i < recipes.size() ; i++) {
            System.out.println((i + 1) + ". " + recipes.get(i).getName());
        }
        return recipes;
    }

    //(關鍵)清單選項5的新增食譜方法
    public void addRecipeToCuisine(String cuisineName, Recipe recipe) {
        for (CuisineType cuisine : cuisineMap.values()) {
            if (cuisine.getCuisineName().equals(cuisineName)) {
                cuisine.addRecipe(recipe);
                return;
            }
        }
        // AbstractCuisine cuisine = cuisineMap.get(cuisineName);
        // if (cuisine != null) {
        //     cuisine.addRecipe(recipe);
        // }
    }

    //顯示該類型所有食譜
    public List<Recipe> showRecipesByCuisine(String type) {

        AbstractCuisine cuisine = cuisineMap.get(type);

        List<Recipe> recipes = cuisine.getRecipes();

        for (int i = 0; i < recipes.size() ; i++) {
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
        
        String removName = recipes.get(id - 1).getName();
        recipes.remove(id - 1);
        System.out.println("已成功刪除料理「" + removName + "」");       
    }

    public Recipe getRecipe(String type, int id) {

        AbstractCuisine cuisine = cuisineMap.get(type);

        List<Recipe> recipes = cuisine.getRecipes();

        if (id < 1 || id > recipes.size()) {
            return null;
        }
        return recipes.get(id - 1);
    }
}


