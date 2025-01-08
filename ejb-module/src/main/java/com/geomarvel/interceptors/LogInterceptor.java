package com.geomarvel.interceptors;

import javax.annotation.Resource;
import javax.interceptor.AroundInvoke;
import javax.interceptor.InvocationContext;
import javax.jms.ConnectionFactory;
import javax.jms.JMSContext;
import javax.jms.Queue;

public class LogInterceptor {

    @Resource(lookup = "java:/JmsXA")
    private ConnectionFactory connectionFactory;

    @Resource(lookup = "java:/jms/queue/LogQueue")
    private Queue logQueue;

    @AroundInvoke
    public Object log(InvocationContext ctx) throws Exception {
        try (JMSContext jmsContext = connectionFactory.createContext()) {
            String logMessage = "Entering method: " + ctx.getMethod().getName();
            jmsContext.createProducer().send(logQueue, logMessage);
            System.out.println(logMessage);
            Object result = ctx.proceed();
            logMessage = "Exiting method: " + ctx.getMethod().getName();
            jmsContext.createProducer().send(logQueue, logMessage);
            System.out.println(logMessage);
            return result;
        }
    }
}
