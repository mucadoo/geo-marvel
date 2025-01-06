package com.geomarvel.rest.resources;

import com.geomarvel.ejb.PositionService;
import com.geomarvel.entities.Position;
import com.geomarvel.utils.JndiConstants;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.ws.rs.*;
import javax.ws.rs.core.*;
import java.io.IOException;
import java.security.Principal;
import java.util.logging.Level;
import java.util.logging.Logger;

@Path("/position")
public class PositionResource {

    private static final Logger LOGGER = Logger.getLogger(PositionResource.class.getName());

    public PositionResource() {
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_XML)
    public Position findPositionByUserId(@Context SecurityContext sc, @PathParam("id") final int id) throws IOException {
        logUserRoles(sc);
        PositionService positionService = lookupPositionService();
        LOGGER.info("Finding positions for user: " + id);
        Position position = positionService.findByUserId(id).get(0);
        if (position == null) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        return position;
    }

    private void logUserRoles(SecurityContext sc) {
        boolean isReader = sc.isUserInRole("reader");
        boolean isAdministrator = sc.isUserInRole("administrator");
        Principal p = sc.getUserPrincipal();
        LOGGER.info("Principal " + p.getName() + " belongs to reader, administrator roles: " + isReader + ", " + isAdministrator);
    }

    private PositionService lookupPositionService() {
        try {
            InitialContext ctx = new InitialContext();
            return (PositionService) ctx.lookup(JndiConstants.POSITION_SERVICE);
        } catch (NamingException ex) {
            LOGGER.log(Level.SEVERE, null, ex);
            throw new WebApplicationException(Response.Status.INTERNAL_SERVER_ERROR);
        }
    }
}
