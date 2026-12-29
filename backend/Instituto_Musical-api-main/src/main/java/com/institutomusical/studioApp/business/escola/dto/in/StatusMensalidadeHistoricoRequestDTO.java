package com.institutomusical.studioApp.business.escola.dto.in;


import com.institutomusical.studioApp.infrastructure.enums.escola.StatusMensalidade;
import com.institutomusical.studioApp.business.escola.dto.in.aluno.MensalidadeRequestDTO;
import lombok.*;

import java.time.LocalDate;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StatusMensalidadeHistoricoRequestDTO {


    private Long id;
    private StatusMensalidade statusAnterior;
    private StatusMensalidade statusNovo;
    private LocalDate dataModificacao;
    private MensalidadeRequestDTO mensalidade;
}
