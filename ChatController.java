package com.programacion.examen.rest;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@RestController
public class ChatController {

    final ChatClient chatClient;
    final VectorStore vectorStore;

    @Value("classpath:/prompts/systemPrompt.st")
    Resource systemPrompt;

    public ChatController(ChatClient.Builder builder, VectorStore vectorStore) {
        this.vectorStore = vectorStore;
        this.chatClient = builder.defaultAdvisors(new SimpleLoggerAdvisor()).build();
    }

    private QuestionAnswerAdvisor getRagAdvisor(String query) {
        return QuestionAnswerAdvisor.builder(vectorStore)
                .searchRequest(SearchRequest.builder().query(query).topK(3).build())
                .build();
    }

    @PostMapping(value = "/chat", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(@RequestBody ChatRequest request) {
        return chatClient.prompt()
                .system(s -> s.text(systemPrompt).param("normativa", ""))
                .user(request.message())
                .advisors(getRagAdvisor(request.message()))
                .call()
                .content();
    }

    @PostMapping(path = "/api/chat", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> streamChat(@RequestBody ChatRequest request) {
        if (request.message() == null || request.message().isBlank()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío");
        }

        Flux<ServerSentEvent<String>> tokens = chatClient.prompt()
                .user(request.message())
                .advisors(getRagAdvisor(request.message()))
                .stream()
                .content()
                .map(chunk -> ServerSentEvent.<String>builder(chunk).event("token")
                        .data(Base64.getEncoder().encodeToString(chunk.getBytes(StandardCharsets.UTF_8))).build());

        Flux<ServerSentEvent<String>> done = Flux.just(ServerSentEvent.<String>builder().event("done").data("[DONE]").build());

        return tokens.concatWith(done)
                .onErrorResume(e -> Flux.just(ServerSentEvent.<String>builder().event("error").data(e.getMessage()).build()));
    }
}
