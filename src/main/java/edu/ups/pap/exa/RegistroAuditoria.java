package edu.ups.pap.exa;

import java.util.ArrayList;
import java.util.List;

public final class RegistroAuditoria implements Registro {
    private final Registro siguiente;
    private final List<Intento> intentos = new ArrayList<>();

    public RegistroAuditoria(Registro siguiente) {
        this.siguiente = siguiente;
    }
    
    public Registro getSiguiente() {
        return siguiente;
    }

    public List<Intento> getIntentos() {
        return intentos;
    }
    
    @Override
    public boolean registrar(Solicitud solicitud) {
       this.siguiente.registrar(solicitud); //this.siguiente es el registro recibido
            if(solicitud == null){
                for(Intento intento : intentos){
                    String codigoIntento = intento.codigo();
                    codigoIntento = null;
                }
            }
        return registrar(solicitud);
    }
    public List<Intento> historial() {
        return intentos;
    }



}
        
    



