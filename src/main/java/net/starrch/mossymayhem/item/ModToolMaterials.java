package net.starrch.mossymayhem.item;

import net.starrch.mossymayhem.tags.ModTags;
import net.minecraft.world.item.ToolMaterial;

public class ModToolMaterials {
	public static final ToolMaterial MOSS = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_MOSS_TOOL,
	59, 2.0F, 0.0F, 15, ModTags.Items.MOSS_REPAIRABLES);

	public static final ToolMaterial DRIED_MOSS = new ToolMaterial(ModTags.Blocks.INCORRECT_FOR_MOSS_TOOL,
	59, 2.0F, 1.0F, 15, ModTags.Items.DORMANT_MOSS_REPAIRABLES);

}
