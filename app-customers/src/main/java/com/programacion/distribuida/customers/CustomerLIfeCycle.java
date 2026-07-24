package com.programacion.distribuida.customers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class CustomerLIfeCycle {

    @Value("${spring.application.name}")
    private String appName;

    @Value("${server.port}")
    private String port;

    @EventListener(ApplicationReadyEvent.class)
    public void init() {
        // Consul ya registró el servicio automáticamente
        System.out.println("customers-lifecycle: init");
        System.out.println("customers-lifecycle: success Customers Service registered in Consul en el puerto: " + port);
    }

    @EventListener(ContextClosedEvent.class)
    public void destroy() {
        // Consul se encarga de hacer el deregister automáticamente
        System.out.println("customers-lifecycle: destroy");
        System.out.println("Customers service deregistering from Consul...");
    }
}
