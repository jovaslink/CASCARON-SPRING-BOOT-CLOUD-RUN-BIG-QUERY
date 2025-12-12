package com.landsoft.prueba.controller;

import com.landsoft.prueba.model.EmpleadoDTO;
import com.landsoft.prueba.service.EmpleadoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// este controlador expone endpoints http rest
// se encarga de recibir peticiones y devolver respuestas en formato json
@RestController
public class EmpleadoController {

    private final EmpleadoService service;

    public EmpleadoController(EmpleadoService service) {
        this.service = service;
    }

    @GetMapping("/empleados")
    public List<EmpleadoDTO> obtenerEmpleados() {
        return service.getEmpleados();
    }
}
