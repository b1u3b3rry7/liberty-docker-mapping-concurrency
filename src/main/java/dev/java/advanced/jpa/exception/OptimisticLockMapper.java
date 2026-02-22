package dev.java.advanced.jpa.exception;

import jakarta.persistence.OptimisticLockException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class OptimisticLockMapper implements ExceptionMapper<OptimisticLockException> {

    @Override
    public Response toResponse(OptimisticLockException e) {
        return Response.status(Response.Status.CONFLICT) // HTTP 409
            .entity("Konflikt: Die Daten wurden zwischenzeitlich von einem anderen Benutzer geändert. " +
                "Bitte laden Sie den Datensatz neu.")
            .build();
    }
}
