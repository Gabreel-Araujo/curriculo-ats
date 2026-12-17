package dev.gabriel.curriculo_ats.controller;

import dev.gabriel.curriculo_ats.DTO.AnaliseRequest;
import dev.gabriel.curriculo_ats.DTO.AnaliseResponse;
import dev.gabriel.curriculo_ats.service.GeminiService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")

public class CurriculoController {

    private final GeminiService geminiService;

    public CurriculoController (GeminiService geminiService){
        this.geminiService = geminiService;
    }
    @PostMapping("/analisar")
    public AnaliseResponse analisar (@Valid @RequestBody AnaliseRequest request){
        return geminiService.analisarCurriculo(request.getCurriculo(), request.getVaga());
    }

}
