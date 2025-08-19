// src/main/java/foro/hub/ForoHub/infra/exceptions/DuplicadoException.java
package foro.hub.ForoHub.infra.exceptions;

public class DuplicadoException extends RuntimeException {
    public DuplicadoException(String mensaje) {
        super(mensaje);
    }
}