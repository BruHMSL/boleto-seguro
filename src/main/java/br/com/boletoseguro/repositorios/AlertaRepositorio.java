package br.com.boletoseguro.repositorios;

import br.com.boletoseguro.entidades.Alerta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AlertaRepositorio extends JpaRepository<Alerta, UUID> {
    List<Alerta> findByAnaliseId(UUID analiseId);
}
