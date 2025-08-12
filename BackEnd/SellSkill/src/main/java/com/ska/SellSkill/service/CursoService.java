package com.ska.SellSkill.service;

import com.ska.SellSkill.dto.CursoDTO;
import com.ska.SellSkill.model.CursoModel;
import com.ska.SellSkill.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public List<CursoDTO> listarCursos() {
        return cursoRepository.findAll().stream()
            .map(curso -> new CursoDTO(curso.getId(), curso.getTitulo(), curso.getDescricao()))
            .collect(Collectors.toList());
    }
}