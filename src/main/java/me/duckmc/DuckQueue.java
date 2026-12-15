package me.duckmc;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import org.slf4j.Logger;

import java.nio.file.Path;

@Plugin(
    id = "duckqueue",
    name = "DuckQueue",
    version = "1.0.0",
    authors = {"DuckMC"}
)
public class DuckQueue {

    private final Logger logger;

    @Inject
    public DuckQueue(Logger logger, @DataDirectory Path dataDirectory) {
        this.logger = logger;
    }

    @Subscribe
    public void onProxyInitialize(ProxyInitializeEvent event) {
        logger.info("DuckQueue iniciado com sucesso!");
        logger.info("Sistema de filas da DuckMC carregado.");
    }
}
