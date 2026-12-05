package fuzs.easyshulkerboxes.fabric.client;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screens.Screen;

/**
 * Mod Menu entrypoint: this mod has no options of its own, so it opens Item Interactions' LeivurUI screen. That class
 * only exists in the Item Interactions build embedded in this mod's jar (see scripts/embed-item-interactions.sh), and it
 * needs LeivurUI, so it is called by reflection and anything missing means no screen.
 */
public final class EasyShulkerBoxesModMenu implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return EasyShulkerBoxesModMenu::screen;
    }

    private static Screen screen(Screen parent) {
        if (!FabricLoader.getInstance().isModLoaded("leivurui")) return null;
        try {
            return (Screen) Class.forName("fuzs.iteminteractions.fabric.impl.client.ItemInteractionsConfigScreen")
                    .getMethod("create", Screen.class).invoke(null, parent);
        } catch (ReflectiveOperationException | LinkageError e) {
            return null;
        }
    }
}
