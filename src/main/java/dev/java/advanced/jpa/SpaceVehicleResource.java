package dev.java.advanced.jpa;

import dev.java.advanced.jpa.dto.FreighterDTO;
import dev.java.advanced.jpa.dto.StarFighterDTO;
import dev.java.advanced.jpa.service.SpaceVehicleService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.OptimisticLockException;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponseSchema;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@ApplicationScoped
@Path("vehicle")
@Tag(name = "Space Vehicle Management", description = "Operations related to Space Vehicles")
public class SpaceVehicleResource {

    private @Inject SpaceVehicleService spaceVehicleService;

    @POST
    @Path("starfighter")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @APIResponseSchema(
        value = StarFighterDTO.class,
        responseDescription = "Starfighter saved",
        responseCode = "200"
    )
    @Operation(
        summary = "Persist starfighter",
        description = "Saves starfighter data in the db"
    )
    public Response saveStarFighter(
        @Parameter(
            description = "Starfighter data",
            required = true,
            schema = @Schema(type = SchemaType.OBJECT))
        @Valid StarFighterDTO starFighterDTO
    ) {
        try {
            return Response.ok(spaceVehicleService.saveStarFighter(starFighterDTO)).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.ok(Response.Status.INTERNAL_SERVER_ERROR).build();
        }
    }


    @POST
    @Path("freighter")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @APIResponseSchema(
        value = FreighterDTO.class,
        responseDescription = "Freighter saved",
        responseCode = "200"
    )
    @Operation(
        summary = "Persist freighter",
        description = "Saves freighter data in the db"
    )
    public Response saveFreighter(
        @Parameter(
            description = "Freighter data",
            required = true,
            schema = @Schema(type = SchemaType.OBJECT))
        @Valid FreighterDTO freighterDTO
    ) {
        try {
            return Response.ok(spaceVehicleService.saveFreighter(freighterDTO)).build();
        } catch (Exception e) {
            e.printStackTrace();
            return Response.ok(Response.Status.INTERNAL_SERVER_ERROR).build();
        }
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @APIResponseSchema(
        value = FreighterDTO.class,
        responseDescription = "Freighter saved",
        responseCode = "200"
    )
    @Operation(
        summary = "Test Optlock",
        description = "Method with 10 second delay to test optlock"
    )
    public Response update(
        @Parameter(
            description = "vehicle id",
            required = true,
            schema = @Schema(type = SchemaType.INTEGER))
        @QueryParam("id") Long id,
        @Parameter(
            description = "new vehicle name",
            required = true,
            schema = @Schema(type = SchemaType.STRING))
        @QueryParam("name") String name
    ) {
        try {
            spaceVehicleService.updateVehicle(id, name);
            return Response.ok().build();
        } catch (OptimisticLockException e) {
            e.printStackTrace();
            return Response.status(Response.Status.CONFLICT).build();
        }
    }

    @POST
    @Path("opttest")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @APIResponseSchema(
        value = FreighterDTO.class,
        responseDescription = "Freighter saved",
        responseCode = "200"
    )
    @Operation(
        summary = "Test Optlock",
        description = "Method with 10 second delay to test optlock"
    )
    public Response optTest(
        @Parameter(
            description = "vehicle id",
            required = true,
            schema = @Schema(type = SchemaType.INTEGER))
        @QueryParam("id") Long id,
        @Parameter(
            description = "new vehicle name",
            required = true,
            schema = @Schema(type = SchemaType.STRING))
        @QueryParam("name") String name
    ) {
        try {
            spaceVehicleService.optlockTest(id, name);
            return Response.ok().build();
        } catch (OptimisticLockException e) {
            e.printStackTrace();
            return Response.status(Response.Status.CONFLICT).build();
        }
    }

}
