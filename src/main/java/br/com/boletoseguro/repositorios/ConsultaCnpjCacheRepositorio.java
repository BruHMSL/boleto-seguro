package br.com.boletoseguro.repositorios;

import br.com.boletoseguro.entidades.ConsultaCnpjCache;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultaCnpjCacheRepositorio extends JpaRepository<ConsultaCnpjCache, String> {
}
