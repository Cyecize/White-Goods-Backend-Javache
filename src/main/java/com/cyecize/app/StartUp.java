package com.cyecize.app;

import com.cyecize.javache.JavacheConfigValue;
import com.cyecize.javache.embedded.JavacheEmbedded;
import com.cyecize.summer.DispatcherSolet;
import java.util.HashMap;
import java.util.Map;

public class StartUp extends DispatcherSolet {

    public StartUp() {

    }

    public static void main(String[] args) {
        final int port = Integer.parseInt(System.getenv().getOrDefault("SERVER_PORT", "8000"));
        final String staticDirs = System.getenv().getOrDefault("STATIC_RESOURCE_DIRS", "");

        final Map<String, Object> config = new HashMap<>();
        config.put(JavacheConfigValue.SPA_ENABLED.name(), true);
        config.put(JavacheConfigValue.SPA_INDEX_FILE.name(), "/index.html");
        config.put(JavacheConfigValue.SPA_EXCLUDE_PREFIXES.name(), "/api,/ws");
        // Keep directory index disabled in Toyote so '/' is rendered through Thymeleaf with SEO/OpenGraph/gtag metadata
        config.put(JavacheConfigValue.ENABLE_DIRECTORY_INDEX.name(), false);
        config.put(JavacheConfigValue.ENABLE_GZIP_COMPRESSION.name(), true);
        config.put(JavacheConfigValue.ENABLE_RESOURCE_CACHING.name(), true);
        if (!staticDirs.isBlank()) {
            config.put(JavacheConfigValue.STATIC_RESOURCE_DIRS.name(), staticDirs);
        }

        JavacheEmbedded.startServer(port, config, StartUp.class);
    }
}
