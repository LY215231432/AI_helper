package com.example.aicodehelper.ly.aicodehelper.ai.guardrail;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.guardrail.InputGuardrail;
import dev.langchain4j.guardrail.InputGuardrailResult;



import java.util.Set;

public class SafeInputGuarddrail implements InputGuardrail {

    // 敏感词集合
    private static final Set<String> sensitiveWords = Set.of("kill", "evil");

    /**
     * 校验用户输入是否合法
     */
    @Override
    public InputGuardrailResult validate(UserMessage userMessage) {
        // 将用户输入内容转为小写，避免大小写干扰
        String inputText = userMessage.singleText().toLowerCase();

        // 按照非单词字符分割，提取每个词
        String[] words = inputText.split("\\W+");

        // 遍历每个词，检查是否包含敏感词
        for (String word : words) {
            if (sensitiveWords.contains(word)) {
                return fatal("Sensitive word detected: " + word);
            }
        }

        return success();
    }
}
