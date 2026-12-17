package dev.gabriel.curriculo_ats.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import dev.gabriel.curriculo_ats.DTO.AnaliseResponse;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class GeminiService {

    private final Client client;
    private final ObjectMapper objectMapper;


    public GeminiService (){
        this.client = new Client();
        this.objectMapper = new ObjectMapper();
    }

    public AnaliseResponse analisarCurriculo(String curriculo, String vaga){
        String prompt = """
            Você é um especialista em recrutamento e sistemas ATS.
            Compare o currículo abaixo com a descrição da vaga.
            Regras:
            - NÃO invente experiências, ferramentas ou habilidades que não estejam no currículo.
            - Adapte e melhore a escrita do currículo para destacar os termos relevantes da vaga.
            - Retorne APENAS um JSON válido exatamente com esta estrutura:
            {
              "palavrasEncontradas": ["termo1", "termo2"],
              "palavrasFaltando": ["termo3", "termo4"],
              "curriculoOtimizado": "texto completo do currículo reescrito"
            }

            Currículo:
            %s

            Vaga:
            %s
            """.formatted(curriculo, vaga);

        GenerateContentConfig config = GenerateContentConfig.builder()
                .responseMimeType("application/json")
                .build();

        GenerateContentResponse response = client.models.generateContent(
                "gemini-3.5-flash-lite",
                prompt,
                config
        );
        try {
            return objectMapper.readValue(response.text(), AnaliseResponse.class);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao processar resposta da IA", e);
        }
    }
}
