package id.taufiq.pasardana_mcp.config;

import id.taufiq.pasardana_mcp.service.PasardanaService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpServerConfig {
    @Bean
    public ToolCallbackProvider toolCallbacks(PasardanaService pasardanaService) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(pasardanaService)
                .build();
    }
}
