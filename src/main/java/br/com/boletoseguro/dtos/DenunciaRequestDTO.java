package br.com.boletoseguro.dtos;

import br.com.boletoseguro.entidades.Denuncia;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DenunciaRequestDTO {

    @NotNull(message = "Escolha o motivo da denúncia")
    private Denuncia.Motivo motivo;

    @Size(max = 500, message = "A descrição pode ter no máximo 500 caracteres")
    private String descricao;
}
