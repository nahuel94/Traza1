package org.example.Entidad;
import lombok.*;
@Builder
public class Domicilio {
    private Long id;
    private String calle;
    private Integer numero;
    private Integer cp;

    //Relacion
    private Localidad localidad;

    @Override
    public String toString() {
        return "Domicilio["+
                "calle=" + calle +
                ", numero=" + numero +
                ", cp=" + cp +
                ", localidad=" + localidad +
                "]";
    }
}
