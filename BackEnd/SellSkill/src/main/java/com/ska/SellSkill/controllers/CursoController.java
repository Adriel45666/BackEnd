package com.ska.SellSkill.controllers;

import com.ska.SellSkill.dto.CursoDTO;
import com.ska.SellSkill.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin(origins = "*") // Permitir requisições de qualquer origem
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @GetMapping
    public List<CursoDTO> listarTodos() {
        return cursoService.listarCursos();
    }
}