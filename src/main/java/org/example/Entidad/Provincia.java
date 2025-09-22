package org.example.Entidad;

import lombok.Builder;
import lombok.Getter;

import java.util.HashSet;
import java.util.Set;
@Builder
@Getter
public class Provincia {
    private Long id;
    private String nombre;
    //Relacion
    private Pais pais;
    @Builder.Default //evita error NullPointerException ya que lombok no inicia por default new HashSet<>();
    private Set<Localidad> localidades = new HashSet<>();

    //Metodo que enlaza la provincia al país
    public void setPais(Pais pais) {
        this.pais = pais;
        if (pais != null) {
            pais.getProvincia().add(this);
        }
    }
    @Override
    public String toString() {
    return "["+nombre+" País: "+pais+"]";
}
}

