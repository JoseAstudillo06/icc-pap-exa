package edu.ups.pap.exa;

import java.util.Set;

public final class ConfiguracionRegistro {

    private static ConfiguracionRegistro configuracionRegistro;

    private ConfiguracionRegistro() {
        configuracionRegistro = new ConfiguracionRegistro();
    }

    public static ConfiguracionRegistro obtenerInstancia() {
        return configuracionRegistro;
    }

    public Set<String> dominiosPermitidos() {
        //se devuelve el conjunto de Strings con minuscula
        return Set.of("ups.edu.ec".toLowerCase(), "est.ups.edu.ec".toLowerCase());
    }
}
