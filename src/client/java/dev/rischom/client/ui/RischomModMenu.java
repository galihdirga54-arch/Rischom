package dev.rischom.client.ui;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

/** Exposes the RISCHOM Control Center through the Mod Menu config button. */
public final class RischomModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return RischomConfigScreen::new;
    }
}
