package com.geomarvel.utils;

import com.geomarvel.ejb.UserService;

import javax.naming.InitialContext;
import javax.naming.NamingException;

public class EJBServiceLocator {
    private static final String JNDI_NAME = "java:global/ear-module-1.0-SNAPSHOT/ejb-module/UserServiceImpl!com.geomarvel.ejb.UserService";

    public static UserService getUserService() {
        try {
            InitialContext ctx = new InitialContext();
            return (UserService) ctx.lookup(JNDI_NAME);
        } catch (NamingException e) {
            throw new RuntimeException("Failed to lookup EJB", e);
        }
    }
}
