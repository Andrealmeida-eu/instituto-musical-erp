package com.institutomusical.studioApp.business.prestacoesServicos.converters;

import com.institutomusical.studioApp.business.prestacoesServicos.dtos.out.ItemPedidoResponseDTO;
import com.institutomusical.studioApp.infrastructure.infraPrestacaoServicos.entity.ItemPedido;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ItemPedidoConverter {


    public ItemPedidoResponseDTO toDTO(ItemPedido item) {
        ItemPedidoResponseDTO dto = new ItemPedidoResponseDTO();
        dto.setId(item.getId());
        dto.setPedidoId(item.getPedido().getId());
        dto.setServicoId(item.getServico().getId());
        dto.setServicoNome(item.getServico().getNome() == null ? "" : item.getServico().getNome());
        dto.setQuantidade(item.getQuantidade());
        dto.setPrecoUnitario(item.getPrecoUnitario());
        return dto;
    }
}
