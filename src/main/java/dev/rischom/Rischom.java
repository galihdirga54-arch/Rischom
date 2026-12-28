package dev.rischom;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Common entrypoint. Client-only code must not be referenced from this class. */
public final class Rischom implements ModInitializer {
    public static final String MOD_ID = "rischom";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("RISCHOM foundation initialized ({}).", MOD_ID);
    }
}
