package com.example.aicodehelper;

import com.example.aicodehelper.ly.aicodehelper.ai.AiCoderHelper;
import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AiCodeHelperApplicationTests {
    @Resource
    private AiCoderHelper aiCoderHelper;
    @Test
    void contextLoads() {
        aiCoderHelper.chat("你好，我是刘源");
    }
    @Test
    void chatWithMessage(){
        UserMessage userMessage1= UserMessage.from(
                TextContent.from("描述图片"),
                ImageContent.from("http://www.codefather.cn/logo.png")
                );
        aiCoderHelper.chatWithMessage(userMessage1);



    }
}
