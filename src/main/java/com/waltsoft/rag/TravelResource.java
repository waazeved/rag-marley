package com.waltsoft.rag;


import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;

@Path("/travel-chat")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TravelResource {

    @Inject
    PackageExpert expert;

    @POST
    @Operation(summary = "Conversar com o especialista em pacotes",
            description = "Envia uma pergunta para o Marley sobre as viagens disponíveis.")
    public ChatResponse ask(@RequestBody ChatRequest request) {
        // Chamando o seu expert com um ID de memória fixo para teste
        String aiAnswer = expert.chat("user-session-123", request.message());
        return new ChatResponse(aiAnswer);
    }

    // DTO simples para receber a pergunta
    public record ChatRequest(String message) {
    }

    // DTO para a resposta
    public record ChatResponse(String answer) {
    }
}