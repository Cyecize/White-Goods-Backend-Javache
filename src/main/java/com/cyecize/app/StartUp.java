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
        // Keep SPA_ENABLED and ENABLE_DIRECTORY_INDEX disabled in Toyote so HTML SPA routes
        // flow through GlobalErrorController -> IndexServingServiceImpl (Thymeleaf SEO/OpenGraph/gtag),
        // while Toyote serves all static JS/CSS/images/docs from STATIC_RESOURCE_DIRS with gzip & ETag.
        config.put(JavacheConfigValue.SPA_ENABLED.name(), false);
        config.put(JavacheConfigValue.ENABLE_DIRECTORY_INDEX.name(), false);
        config.put(JavacheConfigValue.ENABLE_GZIP_COMPRESSION.name(), true);
        config.put(JavacheConfigValue.ENABLE_RESOURCE_CACHING.name(), true);
        if (!staticDirs.isBlank()) {
            config.put(JavacheConfigValue.STATIC_RESOURCE_DIRS.name(), staticDirs);
        }

        JavacheEmbedded.startServer(port, config, StartUp.class);
    }
}
