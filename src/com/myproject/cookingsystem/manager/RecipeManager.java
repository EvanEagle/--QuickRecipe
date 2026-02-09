package com.myproject.cookingsystem.manager;

// import java.nio.channels.ScatteringByteChannel;
import java.util.ArrayList;
import java.util.HashMap;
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

        cuisineMap = new HashMap<>();

        cuisineMap.put("中式料理", new ChineseCuisine());
        cuisineMap.put("日式料理", new JapaneseCuisine());
        cuisineMap.put("西式料理", new WesternCuisine());

        initDefaultRecipes();
        
    }
    //食譜:
    public void initDefaultRecipes() {

        //中式1:
        cuisineMap.get("中式料理").addRecipe(
            new Recipe
                ("番茄炒蛋" ,
                15 , 
                List.of("番茄","雞蛋", "蔥花", "薑末") , 
                List.of("番茄醬", "水", "糖", "鹽") ,
                List.of("將雞蛋加鹽巴調味並打散", 
                        "將打好的雞蛋炒拌至７分熟", 
                        "加入薑末爆香", 
                        "加入番茄", 
                        "依照個人喜好加入調味", 
                        "加入少許的水", 
                        "將番茄悶至熟軟熟透", 
                        "將蛋加入炒拌至入味並撒上蔥花即可上桌"),
                List.of("中式", "蛋料理", "家常菜", "下飯", "簡單")));
        //中式2:
        cuisineMap.get("中式料理").addRecipe(
            new Recipe(
                "麻婆豆腐", 
                15, 
                List.of("盒裝豆腐", "豬絞肉", "蔥", "蒜末", "薑末"), 
                List.of("紅辣椒醬", "醬油", "白砂糖", "水", "太白粉水", "香油", "花椒粉"), 
                List.of("豆腐切丁，蔥切花，備用", 
                        "熱鍋，倒入少許油，先以小火爆香蒜末、薑末，再放入豬絞肉炒熟",
                        "加入紅辣椒醬炒香後加入醬油、白砂糖，水，待燒開後放入豆腐丁略煮滾",
                        "煮滾後開小火，邊慢慢淋入太白粉水，邊搖晃鍋子，使太白粉水，邊搖晃鍋子，使太白粉水均勻散布",
                        "以鍋鏟輕推，勿使豆腐破爛，加入香油即可裝盤，再灑上蔥花及花椒粉即可"), 
                List.of("豆腐", "中式", "家常菜", "下飯", "簡單"))
        );
        //中式3:
        cuisineMap.get("中式料理").addRecipe(
            new Recipe(
                "紅燒豆腐", 
                10, 
                List.of("板豆腐", "香菇", "紅蘿蔔絲", "芹菜段"), 
                List.of("醬油", "醬油膏"), 
                List.of("板豆腐洗淨瀝乾、切厚片，備用", 
                        "熱鍋，加入２大匙油，再將板豆腐片放入鍋中，煎至兩面微焦後加入香菇絲炒香，再放入紅蘿蔔絲炒香", 
                        "鍋中續放入所有調味料、水拌勻，煮約１分鐘後再加入芹菜鍛燒煮至所有食材入味即可起鍋"), 
                List.of("素食", "簡單快速", "家常菜", "豆腐")));

        //中式4:
        cuisineMap.get("中式料理").addRecipe(
            new Recipe(
                "洋蔥煎肉餅", 
                10, 
                List.of("豬絞肉", "洋蔥末", "蔥花", "薑末"), 
                List.of("鹽", "細砂糖", "黑胡椒粉", "米酒", "太白粉", "番茄醬"), 
                List.of("豬絞肉放入鋼盆中，加入鹽攪拌至有黏性", 
                        "做法１加入洋蔥末、蔥花及薑末拌勻，再加入細砂糖、黑胡椒、米酒及太白粉攪拌至均勻", 
                        "將拌好的豬絞肉平分成約拳頭大小，並整形成圓餅形", 
                        "平底鍋中倒入２大匙的沙拉油，將肉餅排入鍋中，蓋上鍋蓋，以小火煎至兩面微焦香",
                        "煎熟後取出盛盤，沾番茄醬食用即可"), 
                List.of("早餐", "點心", "簡單快速","豬肉")));

        //中式5:
        cuisineMap.get("中式料理").addRecipe(
            new Recipe(
                "香蔥煎蛋", 
                8, 
                List.of("蛋", "蔥"), 
                List.of("香油", "鹽", "二砂糖", "胡椒鹽"), 
                List.of("蔥去頭，切成細蔥花", 
                        "蔥倒入香油、鹽、二砂糖、胡椒鹽，攪拌均勻後，打入蛋", 
                        "熱鍋下油，將蛋稍微打散後下鍋",
                        "中火稍微搖晃煎在底部攪拌至定型(約３分鐘)",
                        "翻面煎，定型後再晃動煎１分鐘煎熟即可"), 
                        List.of("家常菜", "蛋料理", "簡單快速")));
        

        //日式1:   
        cuisineMap.get("日式料理").addRecipe(
            new Recipe(
                "日式炒烏龍麵",
                15,
                List.of("生烏龍麵", "豬肉片/雞腿肉塊(去皮去骨)", "洋蔥絲", "紅蘿蔔絲", "鮮香菇片" ,"小白菜", "柴魚片/蔥花"),
                List.of("醬油", "味琳", "清酒", "柴魚高湯", "烏醋", "黑胡椒"), 
                List.of("起平底鍋放入肉類、蔬菜料，少許油拌炒均勻",
                        "倒入醬油、味琳、清酒(比例3:2:2)、柴魚高湯煮勻",
                        "放入烏龍麵，蓋鍋中火悶煮軟爛數分鐘，讓麵條吸附醬汁",
                        "加入小白菜拌勻",
                        "煮到湯濃稠即可起鍋"), 
                List.of("烏龍麵", "日式", "簡單快速","Q彈口感")));

        //日式2:
        cuisineMap.get("日式料理").addRecipe(
            new Recipe(
                "日式炸豬排", 
                25, 
                List.of("豬里肌", "低筋麵粉", "麵包粉"), 
                List.of("鹽巴", "黑胡椒", "日式豬排醬", "蛋液"), 
                List.of("取豬里肌肉去筋膜拍扁", 
                        "撒上鹽巴、黑胡椒，沾裹低筋麵粉、蛋液、麵包粉", 
                        "起150度油鍋，放入豬里肌炸熟", 
                        "豬里肌炸熟後，取出切條", 
                        "淋上日式豬排醬即可"), 
                List.of("炸物", "日式", "酥脆", "豬肉", "里肌")));

        //日式3:
        cuisineMap.get("日式料理").addRecipe(
            new Recipe(
                "玉子燒", 
                10, 
                List.of("雞蛋"), 
                List.of("味醂", "鹽", "油"), 
                List.of("將雞蛋分別打入碗中，確認無壞蛋後混合", 
                        "加入味醂和鹽，攪拌均勻", 
                        "平底鍋以小火加熱，塗上薄薄一層油", 
                        "將1/3的蛋液倒入鍋中，從後往前捲起",
                        "將捲好的蛋推至鍋底，再倒入1/3的蛋液，重複捲起。重複步驟，直到蛋液用完",
                        "將玉子燒稍微壓平，放在砧板上切成六等份",
                        "放涼後可放入冰箱冷藏",
                        "也可以在步驟五的時候加入餡料，例如：皮蛋、海苔、起司（餡料不要放到最前方，防止翻動的時候餡料溢出"), 
                List.of("蛋料理", "方便快速", "便當菜", "冷食")));

        //日式4:
        cuisineMap.get("日式料理").addRecipe(
            new Recipe(
                "日式咖哩", 
                180, 
                List.of("馬鈴薯", "紅蘿蔔", "洋蔥", "咖哩塊一盒", "牛肋條", "大蒜"), 
                List.of("鹽巴", "黑胡椒", "無鹽奶油"), 
                List.of("牛肋條擦擦乾後，抓鹽巴、黑胡椒醃製20分鐘", 
                        "馬鈴薯切塊後泡冷水防止黑化，紅蘿蔔切小塊、切蒜末", 
                        "洋蔥一半切條，一半切碎另外放置", 
                        "熱油鍋煎牛肋條，再加一點無鹽奶油，8分鐘後取出放置",
                        "利用牛油炒香洋蔥條，加一點黑胡椒調味",
                        "洋蔥條炒至半透明後加入紅蘿蔔拌炒，炒一炒後加入蒜末拌炒",
                        "再加入馬鈴薯拌炒，再加入牛肉拌炒",
                        "加入水至醃過材料，滾了之後轉小火燉煮，蓋鍋悶煮1小時，關火靜置1.5小時",
                        "開火煮15分鐘，試試肉的口感，下咖哩塊，一直攪拌",
                        "最後再加入洋蔥碎攪一攪"), 
                List.of("牛肉", "濃郁", "溫和甜味", "豐富配料")));
        
         //日式5:
        cuisineMap.get("日式料理").addRecipe(
            new Recipe(
                "親子丼", 
                40, 
                List.of("雞胸肉", "洋蔥", "蛋", "蔥花"), 
                List.of("柴魚醬油", "味醂", "水", "醬油", "糖", "太白粉水"), 
                List.of("洋蔥洗淨切絲，雞胸肉切成適口小塊", 
                        "將雞胸肉、洋蔥、柴魚醬油、味醂、水、醬油、糖全部放入鍋中", 
                        "以中火加熱不斷攪拌，煮約10~15分鐘，至洋蔥和雞胸肉熟透", 
                        "加入太白粉水勾芡拌勻，蛋打散備用",
                        "將蛋液均勻倒入鍋中，蓋上鍋蓋不時攪拌一下",
                        "以中小火悶煮約3分鐘，至蛋液半熟，撒蔥花點綴即可拌飯食用"), 
                List.of("雞肉", "日式醬汁", "滑嫩感")));
        
        //西式1:
       cuisineMap.get("西式料理").addRecipe(
            new Recipe(
                "奶油培根義大利麵", 
                20, 
                List.of("義大利麵", "培根", "洋蔥", "花椰菜", "洋菇"), 
                List.of("鹽巴", "橄欖油", "黑胡椒", "無鹽奶油", "鮮奶油", "起司粉", "蛋黃"), 
                List.of("起滾水鍋加入鹽、橄欖油、義大利麵煮至約８分熟後濾出",
                        "取洋蔥切絲，培根切小段入鍋煸炒",
                        "將花椰菜入滾水鍋燙熟，洋菇切片後入炒鍋拌炒",
                        "炒鍋加入麵水煮滾", 
                        "炒鍋放入適量黑胡椒調味",
                        "炒鍋放入義大利麵、1/2塊無鹽奶油、鮮奶油、起司粉拌炒1大匙拌炒",
                        "將炒鍋關火後放入蛋黃拌勻，即可盛盤"), 
                List.of("白醬", "義大利麵", "西式", "濃郁")));
        
        //西式2:
       cuisineMap.get("西式料理").addRecipe(
            new Recipe(
                "西班牙海鮮燉飯", 
                30, 
                List.of( "白飯(水跟飯比例1:0.8)", "草蝦5尾(去殼)", "中卷1尾", "蛤蜊10顆", "洋蔥碎半顆", "蒜末一大匙", "紅甜椒碎少許", "臘肉1條"), 
                List.of("蝦殼", "鹽", "黑胡椒", "薑黃粉少許", "匈牙利甜椒粉少許", "巴西里2朵"), 
                List.of("製作高湯: 起鍋加少許橄欖油，加入一點洋蔥碎、蒜末及蝦殼炒香（蝦殼炒熟即可不要炒到黑），蝦殼熟後，加入水熬煮約１分鐘，即可將蝦殼濾出備用",
                        "鍋子不洗，加入少許橄欖油香煎中卷、蝦子，香煎過程加入少許鹽，黑胡椒調味，煎至８－９分熟起鍋備用",
                        "鍋子一樣不洗，加入一點橄欖油，加入洋蔥碎、蒜末炒香，加入紅甜椒碎、臘肉碎拌炒一下，加入高湯",
                        "加入黃薑粉、匈牙利甜椒粉調味", 
                        "加入白飯，讓飯去吸收湯汁，過程中可適當加入湯汁",
                        "加入鹽巴、黑胡椒調味，持續煮讓飯粒吸收湯汁(過程中可持續加入湯汁)",
                        "加入中卷(切成圈)、蝦子、蛤蜊，蓋上鍋蓋開大火悶煮，待蛤蜊開後掀蓋，再轉小火慢慢悶", 
                        "待米飯完全吸收湯汁，撒上巴西里末，即可盛盤"),
                List.of("鍋巴", "西班牙菜", "海鮮", "燉飯")));

        //西式3:
       cuisineMap.get("西式料理").addRecipe(
            new Recipe(
                "地中海總匯海鮮", 
                25, 
                List.of("", "", "", "", ""), 
                List.of("", "", "", "", "", "", ""), 
                List.of("",
                    "",
                    "",
                    "", 
                    "",
                    "",
                    ""), 
                List.of("", "", "", "")));

         //西式4:
       cuisineMap.get("西式料理").addRecipe(
            new Recipe(
                "香煎牛小排", 
                20, 
                List.of("", "", "", "", ""), 
                List.of("", "", "", "", "", "", ""), 
                List.of("",
                    "",
                    "",
                    "", 
                    "",
                    "",
                    ""), 
                List.of("", "", "", "")));

         //西式5:
       cuisineMap.get("西式料理").addRecipe(
            new Recipe(
                "", 
                20, 
                List.of("", "", "", "", ""), 
                List.of("", "", "", "", "", "", ""), 
                List.of("",
                    "",
                    "",
                    "", 
                    "",
                    "",
                    ""), 
                List.of("", "", "", "")));
    }
    

    //取得所有料理類型
    // public List<CuisineType> getCuisines() {
    //     return cuisines;
    // }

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
        List<Recipe> result = new ArrayList<>();
 
        for (Recipe recipe : getAllRecipes()) {
            if(recipe.getCookingTime() <= maxTime) {
                result.add(recipe);
            }
        }
        return result;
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
            System.out.println((i + 1) + "." + recipes.get(i).getName());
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
            System.out.println((i + 1) + "." + recipes.get(i).getName());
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

