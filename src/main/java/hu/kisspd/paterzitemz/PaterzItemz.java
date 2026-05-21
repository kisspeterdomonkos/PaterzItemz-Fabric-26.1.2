package hu.kisspd.paterzitemz;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PaterzItemz implements ModInitializer {
	public static final String MOD_ID = "paterzitemz";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModBlocks.initialize();
        ModBlockEntities.initialize();
        ModItems.initialize();
        ModOreGeneration.generateOres();
	}
}