package edu.ups.pap.exa;

import java.util.List;

public final class ServicioRegistro implements Registro {
    private Registro registro;
    private List<OyenteRegistro> oyentes;
    
    public ServicioRegistro(Registro registroAsignado) {
        this.registro = registroAsignado;
    }
    //administra destinatarios
    public void suscribir(OyenteRegistro oyente) {
        oyentes.add(oyente);
    }
    //administra destinatarios : los DESUSCRIBE
    public void desuscribir(OyenteRegistro oyente) {
        oyentes.remove(oyente);
    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        this.registro.registrar(solicitud);
        for(OyenteRegistro oyente : oyentes){
            //if(registro.)
        }
        return false;
    }
}
