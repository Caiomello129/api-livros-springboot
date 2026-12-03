package br.com.catalogo.apilivros.config;

import br.com.catalogo.apilivros.model.Livro;
import br.com.catalogo.apilivros.repository.LivroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Component
public class DadosIniciais implements CommandLineRunner {
    private final LivroRepository repository;
    private final JdbcTemplate jdbc;

    public DadosIniciais(LivroRepository repository, JdbcTemplate jdbc) {
        this.repository = repository;
        this.jdbc = jdbc;
    }

    @Override
    @Transactional
    public void run(String... args) {
        jdbc.execute("CREATE TABLE IF NOT EXISTS carga_inicial (id INT PRIMARY KEY)");
        Integer total = jdbc.queryForObject("SELECT COUNT(*) FROM carga_inicial WHERE id = 1", Integer.class);
        if (total != null && total > 0) return;

        if (repository.count() == 0) {
            repository.saveAll(List.of(
                new Livro("Harry Potter e a Pedra Filosofal", "J. K. Rowling", 1997, "Fantasia"),
                new Livro("O Hobbit", "J. R. R. Tolkien", 1937, "Fantasia"),
                new Livro("Dom Casmurro", "Machado de Assis", 1899, "Romance")
            ));
        }
        jdbc.update("INSERT INTO carga_inicial (id) VALUES (1)");
    }
}
