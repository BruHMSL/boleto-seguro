package br.com.boletoseguro.repositorios;

import br.com.boletoseguro.entidades.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UsuarioRepositorio extends JpaRepository<Usuario, UUID> {
    Optional<Usuario> findByAgenciaAndConta(String agencia, String conta);
}
