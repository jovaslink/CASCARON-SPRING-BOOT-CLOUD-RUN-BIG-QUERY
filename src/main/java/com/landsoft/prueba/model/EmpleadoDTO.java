package com.landsoft.prueba.model;

// representa a un empleado de landsoft, se usa para enviar informacion simple al frontend en formato json
public class EmpleadoDTO {

    private String nombre;
    private String email;

    // constructor vacio requerido por frameworks de serializacion
    public EmpleadoDTO() {}

    public EmpleadoDTO(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }
}
