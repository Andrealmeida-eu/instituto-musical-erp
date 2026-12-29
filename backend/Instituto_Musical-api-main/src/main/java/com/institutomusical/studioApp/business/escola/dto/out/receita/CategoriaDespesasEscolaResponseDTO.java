package com.institutomusical.studioApp.business.escola.dto.out.receita;


import com.institutomusical.studioApp.infrastructure.enums.escola.StatusSoft;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategoriaDespesasEscolaResponseDTO {
    private Long id;
    private String nome;
    private String descricao;
    @Builder.Default
    private boolean ativo = true;
    private StatusSoft status;

}
