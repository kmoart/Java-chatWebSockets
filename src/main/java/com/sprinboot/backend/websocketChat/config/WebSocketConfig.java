package com.sprinboot.backend.websocketChat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker /* Estamos habilitando la configuracion y el servidor websocket para enviar y recibir mensajes*/
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        /* Ruta para conectarnos a nuestro servidor, desde Angular o desde el cliente */
        registry.addEndpoint("/chat-websocket")
                .setAllowedOrigins("http://localhost:4200") /*Permitir el puerto de Angular*/
                .withSockJS(); /*Agregamos el cliente websocket por el lado de Angular para que trabaje con el protocolo STOMP*/
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
            /*Ruta para cuando un cliente en el chat o usuario se suscribe a un chat y estará escuchando, para que el servidor luego envíe los mensajes a quien esté suscrito*/
            registry.enableSimpleBroker("/chat/");
            registry.setApplicationDestinationPrefixes("/app");/* Ruta que envía el usuario un mensaje al chat por el controlador del backend para guardarlo a una bd y luego notificarlo a todos los usuarios*/
    }
}
