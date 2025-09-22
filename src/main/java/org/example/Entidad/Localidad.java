package org.example.Entidad;

import lombok.Builder;

import java.util.HashSet;
import java.util.Set;

@Builder
public class Localidad {
    private Long id;
    private String nombre;

    //Realcion
    private Provincia provincia;
    @Builder.Default
    private Set<Domicilio>  domicilio = new HashSet<>();

    @Override
    public String toString(){
        return "["+ "nombre=" + nombre + ", provincia=" + provincia + ']';
    }
}
