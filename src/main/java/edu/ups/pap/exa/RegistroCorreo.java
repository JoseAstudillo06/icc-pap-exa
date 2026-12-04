package edu.ups.pap.exa;

public final class RegistroCorreo implements Registro {
    private final Registro siguiente;

    public RegistroCorreo(Registro siguiente) {
        this.siguiente = siguiente;
    }

    /**
     * (non-Javadoc)
     * Validar que la solicitud y el correo de esta no sean nulos
     * Validar que cumpla con la expresion regular
     * Validar que se registre siguiente.registrar(solicitud)
     * 
     * @see edu.ups.pap.exa.Registro#registrar(edu.ups.pap.exa.Solicitud)
     */
    
    @Override
    public boolean registrar(Solicitud solicitud) {
        if(solicitud.correo() != null && solicitud.codigo() != null){
            //validar con la expresion regular
            //SI: Correo valido : entregar una misma solicitud al registro recibido
            String expresionRegular = "(^[a-zA-Z\\d+.-_][.-_]*?$)(UPS|EDU|EC|EST|UPS|EDU|EC)^\t";
            //^[a-zA-Z]
        }       
        return false;
    }
}
