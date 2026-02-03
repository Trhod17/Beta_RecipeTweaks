package net.recipetweaks;

import net.minecraft.src.Block;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import net.minecraft.src.ModLoader;

public class ShapedUtils {

    public static void bullseyeRecipeShape(Item result, Item ring, Item center) {
        bullseyeRecipeShape(result, 1, ring, center);
    }

    public static void bullseyeRecipeShape(Item result, int quantity, Item ring, Item center) {
        ModLoader.AddRecipe(new ItemStack(result, quantity), new Object[] { "XXX", "XCX", "XXX", Character.valueOf('X'), ring, Character.valueOf('C'), center});
    }

    public static void full9x9RecipeShape(Item result, Item item) {
        full9x9RecipeShape(result, 1, item);
    }

    public static void full9x9RecipeShape(Item result, int quantity, Item item) {
        ModLoader.AddRecipe(new ItemStack(result, quantity), new Object[] { "XXX", "XXX", "XXX", Character.valueOf('X'), item});
    }

}
