package com.institutomusical.studioApp.business.auth.dto.out;


import com.institutomusical.studioApp.infrastructure.enums.auth.Role;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioResponseDTO {

    private Long id;
    private String nome;
    private String email;
    private String senha;
    private EnderecoResponseDTO endereco;
    private String telefone;
    private Role role;
}
