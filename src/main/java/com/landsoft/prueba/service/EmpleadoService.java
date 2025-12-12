package com.landsoft.prueba.service;
import com.landsoft.prueba.model.EmpleadoDTO;
import com.landsoft.prueba.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

//aqui iria la logica de negocio relacionada con empleados
@Service
public class EmpleadoService {

    //repositorio que se comunica con bigquery
        private final EmpleadoRepository repo;

    //el repositorio se inyecta por el constructor
    public EmpleadoService(EmpleadoRepository repo) {
        this.repo = repo;
    }

    //devuelve la lista de empleados obtenida desde bigquery
    public List<EmpleadoDTO> getEmpleados() {
        return repo.obtenerEmpleados();
    }
}
