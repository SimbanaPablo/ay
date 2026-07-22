package com.programacion.services;

import com.programacion.rest.ChatResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RagService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    @Value("classpath:/prompts/systemPrompt.st")
    Resource systemPrompt;

    public RagService(ChatClient.Builder builder, VectorStore vectorStore){
        this.chatClient = builder.build();
        this.vectorStore = vectorStore;
    }

    public ChatResponse answer(String message){

        var request = SearchRequest.builder()
                .query(message)
                .topK(3)
                .build();
        List<Document> retrieval = vectorStore.similaritySearch(request);

        String contexto = retrieval.stream()
                .map(Document::getText)
                .reduce("",(a,b) -> a + System.lineSeparator() + b)
                .trim();

        String answer = chatClient.prompt()
                .system(spec -> spec
                        .text(systemPrompt)
                        .param("contexto",contexto))
                .user(message)
                .call()
                .content();

        List<String> source = retrieval.stream()
                .map(Document::getText)
                .toList();

        return new ChatResponse(answer, source);
    }
}
