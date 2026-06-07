import java.util.*;

// Custom Exception
class InvalidIngredientException extends Exception {
    public InvalidIngredientException(String msg) {
        super(msg);
    }
}

// Interface
interface RecipeGenerator {
    void generateRecipe();
}

// Parent Class
class Recipe {
    protected String recipeName;

    public Recipe(String recipeName) {
        this.recipeName = recipeName;
    }

    public void displayRecipe() {
        System.out.println("Recipe: " + recipeName);
    }
}

// Child Class
class VegRecipe extends Recipe implements RecipeGenerator {

    private ArrayList<String> ingredients;

    public VegRecipe(String recipeName, ArrayList<String> ingredients) {
        super(recipeName);
        this.ingredients = ingredients;
    }

    @Override
    public void generateRecipe() {
        displayRecipe();
        System.out.println("Ingredients: " + ingredients);
    }
}

// Thread 1
class RecipeThread extends Thread {

    private ArrayList<String> recipes;

    public RecipeThread(ArrayList<String> recipes) {
        this.recipes = recipes;
    }

    public void run() {
        System.out.println("\nGenerating Recipe Suggestions...");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        for (String recipe : recipes) {
            System.out.println("- " + recipe);
        }
    }
}

// Thread 2
class NutritionThread extends Thread {

    public void run() {
        System.out.println("\nCalculating Nutrition Information...");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Nutrition: Rich in Vitamins and Minerals.");
    }
}

public class SmartRecipeGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("===== SMART RECIPE GENERATOR =====");

            System.out.print("How many ingredients do you have? ");
            int n = sc.nextInt();
            sc.nextLine();

            if (n <= 0) {
                throw new InvalidIngredientException(
                        "Number of ingredients must be greater than zero.");
            }

            // Collection
            ArrayList<String> userIngredients = new ArrayList<>();

            System.out.println("Enter Ingredients:");

            for (int i = 0; i < n; i++) {

                String ingredient = sc.nextLine().trim();

                if (ingredient.isEmpty()) {
                    throw new InvalidIngredientException(
                            "Ingredient cannot be empty.");
                }

                userIngredients.add(ingredient.toLowerCase());
            }

            // Recipe Database using HashMap
            HashMap<String, List<String>> recipeDatabase = new HashMap<>();

            recipeDatabase.put("Tomato Soup",
                    Arrays.asList("tomato", "onion"));

            recipeDatabase.put("Potato Curry",
                    Arrays.asList("potato", "onion"));

            recipeDatabase.put("Veg Biryani",
                    Arrays.asList("tomato", "onion", "potato"));

            recipeDatabase.put("Vegetable Pulao",
                    Arrays.asList("carrot", "peas"));

            recipeDatabase.put("Veg Fried Rice",
                    Arrays.asList("carrot", "peas", "cabbage"));

            recipeDatabase.put("Aloo Tomato Sabzi",
                    Arrays.asList("potato", "tomato"));

            recipeDatabase.put("Carrot Halwa",
                    Arrays.asList("carrot"));

            recipeDatabase.put("Peas Masala",
                    Arrays.asList("peas"));

            recipeDatabase.put("Onion Rings",
                    Arrays.asList("onion"));

            recipeDatabase.put("French Fries",
                    Arrays.asList("potato"));

            // Find Matching Recipes
            ArrayList<String> matchedRecipes = new ArrayList<>();

            for (Map.Entry<String, List<String>> entry :
                    recipeDatabase.entrySet()) {

                if (userIngredients.containsAll(entry.getValue())) {
                    matchedRecipes.add(entry.getKey());
                }
            }

            if (matchedRecipes.isEmpty()) {
                matchedRecipes.add("No Matching Recipe Found");
            }

            // Inheritance + Interface
            VegRecipe recipe = new VegRecipe(
                    matchedRecipes.get(0),
                    userIngredients);

            System.out.println("\n----- GENERATED RECIPE -----");
            recipe.generateRecipe();

            // Multithreading
            RecipeThread t1 = new RecipeThread(matchedRecipes);
            NutritionThread t2 = new NutritionThread();

            t1.start();
            t2.start();

            t1.join();
            t2.join();

            System.out.println("\nProgram Completed Successfully.");

        } catch (InvalidIngredientException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Unexpected Error: " + e.getMessage());

        } finally {

            sc.close();
        }
    }
}