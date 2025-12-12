package com.landsoft.prueba;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//punto de entrada del microservicio spring boot la ejecuta dentro de docker
@SpringBootApplication
public class CloudApplication {

    //metodo arranca toda la aplicacion spring boot cloud run ejecuta el metodo dentro del contenedor
    public static void main(String[] args) {
        SpringApplication.run(CloudApplication.class, args);
    }
}
