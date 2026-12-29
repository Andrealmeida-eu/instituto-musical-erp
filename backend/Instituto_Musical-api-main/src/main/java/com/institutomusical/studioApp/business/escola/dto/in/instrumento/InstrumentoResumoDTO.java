package com.institutomusical.studioApp.business.escola.dto.in.instrumento;

import com.alangodoy.studioApp.business.escola.dto.in.conteudo.DisciplinaRequestDTO;

import com.institutomusical.studioApp.infrastructure.enums.escola.InstrumentoTipo;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InstrumentoResumoDTO {
    private Long id;
    private String nome;
    private InstrumentoTipo tipo;
    private Integer quantidadeDeAluno;
    private List<DisciplinaRequestDTO> disciplinas;
    private Integer totalDisciplinas;
}
