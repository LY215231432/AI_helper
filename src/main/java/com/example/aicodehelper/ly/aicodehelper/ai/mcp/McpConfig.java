package com.example.aicodehelper.ly.aicodehelper.ai.mcp;


import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.mcp.client.DefaultMcpClient;
import dev.langchain4j.mcp.client.McpClient;
import dev.langchain4j.mcp.client.transport.McpTransport;
import dev.langchain4j.mcp.client.transport.http.HttpMcpTransport;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // 表示这是一个配置类
public class McpConfig {

    @Value("${bigmodel.api-key}") // 从配置文件注入 API Key
    private String apiKey;

    @Bean // 注册 Bean 到 Spring 容器
    public McpToolProvider mcpToolProvider() {
        // MCP 传输配置
        McpTransport transport = new HttpMcpTransport.Builder()
                .sseUrl("https://open.bigmodel.cn/api/mcp/web_search/sse?Authorization=" + apiKey)
                .logRequests(true)   // 打开请求日志
                .logResponses(true)  // 打开响应日志
                .build();

        // MCP 客户端构建
        McpClient mcpClient = new DefaultMcpClient.Builder()
                .key("yupiMcpClient")
                .transport(transport)
                .build();

        // MCP 工具提供器
        McpToolProvider toolProvider = McpToolProvider.builder()
                .mcpClients(mcpClient)
                .build();

        return toolProvider;
    }
}
