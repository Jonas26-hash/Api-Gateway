package pe.edu.upeu.ms_matricula.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/matriculas")
public class MatriculaController {

    @GetMapping
    public List<String> listarMatriculas() {
        return List.of(
            "Matrícula #001 - Juan Pérez",
            "Matrícula #002 - María García",
            "Matrícula #003 - Carlos López",
            "Matrícula #004 - Ana Martínez"
        );
    }
}
