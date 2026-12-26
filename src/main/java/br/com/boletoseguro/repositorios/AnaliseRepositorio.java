package br.com.boletoseguro.repositorios;

import br.com.boletoseguro.entidades.Analise;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AnaliseRepositorio extends JpaRepository<Analise, UUID> {
    Optional<Analise> findByBoletoId(UUID boletoId);
}
