package me.dio.sdw24.adapters.out;

import feign.FeignException;
import me.dio.sdw24.domain.ports.GenerativeAiService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@ConditionalOnProperty(name = "generative-ai.provider", havingValue = "OLLAMA", matchIfMissing = true)
@FeignClient(name = "ollamaApi", url = "${ollama.base-url}")
public interface OllamaChatService extends GenerativeAiService {

    @PostMapping("/api/chat")
    OllamaChatResponse chat(OllamaChatRequest req);

    @Override
    default String generateContent(String objective, String context) {
        String model = "llama3.2";
        List<Message> messages = List.of(
                new Message("system", objective),
                new Message("user", context)
        );
        OllamaChatRequest req = new OllamaChatRequest(model, messages, false);
        try {
            OllamaChatResponse resp = chat(req);
            return resp.message().content();
        } catch (FeignException httpErrors) {
            return "Erro de comunicação com o Ollama. Verifique se o Ollama está rodando (ollama serve) e se o modelo está instalado (ollama pull llama3.2).";
        } catch (Exception unexpectedError) {
            return "Erro inesperado! O retorno do Ollama não contém os dados esperados: " + unexpectedError.getMessage();
        }
    }

    record OllamaChatRequest(String model, List<Message> messages, boolean stream) { }
    record Message(String role, String content) { }
    record OllamaChatResponse(Message message) { }
}
