package com.size.service;

import com.size.exception.ModelCallException;
import com.size.model.ChatResponseDto;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.metadata.ChatResponseMetadata;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public ChatResponseDto chat(String message) {
        try {
            String normalizedMessage = message == null ? null : message.strip();

            ChatResponse response = chatClient
                    .prompt()
                    .user(normalizedMessage)
                    .call()
                    .chatResponse();

            if (response == null || response.getResult() == null) {
                throw new ModelCallException("模型没有返回有效结果", null);
            }

            ChatResponseMetadata metadata = response.getMetadata();
            Usage usage = metadata.getUsage();

            return new ChatResponseDto(
                    response.getResult().getOutput().getText(),
                    metadata.getModel(),
                    toLong(usage.getPromptTokens()),
                    toLong(usage.getCompletionTokens()),
                    toLong(usage.getTotalTokens()),
                    response.getResult().getMetadata().getFinishReason()
            );
        } catch (ModelCallException e) {
            throw e;
        } catch (RuntimeException e) {
            throw new ModelCallException("模型服务暂时不可用，请稍后重试", e);
        }
    }

    private Long toLong(Integer value) {
        return value == null ? 0L : value.longValue();
    }
}