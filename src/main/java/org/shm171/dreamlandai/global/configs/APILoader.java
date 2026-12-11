package org.shm171.dreamlandai.global.configs;

import org.shm171.dreamlandai.ai.APILoaderProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class APILoader {
    @Value("${dreamland.api_resource}")
    private String APIPath;
    @Bean
    public APILoaderProvider getAPILoaderProvider() {
        return new APILoaderProvider(this.APIPath);
    }
}
