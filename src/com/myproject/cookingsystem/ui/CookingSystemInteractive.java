package com.myproject.cookingsystem.ui;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import com.myproject.cookingsystem.manager.RecipeManager;
import com.myproject.cookingsystem.model.Recipe;

public class CookingSystemInteractive {
    private static Scanner scanner = new Scanner(System.in);
    private static RecipeManager recipeManager = new RecipeManager();
    private static InputHandler inputHandler = new InputHandler();

    public static void start() {

        boolean running = true;

        while (running) {

            System.out.println("╔════════════════════════════════════════════════════════╗");
            System.out.println("║                 歡迎使用 快速料理小幫手                ║");
            System.out.println("║             Smart cooking search system                ║");
            System.out.println("║                 Interactive Version                    ║");
            System.out.println("╚════════════════════════════════════════════════════════╝");
            System.out.println("\n1. 查看所有食譜");
            System.out.println("2. 依烹調時間搜尋食譜");
            System.out.println("3. 利用關鍵字搜尋食譜");
            System.out.println("4. 利用料理類型搜尋食譜");
            System.out.println("5. DIY食譜管理");
            System.out.println("6. 已收藏料理");
            System.out.println("7. 個人化推薦");
            System.out.println("0. 離開系統");
            System.out.println("請選擇功能: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 吃掉換行

            switch (choice) {
                case 1:
                    showAllRecipes();
                    break;
                case 2:
                    showRecipesByCookingtime();
                    break;
                case 3:
                    showRecipesByKeyword();
                    break;
                case 4:
                    searchByCuisineType();
                    break;
                case 5:
                    DIYRecipesManage();
                    break;
                case 6:
                    showFavoriteRecipes();
                    break;
                case 7:
                    showRecommendedDishes();
                    break;
                case 0:
                    running = false;
                    System.out.println("謝謝使用,再見! ");
                    break;
                default:
                    System.out.println("無效的選項！請重新輸入\n");
                    System.out.println("\n");
                    break;
            }
        }
    }

    private static void showRecipeList(List<Recipe> recipes, boolean includeTime) {
        if (recipes == null || recipes.isEmpty()) {
            System.out.println("找不到符合條件的食譜,返回主選單...\n");
            return;
        }
        System.out.println("=".repeat(30));
        for (int i = 0; i < recipes.size(); i++) {
            Recipe r = recipes.get(i);

            String timeTag = includeTime ? "( " + r.getCookingTime() + " 分鐘 )" : "";

            System.out.println(i + 1 + ". " + r.getName() + timeTag);
        }
        System.out.println("=".repeat(30));
    }

    // 1. 查看所有食譜功能
    private static void showAllRecipes() {
        System.out.println("\n你選擇「查看所有食譜」");
        List<Recipe> recipes = recipeManager.getAllRecipes();
        showRecipeList(recipes, false);

        if (recipes.isEmpty()) {
            return;
        }

        System.out.println("請選擇想查看食譜編號: ");
        int recipeChoice = scanner.nextInt();
        scanner.nextLine();

        if (recipeChoice < 1 || recipeChoice > recipes.size()) {
            System.out.println("選擇錯誤,返回主選單...\n");
            return;
        }
        Recipe selectRecipe = recipes.get(recipeChoice - 1);
        System.out.println("\n食譜內容: ");
        System.out.println(selectRecipe);

        boolean stayInYesOrNo = true;

        while (stayInYesOrNo) {
            System.out.println("是否收藏食譜？");
            System.out.println("1.是\n2.否\n");

            int input = inputHandler.getIntInput("請選擇: ");
            switch (input) {
                case 1:
                    recipeManager.addFavoriteRecipes(selectRecipe);
                    stayInYesOrNo = false;
                    break;
                case 2:
                    System.out.println("取消收藏,返回主選單...\n");
                    stayInYesOrNo = false;
                    return;
                default:
                    System.out.println("錯誤選項,只能輸入 1 或 2 ");
                    break;
            }
        }
    }

    // 2. 依烹調時間搜尋食譜功能
    private static void showRecipesByCookingtime() {
        System.out.println("\n你選擇「依烹調時間搜尋食譜」");

        System.out.println("請輸入可用時間(分鐘): ");
        int time = scanner.nextInt();
        scanner.nextLine();
        List<Recipe> recipes = recipeManager.searchByCookingTime(time);
        showRecipeList(recipes, true);

        if (recipes.isEmpty()) {
            return;
        }

        System.out.println("\n請選擇想查看食譜編號: ");
        int recipeChoice = scanner.nextInt();
        scanner.nextLine();

        if (recipeChoice < 1 || recipeChoice > recipes.size()) {
            System.out.println("選擇錯誤,返回主選單...\n");
        }

        Recipe selectRecipe = recipes.get(recipeChoice - 1);
        System.out.println("\n食譜內容: ");
        System.out.println(selectRecipe);

        boolean stayInYesOrNo = true;

        while (stayInYesOrNo) {
            System.out.println("是否收藏食譜？");
            System.out.println("1.是\n2.否\n");

            int input = inputHandler.getIntInput("請選擇: ");
            switch (input) {
                case 1:
                    recipeManager.addFavoriteRecipes(selectRecipe);
                    stayInYesOrNo = false;
                    break;
                case 2:
                    System.out.println("取消收藏,返回主選單...\n");
                    stayInYesOrNo = false;
                    return;
                default:
                    System.out.println("錯誤選項,只能輸入 1 或 2 ");
                    break;
            }
        }
    }

    // 3. 利用關鍵字搜尋食譜功能
    private static void showRecipesByKeyword() {
        System.out.println("\n你選擇「利用關鍵字搜尋食譜」");
        System.out.println("請輸入關鍵字: ");
        String keyword = scanner.nextLine();
        List<Recipe> recipes = recipeManager.searchByKeyword(keyword);
        showRecipeList(recipes, false);

        if (recipes.isEmpty()) {
            return;
        }

        System.out.println("\n請選擇想查看食譜編號: ");
        int recipeChoice = scanner.nextInt();
        scanner.nextLine();

        if (recipeChoice < 1 || recipeChoice > recipes.size()) {
            System.out.println("選擇錯誤,返回主選單...\n");
            return;
        }
        Recipe selectRecipe = recipes.get(recipeChoice - 1);
        System.out.println("\n食譜內容: ");
        System.out.println(selectRecipe);

        // while (true) {
        // if (input.equalsIgnoreCase("Y")) {
        // recipeManager.addFavoriteRecipes(selectRecipe);
        // break;
        // } else if (input.equalsIgnoreCase("N")) {
        // System.out.println("取消收藏,返回主選單...");
        // return;
        // } else {
        // System.out.println("輸入錯誤,請只能輸入 Y 或 N");
        // break;
        // }
        // }
        boolean stayInYesOrNo = true;

        while (stayInYesOrNo) {
            System.out.println("是否收藏食譜？");
            System.out.println("1.是\n2.否\n");

            int input = inputHandler.getIntInput("請選擇: ");
            switch (input) {
                case 1:
                    recipeManager.addFavoriteRecipes(selectRecipe);
                    stayInYesOrNo = false;
                    break;
                case 2:
                    System.out.println("取消收藏,返回主選單...\n");
                    stayInYesOrNo = false;
                    return;
                default:
                    System.out.println("錯誤選項,只能輸入 1 或 2 ");
                    break;
            }
        }
    }

    // 4. 利用料理類型搜尋食譜功能
    private static void searchByCuisineType() {

        System.out.println("\n你選擇「利用料理類型搜尋食譜」");
        System.out.println("請選擇料理類型: ");
        System.out.println("1. 中式料理");
        System.out.println("2. 日式料理");
        System.out.println("3. 西式料理");

        int choice = scanner.nextInt();
        scanner.nextLine();

        String selectedType;

        switch (choice) {
            case 1:
                System.out.println("\n你選擇的是「中式料理」");
                selectedType = "中式料理";
                break;
            case 2:
                System.out.println("\n你選擇的是「日式料理」");
                selectedType = "日式料理";
                break;
            case 3:
                System.out.println("\n你選擇的是「西式料理」");
                selectedType = "西式料理";
                break;
            default:
                System.out.println("無效的選項！ 請重新輸入\n");
                return;
        }

        List<Recipe> recipes = recipeManager.searchByCuisineType(selectedType);

        if (recipes.isEmpty()) {
            return;
        }

        System.out.println("\n請選擇想查看食譜編號: ");
        int recipeChoice = scanner.nextInt();
        scanner.nextLine();

        if (recipeChoice < 1 || recipeChoice > recipes.size()) {
            System.out.println("選擇錯誤");
            return;
        }
        Recipe selectRecipe = recipes.get(recipeChoice - 1);
        System.out.println("\n食譜內容: ");
        System.out.println(selectRecipe);

        System.out.println("是否收藏食譜？");
        System.out.println("1.是\n2.否\n請選擇: ");

        boolean stayInYesOrNo = true;
        while (stayInYesOrNo) {
            int input = scanner.nextInt();
            scanner.nextLine();
            switch (input) {
                case 1:
                    recipeManager.addFavoriteRecipes(selectRecipe);
                    stayInYesOrNo = false;
                    break;
                case 2:
                    System.out.println("取消收藏,返回主選單...\n");
                    stayInYesOrNo = false;
                    return;
                default:
                    System.out.println("錯誤選項,請重新輸入(只能輸入1或2)");
                    break;
            }
        }
    }

    private static void DIYRecipesManage() {
        System.out.println("\n你選擇的是「DIY食譜管理」");
        System.out.println("1. 新增食譜");
        System.out.println("2. 刪除食譜");
        System.out.println("3. 修改食譜");
        System.out.println("0. 返回主選單");
        System.out.println("請選擇操作: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                createRecipe();
                break;
            case 2:
                removeRecipe();
                break;
            case 3:
                updateRecipe();
                break;
            case 0:
                System.out.println("返回主選單...\n");
                return;
            default:
                System.out.println("無效的選項！請重新輸入\n");
                break;
        }
    }

    // 5.食譜管理內的新增食譜方法:
    private static void createRecipe() {

        System.out.println("\n你選擇的是「新增食譜」");
        System.out.println("請輸入料理名稱: ");
        String nameInput = scanner.nextLine();

        System.out.println("\n請輸入烹調時間(分鐘): ");
        int cookingTimeInput = scanner.nextInt();
        scanner.nextLine();

        System.out.println("\n請輸入主食材(用逗號分隔): ");
        String ingredientsInput = scanner.nextLine();
        List<String> ingredients = Arrays.asList(ingredientsInput.split(","));

        System.out.println("\n請輸入調味料(用逗號分隔): ");
        String seasoningsInput = scanner.nextLine();
        List<String> seasonings = Arrays.asList(seasoningsInput.split(","));

        System.out.println("\n請輸入作法(用逗號分隔): ");
        String stepsInput = scanner.nextLine();
        List<String> steps = Arrays.asList(stepsInput.split(","));

        System.out.println("\n請輸入關鍵字(用逗號分隔): ");
        String keywordsInput = scanner.nextLine();
        List<String> keywords = Arrays.asList(keywordsInput.split(","));

        System.out.println("\n請選擇存入的料理類型: ");
        System.out.println("1. 中式料理");
        System.out.println("2. 日式料理");
        System.out.println("3. 西式料理");

        int choice = scanner.nextInt();
        scanner.nextLine();

        String typeInput;

        switch (choice) {
            case 1:
                typeInput = "中式料理";
                break;
            case 2:
                typeInput = "日式料理";
                break;
            case 3:
                typeInput = "西式料理";
                break;
            default:
                System.out.println("無效的選項！請重新輸入\n");
                return;
        }
        Recipe recipe = new Recipe(nameInput, cookingTimeInput, ingredients, seasonings, steps, keywords);
        recipeManager.addRecipeToCuisine(typeInput, recipe);
        System.out.println("已將 " + recipe.getName() + " 新增至 「" + typeInput + "」");
    }

    // 5.食譜管理內的刪除食譜方法:
    private static void removeRecipe() {
        System.out.println("\n你選擇的是「刪除食譜」");
        System.out.println("你想刪除的料理是哪一種類型呢？ ");
        System.out.println("1. 中式料理");
        System.out.println("2. 日式料理");
        System.out.println("3. 西式料理");
        System.out.println("請選擇: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                processDeleteAction("中式料理");
                break;
            case 2:
                processDeleteAction("日式料理");
                break;
            case 3:
                processDeleteAction("西式料理");
                break;
            default:
                System.out.println("無效的選項！請重新輸入\n");
                return;
        }
    }

    // 刪除料理的刪除操作:
    private static void processDeleteAction(String type) {
        recipeManager.showRecipesByCuisine(type);

        System.out.println("請選擇要刪除的食譜編號: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.println("提示: 確定要刪除編號" + id + "的食譜(Y/N)？");
        String confirm = scanner.nextLine();

        while (true) {
            if (confirm.equalsIgnoreCase("Y")) {
                recipeManager.removeRecipe(type, id);
                break;
            } else if (confirm.equalsIgnoreCase("N")) {
                System.out.println("已取消刪除,返回主選單...");
                return;
            } else {
                System.out.println("輸入錯誤,請只能輸入 Y 或 N");
                break;
            }
        }
    }

    // 5.食譜管理內的修改食譜方法:
    private static void updateRecipe() {
        System.out.println("\n你選擇的是「修改食譜」");
        System.out.println("你想修改的料理是哪一種類型呢？");
        System.out.println("1. 中式料理");
        System.out.println("2. 日式料理");
        System.out.println("3. 西式料理");
        System.out.println("請選擇: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                processUpdateAction("中式料理");
                break;
            case 2:
                processUpdateAction("日式料理");
                break;
            case 3:
                processUpdateAction("西式料理");
                break;
            default:
                System.out.println("無效的選項！請重新輸入\n");
                break;
        }
    }

    private static void processUpdateAction(String type) {
        System.out.println("\n請選擇要修改的食譜編號");
        recipeManager.showRecipesByCuisine(type);
        System.out.println("請選擇: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        while (true) {
            System.out.println("\n提示: 確定要修改編號" + id + "的食譜(Y/N)？");
            String confirm = scanner.nextLine();

            if (confirm.equalsIgnoreCase("Y")) {
                break;
            } else if (confirm.equalsIgnoreCase("N")) {
                System.out.println("已取消修改,返回主選單...");
                return;
            } else {
                System.out.println("輸入錯誤,請只能輸入 Y 或 N");
            }
        }

        Recipe target = recipeManager.getRecipe(type, id);
        if (target == null) {
            System.out.println("找不到該食譜編號！");
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println("\n當前食譜資訊: "); // 把當前食譜資訊擺在前面,每次修改後都可以顯示食譜
            System.out.println(target.toString());

            System.out.println("\n請問你想修改食譜的哪一個項目？");
            System.out.println("1. 修改食譜名稱");
            System.out.println("2. 修改烹調時間");
            System.out.println("3. 修改食材");
            System.out.println("4. 修改調味料");
            System.out.println("5. 修改作法");
            System.out.println("6. 修改關鍵字");
            System.out.println("7. 返回主選單");
            System.out.println("請選擇: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n你選擇修改食譜名稱");
                    System.out.println("輸入新名稱: ");
                    String newName = scanner.nextLine();
                    target.setName(newName);
                    System.out.println("已成功修改食譜名稱");
                    break;
                case 2:
                    System.out.println("\n你選擇修改烹調時間");
                    System.out.println("輸入更新的時間(分鐘): ");
                    int newTime = scanner.nextInt();
                    scanner.nextLine();
                    target.setCookingTime(newTime);
                    System.out.println("已成功修改烹調時間");
                    break;
                case 3:
                    System.out.println("\n你選擇修改食材");
                    System.out.println("輸入更新的食材(用逗號分隔): ");
                    String newIngredients = scanner.nextLine();
                    List<String> ingredients = Arrays.asList(newIngredients.split(","));
                    target.setIngredients(ingredients);
                    System.out.println("已成功修改食材");
                    break;
                case 4:
                    System.out.println("\n你選擇修改調味料");
                    System.out.println("輸入更新的調味料(用逗號分隔): ");
                    String newSeasonings = scanner.nextLine();
                    List<String> seasonings = Arrays.asList(newSeasonings.split(","));
                    target.setSeasonings(seasonings);
                    System.out.println("已成功修改調味料\n");
                    break;
                case 5:
                    System.out.println("\n你選擇修改作法");
                    System.out.println("輸入更新的作法(用逗號分隔): ");
                    String newStep = scanner.nextLine();
                    List<String> steps = Arrays.asList(newStep.split(","));
                    target.setSteps(steps);
                    System.out.println("已成功修改作法");
                    break;
                case 6:
                    System.out.println("\n你選擇修改關鍵字");
                    System.out.println("輸入更新的關鍵字(用逗號分隔): ");
                    String newKeywords = scanner.nextLine();
                    List<String> keywords = Arrays.asList(newKeywords.split(","));
                    target.setKeywords(keywords);
                    System.out.println("已成功修改關鍵字");
                    break;
                case 7:
                    System.out.println("\n返回主選單...");
                    running = false;
                    break;
                default:
                    System.out.println("無效的選項！請重新輸入\n");
                    break;
            }
        }
    }

    private static void showFavoriteRecipes() {

        List<Recipe> myfavorites = recipeManager.getFavoriteRecipes();

        if (myfavorites.isEmpty()) {
            System.out.println("你的收藏清單空空如也,趕快去蒐集美食吧！");
        }

        boolean stayInFavorite = true;

        while (stayInFavorite) {
            System.out.println("\n--- 我的收藏食譜清單 ---");
            showRecipeList(myfavorites, false);

            System.out.println("請選擇操作: \n 1.查看食譜\n 2.移除收藏\n 0.返回主選單\n");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("請選擇想查看食譜編號: ");
                    int showId = scanner.nextInt();
                    scanner.nextLine();

                    if (showId > 0 && showId <= myfavorites.size()) {
                        System.out.println("食譜內容: ");
                        System.out.println(myfavorites.get(showId - 1).toString());
                        System.out.println("\n 閱讀完畢,即將返回主選單...\n");
                        stayInFavorite = false;
                        break;
                    } else {
                        System.out.println("選擇錯誤,請重新選擇: ");
                        break;
                    }
                case 2:
                    System.out.println("請選擇要刪除的食譜編號: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("提示: 確定要刪除編號" + id + "的食譜(Y/N)？");
                    String confirm = scanner.nextLine();

                    while (true) {
                        if (confirm.equalsIgnoreCase("Y")) {
                            recipeManager.removeFavorite(id);
                            break;
                        } else if (confirm.equalsIgnoreCase("N")) {
                            System.out.println("已取消刪除,返回主選單\n");
                            return;
                        } else {
                            System.out.println("輸入錯誤,請只能輸入 Y 或 N");
                            break;
                        }
                    }

                    if (myfavorites.isEmpty()) {
                        System.out.println("收藏清單已空,返回主選單...\n");
                        stayInFavorite = false;
                    }
                    break;
                case 0:
                    System.out.println("返回主選單...\n");
                    stayInFavorite = false;
                    break;
                default:
                    System.out.println("無效的選項！ 請重新輸入");
                    break;
            }
        }
    }

    private static void showRecommendedDishes() {
        System.out.println("\n" + "=".repeat(15) + " 個人化推薦 " + "=".repeat(15));

        // 1. 向 Manager 索取推薦清單 (大腦運算)
        List<Recipe> recommendations = recipeManager.getPersonalizedRecommendations();

        // 2. 防禦性規劃：如果系統完全沒有食譜 (這在冷啟動且資料庫為空時會發生)
        if (recommendations == null || recommendations.isEmpty()) {
            System.out.println("📭 目前系統中還沒有食譜可以推薦給您，快去 DIY 增加一些吧！");

        }

        // 3. 展現溫度的提示語
        // 如果點擊紀錄不為空，就說「根據您的口味」，否則說「今日精選」
        if (recipeManager.hasUserInterests()) {
            System.out.println("根據您最近的口味偏好，我們為您準備了： ");
        } else {
            System.out.println("您還沒有瀏覽紀錄，先看看我們的今日精選吧： ");
        }

        // 4. 呼叫你那招「萬用清單展示員」 (不顯示時間，傳 false)
        showRecipeList(recommendations, false);

        // 5. 互動邏輯：讓使用者可以直接點進去看詳情
        System.out.print("\n輸入編號查看詳情 (0 返回): ");
        int recChoice = scanner.nextInt();
        scanner.nextLine();

        if (recChoice > 0 && recChoice <= recommendations.size()) {
            System.out.println("\n--- 推薦食譜詳情 ---");
            System.out.println(recommendations.get(recChoice - 1).toString());

            // 職人級細節：看推薦食譜也會增加該類型的權重！
            String type = recipeManager.findTypeByRecipe(recommendations.get(recChoice - 1));
            recipeManager.trackUserInterest(type);
        }

        System.out.println("=".repeat(45));

    }

}
