package io.github.fatec.repository;

import io.github.fatec.entity.Tempo;

public interface TempoRepository {
    Tempo save(Tempo Tempo);
    Tempo save(Tempo tempo, String respostaApiCompleta);
}