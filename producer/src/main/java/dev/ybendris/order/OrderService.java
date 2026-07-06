package dev.ybendris.order;

import io.smallrye.reactive.messaging.MutinyEmitter;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.jboss.logging.Logger;

@ApplicationScoped
public class OrderService {

    @Inject
    @Channel("orders-out")
    MutinyEmitter<Order> emitter;

    private static final Logger LOG = Logger.getLogger(OrderService.class);

    public void process(OrderRequest order) {
        LOG.infof("Sending order to Kafka: %s", order);
        emitter.sendAndAwait(order.toOrder());
        LOG.infof("Order sent to Kafka: %s", order);
    }
}
