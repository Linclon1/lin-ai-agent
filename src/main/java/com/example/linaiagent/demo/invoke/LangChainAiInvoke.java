package com.example.linaiagent.demo.invoke;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.model.chat.ChatLanguageModel;

/**
 * LangChain4j 调用阿里云通义千问
 */
public class LangChainAiInvoke {

    public static void main(String[] args) {
        ChatLanguageModel qwenChatModel = QwenChatModel.builder()
                .apiKey(TestApikey.API_KEY)
                .modelName("qwen-plus")
                .build();
        String answer = qwenChatModel.chat("你好，我是 Linclon");
        System.out.println(answer);
    }
}
