package dev.gabriel.curriculo_ats.DTO;

import lombok.Data;

import java.util.List;

@Data
public class AnaliseResponse {

    private List<String> palavrasEncontradas;
    private List<String> palavrasFaltando;
    private String curriculoOtimizado;

}
