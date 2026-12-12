package net.starrch.mossymayhem.tags;

import net.starrch.mossymayhem.MossyMayhem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
	public static class Blocks {
		public static final TagKey<Block> DORMANT_MOSS = createTag("dormant_moss");

		public static final TagKey<Block> INCORRECT_FOR_MOSS_TOOL = createTag("incorrect_for_moss_tool");
		public static final TagKey<Block> REQUIRES_MOSS_TOOL = createTag("requires_moss_tool");

		private static TagKey<Block> createTag(String name) {
			return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MossyMayhem.MOD_ID, name));
		}}


	public static class Items {
		
		public static final TagKey<Item> MOSS_REPAIRABLES = createTag("moss_repairables");
		public static final TagKey<Item> DORMANT_MOSS_REPAIRABLES = createTag("dormant_moss_repairables");

		private static TagKey<Item> createTag(String name) {
			return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MossyMayhem.MOD_ID, name));
		}}
}
