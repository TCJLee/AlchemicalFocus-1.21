package com.tcjlee.alchemicalfocus.datagen;

import com.tcjlee.alchemicalfocus.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {

        // Alchemical Focus Crafting Recipe
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ALCHEMICAL_FOCUS_ITEM.get())
                .pattern("RGR")
                .pattern("GQG")
                .pattern("RGR")
                .define('R', Items.REDSTONE)
                .define('G', Items.GLOWSTONE_DUST)
                .define('Q', Items.QUARTZ_BLOCK)
                .unlockedBy("has_glowstone_dust", has(Items.GLOWSTONE_DUST))
                .save(recipeOutput);

        // Alchemical Separator Crafting Recipe
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ALCHEMICAL_SEPARATOR.get())
                .pattern("ILI")
                .pattern("LDL")
                .pattern("ILI")
                .define('I', Items.IRON_INGOT)
                .define('L', Items.LAPIS_LAZULI)
                .define('D', Items.DIAMOND)
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .save(recipeOutput);

        // Alchemical Vortex Crafting Recipe
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ALCHEMICAL_VORTEX.get())
                .pattern("ICI")
                .pattern("CAC")
                .pattern("ICI")
                .define('I', ModItems.INFUSED_COAL)
                .define('C', Items.CHORUS_FRUIT)
                .define('A', ModItems.ALCHEMICAL_FOCUS_ITEM)
                .unlockedBy("has_chorus_fruit", has(Items.CHORUS_FRUIT))
                .save(recipeOutput);

        // Upgrading copper, iron, gold, diamond, emerald
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.IRON_INGOT, 1)
                .requires(ModItems.ALCHEMICAL_FOCUS_ITEM)
                .requires(Items.COPPER_INGOT, 4)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:copper_to_iron");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.GOLD_INGOT, 1)
                .requires(ModItems.ALCHEMICAL_FOCUS_ITEM)
                .requires(Items.IRON_INGOT, 4)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:iron_to_gold");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.DIAMOND, 1)
                .requires(ModItems.ALCHEMICAL_FOCUS_ITEM)
                .requires(Items.GOLD_INGOT, 4)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:gold_to_diamond");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.EMERALD, 1)
                .requires(ModItems.ALCHEMICAL_FOCUS_ITEM)
                .requires(Items.DIAMOND, 4)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:diamond_to_emerald");

        // Downgrading copper, iron, gold, diamond, emerald
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.COPPER_INGOT, 4)
                .requires(ModItems.ALCHEMICAL_SEPARATOR)
                .requires(Items.IRON_INGOT, 1)
                .unlockedBy("has_alchemical_seperator", has(ModItems.ALCHEMICAL_SEPARATOR))
                .save(recipeOutput, "alchemicalfocusmod:iron_to_copper");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.IRON_INGOT, 4)
                .requires(ModItems.ALCHEMICAL_SEPARATOR)
                .requires(Items.GOLD_INGOT, 1)
                .unlockedBy("has_alchemical_seperator", has(ModItems.ALCHEMICAL_SEPARATOR))
                .save(recipeOutput, "alchemicalfocusmod:gold_to_iron");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.GOLD_INGOT, 4)
                .requires(ModItems.ALCHEMICAL_SEPARATOR)
                .requires(Items.DIAMOND, 1)
                .unlockedBy("has_alchemical_seperator", has(ModItems.ALCHEMICAL_SEPARATOR))
                .save(recipeOutput, "alchemicalfocusmod:diamond_to_gold");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.DIAMOND, 4)
                .requires(ModItems.ALCHEMICAL_SEPARATOR)
                .requires(Items.EMERALD, 1)
                .unlockedBy("has_alchemical_seperator", has(ModItems.ALCHEMICAL_SEPARATOR))
                .save(recipeOutput, "alchemicalfocusmod:emerald_to_diamond");

        // Upgrading diamond to ancient debris
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.ANCIENT_DEBRIS, 1)
                .requires(ModItems.ALCHEMICAL_FOCUS_ITEM)
                .requires(Items.GLOWSTONE)
                .requires(Items.DIAMOND, 3)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:diamond_to_ancient_debris");

        // Charcoal to Coal
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.COAL, 1)
                .requires(ModItems.ALCHEMICAL_FOCUS_ITEM)
                .requires(Items.CHARCOAL, 4)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:charcoal_to_coal");


        // Logs to Charcoal
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.CHARCOAL, 8)
                .pattern("LLL")
                .pattern("LAL")
                .pattern("LLL")
                .define('L', ItemTags.LOGS)
                .define('A', ModItems.ALCHEMICAL_FOCUS_ITEM)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:logs_to_charcoal");

        // Iron to pearls
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.ENDER_PEARL, 2)
                .pattern("IFI")
                .pattern("FAF")
                .pattern("IFI")
                .define('I', Items.IRON_INGOT)
                .define('F', Items.ROTTEN_FLESH)
                .define('A', ModItems.ALCHEMICAL_FOCUS_ITEM)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:iron_to_ender_pearl");

        // Gold to blaze rod
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.BLAZE_ROD, 2)
                .requires(ModItems.ALCHEMICAL_FOCUS_ITEM)
                .requires(Items.BLAZE_ROD)
                .requires(Items.GOLD_INGOT)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:gold_to_blaze");

        // Quartz to Amethyst
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.AMETHYST_SHARD, 1)
                .requires(ModItems.ALCHEMICAL_FOCUS_ITEM)
                .requires(Items.QUARTZ, 4)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:quartz_to_amethyst");

        // Rotten Flesh - Leather
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.LEATHER, 1)
                .requires(ModItems.ALCHEMICAL_FOCUS_ITEM)
                .requires(Items.ROTTEN_FLESH)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:rotten_flesh_to_leather");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.ROTTEN_FLESH, 1)
                .requires(ModItems.ALCHEMICAL_FOCUS_ITEM)
                .requires(Items.LEATHER)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:leather_to_rotten_flesh");

        // Infused Coal recipe
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.INFUSED_COAL, 1)
                .pattern("CCC")
                .pattern("CAC")
                .pattern("CCC")
                .define('C', Items.COAL)
                .define('A', ModItems.ALCHEMICAL_FOCUS_ITEM)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:coal_to_infused_coal");

        // Essence Fragment recipes
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ESSENCE_FRAGMENT, 1)
                .pattern("CCC")
                .pattern("CAC")
                .pattern("CCC")
                .define('C', ModItems.INFUSED_COAL)
                .define('A', ModItems.ALCHEMICAL_VORTEX)
                .unlockedBy("has_alchemical_vortex", has(ModItems.ALCHEMICAL_VORTEX))
                .save(recipeOutput, "alchemicalfocusmod:infused_coal_to_fragment");
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.INFUSED_COAL, 8)
                .requires(ModItems.ALCHEMICAL_SEPARATOR)
                .requires(ModItems.ESSENCE_FRAGMENT)
                .unlockedBy("has_alchemical_vortex", has(ModItems.ALCHEMICAL_VORTEX))
                .save(recipeOutput, "alchemicalfocusmod:fragment_to_infused_coal");

        // Alchemical Essence recipes
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ALCHEMICAL_ESSENCE, 1)
                .pattern("FFF")
                .pattern("FAF")
                .pattern("FFF")
                .define('F', ModItems.ESSENCE_FRAGMENT)
                .define('A', ModItems.ALCHEMICAL_VORTEX)
                .unlockedBy("has_alchemical_vortex", has(ModItems.ALCHEMICAL_VORTEX))
                .save(recipeOutput, "alchemicalfocusmod:fragment_to_essence");
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.ESSENCE_FRAGMENT, 8)
                .requires(ModItems.ALCHEMICAL_SEPARATOR)
                .requires(ModItems.ALCHEMICAL_ESSENCE)
                .unlockedBy("has_alchemical_vortex", has(ModItems.ALCHEMICAL_VORTEX))
                .save(recipeOutput, "alchemicalfocusmod:essence_to_fragment");


        // Alchemical Essence uses
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.DIAMOND, 8)
                .requires(ModItems.ALCHEMICAL_FOCUS_ITEM)
                .requires(ModItems.ALCHEMICAL_ESSENCE)
                .requires(Items.DIAMOND, 4)
                .unlockedBy("has_alchemical_essence", has(ModItems.ALCHEMICAL_ESSENCE))
                .save(recipeOutput, "alchemicalfocusmod:essence_to_diamonds");

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.CHORUS_FLOWER, 32)
                .requires(ModItems.ALCHEMICAL_FOCUS_ITEM)
                .requires(ModItems.ALCHEMICAL_ESSENCE)
                .requires(Items.CHORUS_FRUIT)
                .unlockedBy("has_alchemical_essence", has(ModItems.ALCHEMICAL_ESSENCE))
                .save(recipeOutput, "alchemicalfocusmod:essence_to_chorus_flower");


        // Infused Ender Pearl recipe
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.INFUSED_ENDER_PEARL, 1)
                .pattern(" E ")
                .pattern("EAE")
                .pattern(" E ")
                .define('E', Items.ENDER_PEARL)
                .define('A', ModItems.ALCHEMICAL_FOCUS_ITEM)
                .unlockedBy("has_alchemical_focus_item", has(ModItems.ALCHEMICAL_FOCUS_ITEM))
                .save(recipeOutput, "alchemicalfocusmod:pearls_to_infused_pearls");

        // Unstable Fragment recipes
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.UNSTABLE_FRAGMENT, 1)
                .pattern("EEE")
                .pattern("EAE")
                .pattern("EEE")
                .define('E', ModItems.INFUSED_ENDER_PEARL)
                .define('A', ModItems.ALCHEMICAL_VORTEX)
                .unlockedBy("has_alchemical_vortex", has(ModItems.ALCHEMICAL_VORTEX))
                .save(recipeOutput, "alchemicalfocusmod:infused_pearl_to_fragment");
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.INFUSED_ENDER_PEARL, 8)
                .requires(ModItems.ALCHEMICAL_SEPARATOR)
                .requires(ModItems.UNSTABLE_FRAGMENT)
                .unlockedBy("has_alchemical_vortex", has(ModItems.ALCHEMICAL_VORTEX))
                .save(recipeOutput, "alchemicalfocusmod:fragment_to_infused_pearl");

        // Unstable Essence recipes
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.UNSTABLE_ESSENCE, 1)
                .pattern("FFF")
                .pattern("FAF")
                .pattern("FFF")
                .define('F', ModItems.UNSTABLE_FRAGMENT)
                .define('A', ModItems.ALCHEMICAL_VORTEX)
                .unlockedBy("has_alchemical_vortex", has(ModItems.ALCHEMICAL_VORTEX))
                .save(recipeOutput, "alchemicalfocusmod:unstable_fragment_to_essence");
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.UNSTABLE_FRAGMENT, 8)
                .requires(ModItems.ALCHEMICAL_SEPARATOR)
                .requires(ModItems.UNSTABLE_ESSENCE)
                .unlockedBy("has_alchemical_vortex", has(ModItems.ALCHEMICAL_VORTEX))
                .save(recipeOutput, "alchemicalfocusmod:unstable_essence_to_fragment");



        // Teleporter Wand
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.TELEPORTER_WAND, 1)
                .pattern("  P")
                .pattern(" S ")
                .pattern("S  ")
                .define('P', ModItems.INFUSED_ENDER_PEARL)
                .define('S', Items.STICK)
                .unlockedBy("has_infused_ender_pearl", has(ModItems.INFUSED_ENDER_PEARL))
                .save(recipeOutput);
    }
}
