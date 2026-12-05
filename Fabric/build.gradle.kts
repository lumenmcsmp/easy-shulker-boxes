plugins {
    id("fuzs.multiloader.multiloader-convention-plugins-fabric")
}

dependencies {
    modApi(sharedLibs.fabricapi.fabric)
    modApi(sharedLibs.puzzleslib.fabric)
    modApi(sharedLibs.iteminteractions.fabric)
    include(sharedLibs.iteminteractions.fabric)
    // Mod Menu is optional at runtime; the config screen itself lives in Item Interactions (see EasyShulkerBoxesModMenu).
    modCompileOnly("com.terraformersmc:modmenu:22.0.0-alpha.7") { isTransitive = false }
}

// Extra metadata on top of what the convention plugin generates: the fork's author, the optional LeivurUI config screen.
tasks.withType<net.fabricmc.loom.task.FabricModJsonV1Task>().configureEach {
    json {
        author("LeivurGargiulo")
        recommends("leivurui", ">=0.2.0")
        entrypoint("modmenu", "fuzs.easyshulkerboxes.fabric.client.EasyShulkerBoxesModMenu")
    }
}
