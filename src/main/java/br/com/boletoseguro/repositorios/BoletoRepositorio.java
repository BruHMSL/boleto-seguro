package br.com.boletoseguro.repositorios;

import br.com.boletoseguro.entidades.Boleto;
import br.com.boletoseguro.entidades.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BoletoRepositorio extends JpaRepository<Boleto, UUID> {
    List<Boleto> findByUsuarioOrderByDataSubmissaoDesc(Usuario usuario);
}
