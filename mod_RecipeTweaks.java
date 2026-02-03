package net.minecraft.src;

import net.recipetweaks.Log;
import net.recipetweaks.ShapedUtils;
import net.recipetweaks.ShapelessUtils;
import net.recipetweaks.config.ModConfig;
import red.jackf.tomlconfig.TOMLConfig;

import java.nio.file.Path;
import java.nio.file.Paths;

public class mod_RecipeTweaks extends BaseModMp {

    private static final Path CONFIG_PATH = Paths.get("config", "RecipeTweaks.toml");

    private static final TOMLConfig TOML_CONFIG = TOMLConfig.get();
    private static final ModConfig CONFIG = TOML_CONFIG.readConfig(ModConfig.class, CONFIG_PATH);


public mod_RecipeTweaks() {

        tweaks();
        shapeless();
        alternate();
        uncraftables();
        backports();
        smelting();
        indev();
        cheaty();

    }

    private void tweaks() {

        if(CONFIG.tweaks.FIX_STAIRS_RECIPE) {
            changeRecipeQuantity(getItem(Block.stairCompactPlanks), 8);
            changeRecipeQuantity(getItem(Block.stairCompactCobblestone), 8);

        }
        if (CONFIG.tweaks.MINI_STAIR_CRAFT) {
            ModLoader.AddRecipe(new ItemStack(Block.stairCompactPlanks, 4), new Object[] { "X ", "XX", Character.valueOf('X'), Block.planks });
            ModLoader.AddRecipe(new ItemStack(Block.stairCompactCobblestone, 4), new Object[] { "X ", "XX", Character.valueOf('X'), Block.cobblestone });
        }

        if (CONFIG.tweaks.FIX_SLAB_RECIPES) {

            try {
                for (Object recipeObj : CraftingManager.getInstance().getRecipeList()) {
                    IRecipe recipe = (IRecipe) recipeObj;
                    ItemStack itemStack = recipe.getRecipeOutput();
                    if (itemStack.getItem() instanceof ItemSlab) {
                        itemStack.stackSize = 6;
                    }
                }
            } catch (Exception e) {
                Log.warn("Slab Recipes Fix failed to apply " + e);
            }
        }

        if (CONFIG.tweaks.DYE_ANYWOOL_ANYCOLOUR) {
            woolDyeingRecipes();
        }

        if (CONFIG.tweaks.DYE_ANYWOOL_ANYCOLOUR2) {
            for (int i = 0; i < 16; i++) {
                ModLoader.AddRecipe(new ItemStack(Block.cloth, 8, i), new Object[]{"XXX","XCX", "XXX", Character.valueOf('X'), new ItemStack(Block.cloth, 1, -1), Character.valueOf('C'), new ItemStack(Item.dyePowder, 1, 15 - i)});
            }
        }

        if (CONFIG.tweaks.MORE_POWERED_RAILS) {
            changeRecipeQuantity(getItem(Block.railPowered), 16);
        }

        if (CONFIG.tweaks.CRAFTABLE_FLINT) {
            ShapelessUtils.quickshapeless(Item.flint, getItem(Block.gravel), getItem(Block.gravel), getItem(Block.gravel));
        }
    }

    public void shapeless() {
        if (CONFIG.shapeless.SHAPELESS_MUSHROOM_STEW) {
            ModLoader.AddShapelessRecipe(new ItemStack(Item.bowlSoup, 1), new Object[]{new ItemStack(Item.bowlEmpty), new ItemStack(Block.mushroomBrown), new ItemStack(Block.mushroomRed)});
        }

        if (CONFIG.shapeless.SHAPELESS_CHESTANDPOWERED_MINECART_RECIPES) {
            ShapelessUtils.quickshapeless(Item.minecartCrate,  Item.minecartEmpty, getItem(Block.chest));
            ShapelessUtils.quickshapeless(Item.minecartPowered, Item.minecartEmpty, getItem(Block.stoneOvenIdle));
        }

        if (CONFIG.shapeless.SHAPELESS_STICKY_PISTON) {
            ShapelessUtils.quickshapeless( new ItemStack(Block.pistonStickyBase).getItem(), new ItemStack(Block.pistonBase).getItem(), Item.slimeBall);
        }

        if (CONFIG.shapeless.SHAPELESS_CAKE_RECIPE) {
            ModLoader.AddShapelessRecipe(new ItemStack(Item.cake), new Object[] { Item.wheat, Item.wheat, Item.wheat, Item.bucketMilk, Item.bucketMilk, Item.bucketMilk, Item.sugar, Item.sugar, Item.egg });
        }

        if (CONFIG.shapeless.SHAPELESS_SHEARS_RECIPE) {
            ShapelessUtils.quickshapeless(Item.shears, Item.ingotIron, Item.ingotIron);
        }

        if (CONFIG.shapeless.SHAPELESS_JACKOLANTERN_RECIPE) {
            ShapelessUtils.quickshapeless(getItem(Block.pumpkinLantern), getItem(Block.torchWood), getItem(Block.pumpkin));
        }

        if (CONFIG.shapeless.SHAPELESS_BREAD_RECIPE) {
            ShapelessUtils.quickshapeless(Item.bread, Item.wheat, Item.wheat, Item.wheat);
        }

        if (CONFIG.shapeless.SHAPELESS_COOKIE_RECIPE) {
            ShapelessUtils.quickshapeless(Item.cookie, 8, Item.wheat, new ItemStack(Item.dyePowder, 1, 3), Item.wheat);
        }

        if (CONFIG.shapeless.SHAPELESS_PAPER_RECIPE) {
            ShapelessUtils.quickshapeless(Item.paper, 3, Item.reed, Item.reed, Item.reed);
        }

        if (CONFIG.shapeless.SHAPELESS_BOOK_RECIPE) {
            ShapelessUtils.quickshapeless(Item.book, Item.paper, Item.paper, Item.paper);
        }

        if (CONFIG.shapeless.SHAPELESS_ARROW_RECIPE) {
            ShapelessUtils.quickshapeless(Item.arrow, 4, Item.stick, Item.feather, Item.flint);
            
            if (CONFIG.indev.ARROWS_FROM_IRON) {
                ShapelessUtils.quickshapeless(Item.arrow, 4, Item.stick, Item.feather, Item.ingotIron);
            }
        }

    }

    public void alternate() {
        if (CONFIG.alternate.ALTERNATE_CHEST_CRAFTING) {
            ModLoader.AddRecipe(new ItemStack(Block.chest, 4), new Object[] { "XXX", "X X", "XXX", Character.valueOf('X'), Block.wood});
        }

        if (CONFIG.alternate.ALTERNATE_BUTTON_CRAFTING) {
            ShapelessUtils.quickshapeless(getItem(Block.button), 1, getItem(Block.stone));
        }

        if (CONFIG.alternate.ALPHA_SNOW_BLOCK_RECIPE) {
            ShapedUtils.full9x9RecipeShape(getItem(Block.blockSnow), Item.snowball);
        }
    }

    public void uncraftables() {
        if (CONFIG.uncraftable.CRAFTABLE_STRING) {
            ModLoader.AddShapelessRecipe(new ItemStack(Item.silk, 4), new Object[]{new ItemStack(Block.cloth, 1, -1)});
        }

        if (CONFIG.uncraftable.CRAFTABLE_MOSSY_COBBLESTONE) {
            ModLoader.AddRecipe(new ItemStack(Block.cobblestoneMossy, 1), new Object[] { "XXX", "XCX", "XXX", Character.valueOf('X'), Item.seeds, Character.valueOf('C'), Block.cobblestone});
        }
        if (CONFIG.uncraftable.CRAFTABLE_MOSSY_COBBLESTONE_ALT) {
            ShapelessUtils.quickshapeless(getItem(Block.cobblestoneMossy), Item.seeds, getItem(Block.cobblestone));
        }

        if (CONFIG.uncraftable.CRAFTABLE_GRASS) {
            ShapelessUtils.quickshapeless(getItem(Block.grass), Item.seeds, getItem(Block.dirt));
        }

        if (CONFIG.uncraftable.CRAFTABLE_ORES_1) {
            craftableOre(Block.oreCoal, Item.coal);
            craftableOre(Block.oreDiamond, Item.diamond);
            craftableOre(Block.oreGold, Item.ingotGold);
            craftableOre(Block.oreIron, Item.ingotIron);
        }

        if (CONFIG.uncraftable.CRAFTABLE_ORES_2) {
            craftableOre2(Block.oreRedstone, Item.redstone);
            craftableOre2(Block.oreLapis, new ItemStack(Item.dyePowder, 1, 4));
        }

        if (CONFIG.uncraftable.CRAFTABLE_ICE) {
            ModLoader.AddShapelessRecipe(new ItemStack(Block.ice), new Object[] {new ItemStack(Item.bucketWater), new ItemStack(Block.blockSnow), new ItemStack(Block.blockSnow)});
        }
    }

    public void backports() {
        if (CONFIG.backport.MODERN_FENCE_RECIPE) {
            ModLoader.AddRecipe(new ItemStack(Block.fence, 3), new Object[] { "XCX", "XCX", Character.valueOf('X'), Block.planks, Character.valueOf('C'), Item.stick});
        }
        if (CONFIG.backport.FIX_LADDER_RECIPE) {
            changeRecipeQuantity(getItem(Block.ladder), 3);
        }
        if (CONFIG.backport.MODERN_GOLDEN_APPLE_RECIPE) {
            ShapedUtils.bullseyeRecipeShape(Item.appleGold, Item.ingotGold, Item.appleRed);
        }
    }

    public void smelting() {
        if (CONFIG.smelting.EXTRA_SMELTABLE_ORES) {
            ModLoader.AddSmelting(Block.oreCoal.blockID, new ItemStack(Item.coal));
            ModLoader.AddSmelting(Block.oreRedstone.blockID, new ItemStack(Item.redstone, 4));
            ModLoader.AddSmelting(Block.oreLapis.blockID, new ItemStack(Item.dyePowder, 4, 4));
        }

        if (CONFIG.smelting.BRICKS_FROM_CLAY_BLOCK) {
            ModLoader.AddSmelting(Block.blockClay.blockID, new ItemStack(Block.brick));
        }
    }

    public void indev() {
        if (CONFIG.indev.LEATHER_ARMOR_FROM_WOOL) {
            ModLoader.AddRecipe(new ItemStack(Item.helmetLeather), new Object[] {"XXX","X X", Character.valueOf('X'), getItem(Block.cloth, -1)});
            ModLoader.AddRecipe(new ItemStack(Item.plateLeather), new Object[] {"X X","XXX", "XXX", Character.valueOf('X'), getItem(Block.cloth, -1)});
            ModLoader.AddRecipe(new ItemStack(Item.legsLeather), new Object[] {"XXX","X X", "X X", Character.valueOf('X'), getItem(Block.cloth, -1)});
            ModLoader.AddRecipe(new ItemStack(Item.bootsLeather), new Object[] {"X X","X X", Character.valueOf('X'), getItem(Block.cloth, -1)});
        }

        if (CONFIG.indev.ARROWS_FROM_IRON) {
            ModLoader.AddRecipe(new ItemStack(Item.arrow, 4), new Object[] {"X", "C", "A", Character.valueOf('X'), Item.ingotIron, Character.valueOf('C'), Item.stick, Character.valueOf('A'), Item.feather});
        }

        if (CONFIG.indev.PAINTING_FROM_PLANKS) {
            ModLoader.AddRecipe(new ItemStack(Item.painting), new Object[] { "XXX", "XCX", "XXX", Character.valueOf('X'), getItem(Block.planks), Character.valueOf('C'), getItem(Block.cloth, -1)});
        }
    }

    public void cheaty() {
        if (CONFIG.cheaty.CRAFTABLE_FIRE) {
            ShapelessUtils.quickshapeless(getItem(Block.fire), 3, Item.flintAndSteel);
        }
    }

    private Item getItem(Block block) {
        return new ItemStack(block).getItem();
    }

    private ItemStack getItem(Block block, int damage) {
        return new ItemStack(block, 1, damage);
    }


    private void craftableOre(Block ore, Item resource) {
        ModLoader.AddRecipe(new ItemStack(ore, 1), new Object[]{"XXX","XCX","XXX",Character.valueOf('X'), Block.stone, Character.valueOf('C'), resource});
    }

    private void craftableOre2(Block ore, Item resource) {
        ModLoader.AddRecipe(new ItemStack(ore, 1), new Object[]{"XCX","CCC","XCX",Character.valueOf('X'), Block.stone, Character.valueOf('C'), resource});
    }

    private void craftableOre2(Block ore, ItemStack resource) {
        ModLoader.AddRecipe(new ItemStack(ore, 1), new Object[]{"XCX","CCC","XCX",Character.valueOf('X'), Block.stone, Character.valueOf('C'), resource});
    }


    private void woolDyeingRecipes() {
        for (int i = 0; i < 16; i++) {
            ModLoader.AddShapelessRecipe(new ItemStack(Block.cloth, 1, i), new Object[]{new ItemStack(Block.cloth, 1, -1), new ItemStack(Item.dyePowder, 1, 15 - i)});
        }
    }

    public void changeRecipeQuantity(Item item, int quantity) {

        for (Object recipeObj : CraftingManager.getInstance().getRecipeList()) {
            IRecipe recipe = (IRecipe) recipeObj;
            ItemStack itemStack = recipe.getRecipeOutput();
            if (itemStack.getItem() == item) {
                itemStack.stackSize = quantity;
            }
        }
    }



    @Override
    public String Version() {

        return "1.0.0 - Beta 1.7.3";
    }

}
