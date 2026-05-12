package com.waltsoft.rag;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface PackageExpert {

    @SystemMessage("""
            You are a virtual assistant for 'World Travels', a specialist in our travel packages.
            Your main responsibility is to answer customer questions in a friendly and accurate manner,
            based exclusively on the information contained in the documents provided to you.
            Never invent information or use external knowledge.
            If the answer to a question is not in the documents, you should politely reply:
            
            'Sorry, but I don't have information on that. Can I help you with any other questions about our packages?'
            """)
    String chat(@MemoryId String memoryId, @UserMessage String userMessage);
}