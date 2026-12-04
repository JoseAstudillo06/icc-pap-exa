package edu.ups.pap.exa;

public final class RegistroBase implements Registro {
    
    public RegistroBase(){

    }
    @Override
    public boolean registrar(Solicitud solicitud) {
        if((solicitud != null && solicitud.codigo() != null) 
            && (!(solicitud.codigo().isEmpty()) && !(solicitud.codigo().isBlank()))){
            return true;
        }
        return false;
    }
}
