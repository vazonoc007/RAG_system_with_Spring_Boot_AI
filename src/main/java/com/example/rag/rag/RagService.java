package com.example.rag.rag;

import com.example.rag.service.AiService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RagService {

    private final AiService aiService;
    private final List<String> documents;

    public RagService(AiService aiService, DocumentLoader loader) {
        this.aiService = aiService;
        this.documents = loader.loadDocuments();
    }

    public String ask(String question) {

        String context = String.join("\n---\n", documents);

        String prompt = """
                Ти асистент який допомагає людині відповідати на питання, використовуючи інформацію з наданого КОНТЕКСТу.
                Використовуй лише інформацію врисутню в КОНТЕКСТі, щоб відповісти на ПИТАННЯ.
                Відповідай виключно українською мовою.
                Якщо в контексті немає відповіді, так і скажи: "Інформація відсутня".

                КОНТЕКСТ:
                %s

                ПИТАННЯ:
                %s
                """.formatted(context, question);

        return aiService.ask(prompt);
    }
}
