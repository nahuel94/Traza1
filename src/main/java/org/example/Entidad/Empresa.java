package org.example.Entidad;

import java.util.HashSet;
import java.util.Set;
import lombok.*;
@Builder
@Getter
@Setter
public class Empresa {
    private Long id;
    private String nombre;
    private String razonSocial;
    private Integer cuit;
    private String logo;
    //Relacion
    @Builder.Default
    private Set<Sucursal> sucursal = new HashSet<>();

    @Override
    public String toString() {
        return "["+"Nombre: "+nombre+" Razon Social: "+razonSocial+" Cuit: "+cuit+" Logo: "+logo+"]";
    }

}
