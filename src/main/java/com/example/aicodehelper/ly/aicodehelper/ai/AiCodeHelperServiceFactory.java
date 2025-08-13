package com.example.aicodehelper.ly.aicodehelper.ai;


import com.example.aicodehelper.ly.aicodehelper.ai.tools.InterviewQuestionTool;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiCodeHelperServiceFactory {
    @Resource

    private ChatModel myQwenChatModel;
    @Resource
    private ContentRetriever contentRetriever;
    @Resource
    private StreamingChatModel streamingChatModel;
    @Bean
    public   AiCodeHelperService aiCodeHelperService(){
        //会话记忆
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);

        AiCodeHelperService aiCodeHelperService=AiServices.builder(AiCodeHelperService.class)
                .chatModel(myQwenChatModel)
                .streamingChatModel(streamingChatModel)//流式输出
                .chatMemoryProvider(memoryId ->MessageWindowChatMemory.withMaxMessages(10))//会话独立
                .contentRetriever(contentRetriever)//rag 检索增强
                .tools(new InterviewQuestionTool())
                .chatMemory(chatMemory).build();
        return aiCodeHelperService;
    }

}
