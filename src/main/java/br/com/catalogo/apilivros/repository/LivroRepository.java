package br.com.catalogo.apilivros.repository;

import br.com.catalogo.apilivros.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}
