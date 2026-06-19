package az.paymentservice.config;

import az.paymentservice.config.properties.RabbitMQProperties;
import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public Queue orderEventsQueue(RabbitMQProperties rabbitMQProperties) {
        return QueueBuilder.durable(rabbitMQProperties.getQueues().getOrderEvents()).build();
    }

    @Bean
    public TopicExchange paymentExchange(RabbitMQProperties rabbitMQProperties) {
        return new TopicExchange(rabbitMQProperties.getExchange());
    }


    @Bean
    public Binding orderCreatedBinding(RabbitMQProperties rabbitMQProperties) {
        return BindingBuilder
                .bind(orderEventsQueue(rabbitMQProperties))
                .to(paymentExchange(rabbitMQProperties))
                .with(rabbitMQProperties.getRoutingKeys().getOrderCreated());
    }

    @Bean
    public Binding orderDeliveredBinding(RabbitMQProperties rabbitMQProperties) {
        return BindingBuilder
                .bind(orderEventsQueue(rabbitMQProperties))
                .to(paymentExchange(rabbitMQProperties))
                .with(rabbitMQProperties.getRoutingKeys().getOrderDelivered());
    }

    @Bean
    public Binding orderCancelledBinding(RabbitMQProperties rabbitMQProperties) {
        return BindingBuilder
                .bind(orderEventsQueue(rabbitMQProperties))
                .to(paymentExchange(rabbitMQProperties))
                .with(rabbitMQProperties.getRoutingKeys().getOrderCancelled());
    }
}
