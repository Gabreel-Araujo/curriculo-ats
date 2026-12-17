package dev.gabriel.curriculo_ats.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AnaliseRequest {

    @NotBlank(message = "Cole o seu currículo antes de analisar.")
    private String curriculo;
    @NotBlank(message = "Cole a descrição da vaga antes de analisar.")
    private String vaga;

}
