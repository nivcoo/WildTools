package com.bgsoftware.wildtools.nms.v1_12_R1.recipe;

import com.bgsoftware.wildtools.WildToolsPlugin;
import com.bgsoftware.wildtools.recipes.AdvancedShapedRecipe;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;

public class AdvancedRecipeClassImpl extends ShapedRecipe implements AdvancedShapedRecipe {

    private static final WildToolsPlugin plugin = WildToolsPlugin.getPlugin();

    public AdvancedRecipeClassImpl(String toolName, ItemStack result) {
        super(new NamespacedKey(plugin, "recipe_" + toolName), result);
    }

    @Override
    public AdvancedRecipeClassImpl shape(String... shape) {
        super.shape(shape);
        return this;
    }

    @Override
    public AdvancedRecipeClassImpl setIngredient(char key, ItemStack itemStack) {
        super.setIngredient(key, itemStack.getType(), itemStack.getDurability());
        return this;
    }

    @Override
    public ShapedRecipe toRecipe() {
        return this;
    }

}
