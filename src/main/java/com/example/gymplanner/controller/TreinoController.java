package com.example.gymplanner.controller;

import com.example.gymplanner.model.Treino;
import com.example.gymplanner.repository.TreinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/treinos")
@CrossOrigin(origins = "http://localhost:3000")
public class TreinoController {

    @Autowired
    private TreinoRepository repository;

    @GetMapping
    public List<Treino> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{dia}")
    public List<Treino> getByDia(@PathVariable String dia) {
        return repository.findByDiaSemana(dia);
    }

    @PostMapping
    public Treino create(@RequestBody Treino treino) {
        return repository.save(treino);
    }

    @PutMapping("/{id}")
    public Treino update(@PathVariable Long id, @RequestBody Treino treino) {
        treino.setId(id);
        return repository.save(treino);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
