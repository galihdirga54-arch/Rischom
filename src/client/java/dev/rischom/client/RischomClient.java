package dev.rischom.client;

import net.fabricmc.api.ClientModInitializer;
import dev.rischom.Rischom;

/** Client bootstrap reserved for UI and rendering modules. */
public final class RischomClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Rischom.LOGGER.info("RISCHOM client systems bootstrap.");
    }
}
