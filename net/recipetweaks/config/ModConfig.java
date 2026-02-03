package net.recipetweaks.config;

import red.jackf.tomlconfig.annotations.Config;

public class ModConfig implements Config {

    public Tweaks tweaks = new Tweaks();
    public Shapeless shapeless = new Shapeless();
    public Alternate alternate = new Alternate();
    public Uncraftable uncraftable = new Uncraftable();
    public Backport backport = new Backport();
    public Smelting smelting = new Smelting();
    public Indev indev = new Indev();
    public Cheaty cheaty = new Cheaty();


    /*
    Vanilla Tweaks
     */

    @Transitive
    public static class Tweaks {


        //@Key("fix_stairs_recipe")
        @Comment("Get 8 stairs from crafting instead of 4")
        public Boolean FIX_STAIRS_RECIPE = true;

        //@Key("mini_stair_crafting_recipe")
        @Comment("Craft 4 Stairs using 3 (Wood/Stone) in an L Shape")
        public Boolean MINI_STAIR_CRAFT = true;

        //@Key("fix_slab_recipes")
        @Comment("Get 6 Slabs from crafting instead of 3")
        public Boolean FIX_SLAB_RECIPES = true;

        //@Key("dye_anywool_anycolour")
        @Comment("Dye any Wool any colour")
        public Boolean DYE_ANYWOOL_ANYCOLOUR = true;

        @Comment("Dye any Wool any Colour 8 Wool and 1 Dye Version")
        public Boolean DYE_ANYWOOL_ANYCOLOUR2 = false;

        @Comment("More Powered Rails from Crafting")
        public Boolean MORE_POWERED_RAILS = false;

        @Comment("Craftable Flint from 3 Gravel")
        public Boolean CRAFTABLE_FLINT = true;

    }

    /*
    Shapeless
     */
    @Transitive
    public static class Shapeless {

        //@Key("shapeless_mushroom_stew")
        @Comment("Make Mushroom Stew recipe shapeless")
        public Boolean SHAPELESS_MUSHROOM_STEW = true;

        //@Key("shapeless_chest_and_powered_minecart_recipes")
        @Comment("Make Chest Carts and Powered Minecart recipes shapeless")
        public Boolean SHAPELESS_CHESTANDPOWERED_MINECART_RECIPES = true;

        //@Key("shapeless_sticky_piston")
        @Comment("Make Sticky Piston recipe shapeless")
        public Boolean SHAPELESS_STICKY_PISTON = true;

        //@Key("shapeless_cake_recipe")
        @Comment("Make Cake Recipe Shapeless")
        public Boolean SHAPELESS_CAKE_RECIPE = true;

        @Comment("Make Shears Recipe Shapeless")
        public Boolean SHAPELESS_SHEARS_RECIPE = false;

        @Comment("Make Jack o Lantern Recipe Shapeless")
        public Boolean SHAPELESS_JACKOLANTERN_RECIPE = true;

        @Comment("Make Bread Recipe Shapeless")
        public Boolean SHAPELESS_BREAD_RECIPE = true;

        @Comment("Make Cookie Recipe Shapeless")
        public Boolean SHAPELESS_COOKIE_RECIPE = true;

        @Comment("Make Paper Recipe Shapeless")
        public Boolean SHAPELESS_PAPER_RECIPE = true;

        @Comment("Make Book Recipe Shapeless")
        public Boolean SHAPELESS_BOOK_RECIPE = true;

        @Comment("Make Arrow Recipe Shapeless")
        public Boolean SHAPELESS_ARROW_RECIPE = false;

    }

    /*
    Alternate
     */
    @Transitive
    public static class Alternate {

        //@Key("alternate_chest_crafting")
        @Comment("Craft 4 Chests using 8 Logs")
        public Boolean ALTERNATE_CHEST_CRAFTING = true;

        //@Key("alternate_button_crafting")
        @Comment("Craft buttons using 1 Stone instead of 2")
        public Boolean ALTERNATE_BUTTON_CRAFTING = true;


        @Comment("Alpha Snow Block Recipe, Craft Snow Block from 9 Snowballs instead of 4")
        public Boolean ALPHA_SNOW_BLOCK_RECIPE = false;

    }


    /*
    Uncraftables
     */
    @Transitive
    public static class Uncraftable {

        //@Key("craftable_mossy_cobblestone")
        @Comment("Craft Mossy Cobblestone with 8 Seeds and 1 Cobblestone")
        public Boolean CRAFTABLE_MOSSY_COBBLESTONE = true;

        //@Key("craftable_mossy_cobblestone_easy")
        @Comment("Craft Mossy Cobblestone with 1 Seed and 1 cobblestone")
        public Boolean CRAFTABLE_MOSSY_COBBLESTONE_ALT = false;

        //@Key("craftable_string")
        @Comment("Craft String by placing any wool block in the Crafting Table")
        public Boolean CRAFTABLE_STRING = true;

        //@Key("craftable_grass")
        @Comment("Craft Grass Blocks with 1 Seed and 1 Dirt")
        public Boolean CRAFTABLE_GRASS = false;

        //@Key("craftable_ores_1")
        @Comment("Craft Iron, Gold, Diamond, and Coal ores using 1 (Iron Ingot, Gold Ingot, Diamond, Coal) surrounded by 8 Stone")
        public Boolean CRAFTABLE_ORES_1 = false;

        //@Key("craftable_ores_2")
        @Comment("Craft with 5 Redstone Dust or Lapis in a lowercase t shape with stone blocks in the corners")
        public Boolean CRAFTABLE_ORES_2 = false;

        //@Key("craftable_ice")
        @Comment("Craft Ice using a Bucket of Water and 2 Blocks of snow")
        public Boolean CRAFTABLE_ICE = true;
    }


    /*
    Modern Recipe Backports
     */
    @Transitive
    public static class Backport {

        //@Key("modern_fence_recipe")
        @Comment("Modern Fence Recipe (4 Planks and 2 Sticks)")
        public Boolean MODERN_FENCE_RECIPE = true;

        //@Key("fix_ladder_recipe")
        @Comment("Craft 3 Ladders instead of 2")
        public Boolean FIX_LADDER_RECIPE = true;

        @Comment("Modern Golden Apple Recipe (Gold Ingots instead of Gold Blocks)")
        public Boolean MODERN_GOLDEN_APPLE_RECIPE = false;
    }


    /*
    Smelting
     */
    @Transitive
    public static class Smelting {

        //@Key("all_ores_are_smeltable")
        @Comment("Make Lapis, Redstone, And Coal ore smeltable")
        public Boolean EXTRA_SMELTABLE_ORES = false;

        @Comment("Brick Block from Block of Clay")
        public Boolean BRICKS_FROM_CLAY_BLOCK = false;
    }

    /*
    In/Inf Dev Recipes
     */
    @Transitive
    public static class Indev {

        @Comment("Craft Leather Armour from Wool Instead of Leather")
        public Boolean LEATHER_ARMOR_FROM_WOOL = false;

        @Comment("Craft Painting using Planks instead of Sticks")
        public Boolean PAINTING_FROM_PLANKS = false;

        @Comment("Craft Arrows with Iron instead of Flint")
        public Boolean ARROWS_FROM_IRON = false;

    }

    /*
    Cheaty Recipes
     */
    @Transitive
    public static class Cheaty {

        @Comment("Craftable Fire, Placing a Flint And Steel in a Crafting Table Gives 3 Fire (Which can be used to craft Chain Armour")
        public Boolean CRAFTABLE_FIRE = false;
    }



}

