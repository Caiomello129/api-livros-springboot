package br.com.catalogo.apilivros.controller;

import br.com.catalogo.apilivros.model.Livro;
import br.com.catalogo.apilivros.repository.LivroRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/livros")
public class LivroController {
    private final LivroRepository repository;

    public LivroController(LivroRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public Map<String, Object> listar() {
        List<Livro> livros = repository.findAll(Sort.by("id"));
        return Map.of("quantidade", livros.size(), "livros", livros);
    }

    @PostMapping
    public ResponseEntity<Livro> cadastrar(@RequestBody Livro dados) {
        validar(dados);
        Livro livro = new Livro(dados.getTitulo().trim(), dados.getAutor().trim(),
                dados.getAno(), dados.getGenero().trim());
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(livro));
    }

    @PutMapping("/{id}")
    public Livro atualizar(@PathVariable Long id, @RequestBody Livro dados) {
        Livro livro = buscar(id);
        validar(dados);
        livro.setTitulo(dados.getTitulo().trim());
        livro.setAutor(dados.getAutor().trim());
        livro.setAno(dados.getAno());
        livro.setGenero(dados.getGenero().trim());
        return repository.save(livro);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        repository.delete(buscar(id));
        return ResponseEntity.noContent().build();
    }

    private Livro buscar(Long id) {
        if (id <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID inválido.");
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado."));
    }

    private void validar(Livro livro) {
        validarTexto(livro.getTitulo(), "titulo");
        validarTexto(livro.getAutor(), "autor");
        validarTexto(livro.getGenero(), "genero");
        if (livro.getAno() == null || livro.getAno() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O campo ano deve ser um inteiro positivo.");
        }
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank() || valor.trim().length() > 1000) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "O campo " + campo + " deve ser um texto não vazio de até 1000 caracteres.");
        }
    }
}
