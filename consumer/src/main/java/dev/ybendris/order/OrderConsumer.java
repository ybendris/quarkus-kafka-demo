package dev.ybendris.order;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class OrderConsumer {

    @Incoming("orders-in")
    public void consume(Order order) {

        System.out.println("📩 Received order: " + order);

        // ici tu peux ajouter :
        // - logique métier
        // - sauvegarde DB
        // - appels API
    }
}
