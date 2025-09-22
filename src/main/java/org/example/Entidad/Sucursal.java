package org.example.Entidad;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalTime;
@Builder
@Getter
public class Sucursal {
    private Long id;
    private String nombre;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private boolean esCasaMatriz;

    //Relaciona la sucursal con domicilio
    private Domicilio domicilio;
    //Esta relacion proboca la bidereccionalidad
    private Empresa empresa;
    //Relaciono cada empresa con la sucursal
    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
        if(empresa != null){
            empresa.getSucursal().add(this);
        }
    }
    @Override
    public String toString() {
        return "["+nombre+" Hora Apertura: "+horarioApertura+" Hora Cierre: "+horarioCierre+"Domicilio: "+domicilio+"]";
    }

}
