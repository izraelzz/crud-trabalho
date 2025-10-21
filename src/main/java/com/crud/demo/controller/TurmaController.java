package com.crud.demo.controller;

import com.crud.demo.model.Turma;
import com.crud.demo.repository.TurmaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/turmas")
public class TurmaController {

    @Autowired
    private TurmaRepository turmaRepository;

    // Criar nova turma
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Turma adicionar(@RequestBody Turma turma) {
        return turmaRepository.save(turma);
    }

    // Listar todas as turmas
    @GetMapping
    public List<Turma> listar() {
        return turmaRepository.findAll();
    }

    // Buscar turma por ID
    @GetMapping("/{id}")
    public Turma buscar(@PathVariable Long id) {
        Optional<Turma> turma = turmaRepository.findById(id);
        return turma.orElse(null);
    }

    // Atualizar turma
    @PutMapping("/{id}")
    public Turma atualizar(@PathVariable Long id, @RequestBody Turma turmaAtualizada) {
        return turmaRepository.findById(id)
                .map(turma -> {
                    turma.setNome(turmaAtualizada.getNome());
                    return turmaRepository.save(turma);
                })
                .orElse(null);
    }

    // Deletar turma
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        turmaRepository.deleteById(id);
    }
}
