package com.geomarvel.interceptors;

import javax.annotation.Resource;
import javax.interceptor.AroundInvoke;
import javax.interceptor.InvocationContext;
import javax.jms.*;

public class LogInterceptor {

    @Resource(mappedName = "java:/ConnectionFactory")
    private ConnectionFactory connectionFactory;

    @Resource(mappedName = "java:/jms/queue/eventQueue")
    private Destination destination;

    @AroundInvoke
    public Object log(InvocationContext context) throws Exception {
        try (Connection conn = connectionFactory.createConnection(System.getProperty("username", "jmsUser"), System.getProperty("password", "jmsUser123!"));
             Session session = conn.createSession(false, Session.AUTO_ACKNOWLEDGE);
             MessageProducer producer = session.createProducer(destination)) {

            conn.start();
            TextMessage message = session.createTextMessage(context.getMethod().getName());
            producer.send(message);

            System.out.println("---" + context.getMethod());

            return context.proceed();
        }
    }
}
