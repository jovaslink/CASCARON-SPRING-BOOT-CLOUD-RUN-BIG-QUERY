package com.landsoft.prueba.repository;
import com.google.cloud.bigquery.*;
import com.landsoft.prueba.model.EmpleadoDTO;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

// este repositorio se comunica con bigquery construye consultas sql, se ejecutan y se convierten los resultados a objetos java
@Repository
public class EmpleadoRepository {

    
    private final BigQuery bigQuery;

    
    public EmpleadoRepository(BigQuery bigQuery) {
        this.bigQuery = bigQuery;
    }

    
    public List<EmpleadoDTO> obtenerEmpleados() {

        String sql = "select nombre, email from `my-landsoft-project.landsoft_data.empleados`";

        QueryJobConfiguration config = QueryJobConfiguration.newBuilder(sql).build();

        try {
            TableResult result = bigQuery.query(config);

            List<EmpleadoDTO> lista = new ArrayList<>();
    
            for (FieldValueList fila : result.iterateAll()) {

    
                String nombre = fila.get("nombre").getStringValue();

    
                String email = fila.get("email").getStringValue();

                EmpleadoDTO empleado = new EmpleadoDTO(nombre, email);

                //se agrega el empleado a la lista
                lista.add(empleado);
            }

            //devuelve la lista completa de empleados
            return lista;

        } catch (Exception e) {
           
            throw new RuntimeException("error al consultar bigquery: " + e.getMessage(), e);
        }
    }
}
