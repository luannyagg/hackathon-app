//package org.caixa.service;
//
//import com.azure.messaging.eventhubs.EventHubClientBuilder;
//import com.azure.messaging.eventhubs.EventHubProducerClient;
//import com.azure.messaging.eventhubs.EventData;
//import jakarta.enterprise.context.ApplicationScoped;
//
//import java.util.Collections;
//
//@ApplicationScoped
//public class EventHubPublisher {
//
//    private final EventHubProducerClient producer;
//
//    public EventHubPublisher() {
//        String connectionString = "Endpoint=sb://eventhack.servicebus.windows.net/;SharedAccessKeyName=hack;SharedAccessKey=HeHeVaVayVkntO2FnjQcs2llh/4MUDo4y+AEhKp8z+g=;EntityPath=simulacoes";
//        producer = new EventHubClientBuilder()
//                .connectionString(connectionString)
//                .buildProducerClient();
//    }
//
//    public void publish(String message) {
//        EventData event = new EventData(message);
//        producer.send(Collections.singleton(event));
//    }
//
//    public void close() {
//        producer.close();
//    }
//}
