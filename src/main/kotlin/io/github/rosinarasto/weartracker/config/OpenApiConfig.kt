package io.github.rosinarasto.weartracker.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfig {

    @Bean
    fun wearTrackerOpenApi(): OpenAPI = OpenAPI()
        .info(
            Info()
                .title("WearTracker API")
                .description("API for tracking gear and its components.")
                .version("v1")
        )
}
