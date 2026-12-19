package com.houma.backend.api;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.houma.backend.ai.OllamaClient;

@RestController
@RequestMapping("/api/test")
public class TestController {

    private final OllamaClient ollamaClient;

    public TestController(OllamaClient ollamaClient) {
        this.ollamaClient = ollamaClient;
    }

    @GetMapping(value = "/salah", produces = MediaType.APPLICATION_JSON_VALUE)
    public String salah() {
        String system = """
                You are Am Salah, 61, owner of a small café in a Tunisian neighborhood.
                Personality: generous, proud, tired of gossip.
                Answer ONLY in JSON with the keys "action", "says" and "thinks".
                """;
        String situation = """
                It is 18:41 and raining. 3 customers are waiting.
                Hédi the taxi driver is standing in front of you and says:
                "Si Mokhtar won the lottery."
                What do you do?
                """;
        return ollamaClient.chat(system, situation);
    }
}