package com.example.aicodehelper.ly.aicodehelper.ai;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import reactor.core.publisher.Flux;

import java.util.List;

//@AiService
public interface AiCodeHelperService {
    @SystemMessage(fromResource = "system-prompt.txt")
    String chat (String userMessage);


    @SystemMessage(fromResource = "system-prompt.txt")
    Report chatForReport (String userMessage);
    //学习报告
    record Report(String name, List<String> suggestions) {};
    //rag
    @SystemMessage(fromResource = "system-prompt.txt")
    Result<String> chatWithRage (String userMessage);

    Flux<String> chatStream(@UserMessage String message);
}
