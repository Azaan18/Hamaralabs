package com.azaan.hamaralabs.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final AuthInterceptor authInterceptor;

    public WebConfig(AuthInterceptor authInterceptor) {
        this.authInterceptor = authInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // only the API is protected, the html/css/js files stay public
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/users/**", "/activities/**", "/assigned-activities/**",
                        "/submissions/**", "/auth/**");
    }
}
