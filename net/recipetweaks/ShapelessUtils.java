package net.recipetweaks;

import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import net.minecraft.src.ModLoader;

public class ShapelessUtils {
    
    public static void quickshapeless(Item result, Item item) {
        quickshapeless(result, 1, item);
    }

    public static void quickshapeless(Item result, Item item1, Item item2) {
        quickshapeless(result, 1, item1, item2);
    }

    public static void quickshapeless(Item result, Item item1, Item item2, Item item3) {
        quickshapeless(result, 1, item1, item2, item3);
    }

    public static void quickshapeless(Item result, int quantity, Item item) {
        ModLoader.AddShapelessRecipe(new ItemStack(result, quantity), new Object[] {new ItemStack(item)});
    }

    public static void quickshapeless(Item result, int quantity, Item item1, Item item2) {
        ModLoader.AddShapelessRecipe(new ItemStack(result, quantity), new Object[] {new ItemStack(item1), new ItemStack(item2)});
    }

    public static void quickshapeless(Item result, int quantity, Item item1, Item item2, Item item3) {
        ModLoader.AddShapelessRecipe(new ItemStack(result, quantity), new Object[] {new ItemStack(item1), new ItemStack(item2), new ItemStack(item3)});
    }
    public static void quickshapeless(Item result, int quantity, Item item1, ItemStack item2, Item item3) {
        ModLoader.AddShapelessRecipe(new ItemStack(result, quantity), new Object[] {new ItemStack(item1), item2, new ItemStack(item3)});
    }

}
