package pe.edu.upeu.ms_curso.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    @GetMapping
    public List<String> listarCursos() {
        return List.of(
            "Java",
            "Spring Boot",
            "Microservicios",
            "API Gateway",
            "Cloud Computing"
        );
    }
}
