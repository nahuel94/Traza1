package org.example.Entidad;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;
@Builder
@Getter
@ToString(exclude = "provincia")//Evitamos recursividad
public class Pais {
    private String nombre;

    //Relacion pais provincia
    @Builder.Default
    private Set<Provincia> provincia = new HashSet<>();
    /*
    @Override
    public String toString() {
        return  nombre + provincia;
    }
    Ojo si queremos mostrar las provincias desde país,
    se produce error StackOverFlow ya que accedemos a toString,
    desde pais y provincia
    */
}
