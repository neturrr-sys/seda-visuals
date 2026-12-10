package ru.seda.visuals;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SedaVisualsClient implements ClientModInitializer {

    public static final String MOD_ID = "seda_visuals";
    public static final Logger LOGGER = LoggerFactory.getLogger("Seda Visuals");

    @Override
    public void onInitializeClient() {
        LOGGER.info("Seda Visuals загружен");
    }
}

