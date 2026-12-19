package com.cyecize.app.config;

import com.cyecize.javache.JavacheConfigValue;
import com.cyecize.javache.services.JavacheConfigService;
import com.cyecize.solet.SoletConstants;
import com.cyecize.summer.common.annotations.Bean;
import com.cyecize.summer.common.annotations.BeanConfig;
import com.cyecize.summer.common.annotations.Configuration;
import com.cyecize.summer.utils.PathUtils;
import java.nio.charset.StandardCharsets;
import lombok.RequiredArgsConstructor;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.FileTemplateResolver;

@BeanConfig
@RequiredArgsConstructor
public class ThymeleafBeanConfig {
    // TODO: update summer so that default template engine can be replaced with thymeleaf

    @Configuration(SoletConstants.SOLET_CONFIG_ASSETS_DIR)
    private final String assetsDir;

    @Configuration(SoletConstants.SOLET_CFG_WORKING_DIR)
    private final String workingDir;

    @Configuration(SoletConstants.SOLET_CONFIG_SERVER_CONFIG_SERVICE_KEY)
    private final JavacheConfigService serverCfg;

    @Bean
    public TemplateEngine templateEngine() {
        final TemplateEngine engine = new TemplateEngine();

        // Check Javache 1.4 STATIC_RESOURCE_DIRS first (external SPA bundle dir, e.g. /app/www)
        final String staticDirs = this.serverCfg.getConfigParamString(JavacheConfigValue.STATIC_RESOURCE_DIRS);
        if (staticDirs != null && !staticDirs.isBlank()) {
            for (String dir : staticDirs.split(",")) {
                final String trimmed = dir.trim();
                if (!trimmed.isEmpty()) {
                    engine.addTemplateResolver(this.createResolver(PathUtils.appendPath(trimmed, "")));
                }
            }
        }

        // Fallback: assets dir
        engine.addTemplateResolver(this.createResolver(PathUtils.appendPath(this.assetsDir, "")));

        // Fallback: webapps dir if FE is bundled inside the JAR
        final String webappDir = PathUtils.appendPath(
                this.workingDir,
                this.serverCfg.getConfigParamString(JavacheConfigValue.APP_RESOURCES_DIR_NAME)
        );
        engine.addTemplateResolver(this.createResolver(PathUtils.appendPath(webappDir, "")));

        return engine;
    }

    private FileTemplateResolver createResolver(String prefix) {
        final FileTemplateResolver resolver = new FileTemplateResolver();
        resolver.setCheckExistence(true);
        resolver.setPrefix(prefix);
        resolver.setCharacterEncoding(StandardCharsets.UTF_8.name());
        resolver.setTemplateMode(TemplateMode.HTML);
        return resolver;
    }
}
