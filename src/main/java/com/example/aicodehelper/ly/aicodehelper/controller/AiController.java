package com.example.aicodehelper.ly.aicodehelper.controller;

import com.example.aicodehelper.ly.aicodehelper.ai.AiCodeHelperService;
import dev.langchain4j.service.UserMessage;
import jakarta.annotation.Resource;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/ai")
public class AiController {
    @Resource
    private AiCodeHelperService aiCodeHelperService;
    @GetMapping("/chat")
    public Flux<ServerSentEvent<String>> chat(String message){
        return aiCodeHelperService.chatStream(message)
                .map(chunk -> ServerSentEvent.<String>builder()
                .data(chunk)
                .build());
    }

}
