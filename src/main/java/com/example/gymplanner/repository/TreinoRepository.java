package com.example.gymplanner.repository;

import com.example.gymplanner.model.Treino;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TreinoRepository extends JpaRepository<Treino, Long> {
    List<Treino> findByDiaSemana(String diaSemana);
}
