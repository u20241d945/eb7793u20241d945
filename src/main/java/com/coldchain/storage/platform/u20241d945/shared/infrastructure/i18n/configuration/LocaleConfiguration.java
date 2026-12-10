package com.coldchain.storage.platform.u20241d945.shared.infrastructure.i18n.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

import java.util.List;
import java.util.Locale;

/** Resolves request messages from Accept-Language with English as the default. */
@Configuration
public class LocaleConfiguration {
    @Bean
    public LocaleResolver localeResolver() {
        var resolver = new AcceptHeaderLocaleResolver();
        resolver.setSupportedLocales(List.of(Locale.ENGLISH, Locale.US, Locale.forLanguageTag("es"),
                Locale.forLanguageTag("es-PE")));
        resolver.setDefaultLocale(Locale.ENGLISH);
        return resolver;
    }
}
