package com.geomarvel.rest.resources;

import com.geomarvel.ejb.MarvelCharacterService;
import com.geomarvel.entities.MarvelCharacter;
import com.geomarvel.utils.JndiConstants;
import com.geomarvel.utils.ServiceLookup;

import javax.ws.rs.*;
import javax.ws.rs.core.*;
import java.io.IOException;
import java.security.Principal;
import java.util.logging.Logger;

@Path("/marvel")
public class MarvelCharacterResource {

    private static final Logger LOGGER = Logger.getLogger(MarvelCharacterResource.class.getName());

    public MarvelCharacterResource() {
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_XML)
    public MarvelCharacter findCharacterById(@Context SecurityContext sc, @PathParam("id") final int id) throws IOException {
        logUserRoles(sc);
        MarvelCharacterService characterService = lookupCharacterService();
        LOGGER.info("Finding character: " + id);
        MarvelCharacter character = characterService.getCharacter(id);
        if (character == null) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        return character;
    }

    private void logUserRoles(SecurityContext sc) {
        boolean isReader = sc.isUserInRole("reader");
        boolean isAdministrator = sc.isUserInRole("administrator");
        Principal p = sc.getUserPrincipal();
        LOGGER.info("Principal " + p.getName() + " belongs to reader, administrator roles: " + isReader + ", " + isAdministrator);
    }

    private MarvelCharacterService lookupCharacterService() {
        return ServiceLookup.lookupService(MarvelCharacterService.class, JndiConstants.MARVEL_CHARACTER_SERVICE);
    }
}
