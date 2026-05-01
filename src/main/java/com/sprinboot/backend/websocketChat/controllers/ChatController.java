package com.sprinboot.backend.websocketChat.controllers;

import com.sprinboot.backend.websocketChat.models.Message;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.util.Date;
import java.util.Random;

@Controller
public class ChatController {

    private String[] colors = {"red","blue","green","magenta","orange","purple","yellow"};
    @MessageMapping("/message")/* Si queremos enviar un mensaje lo enviamos a app/message*/
    @SendTo("/chat/message")/* Nos suscribimos a la ruta /chat/message y después Spring envía de vuelta a ésta ruta los mensajes que los usuario están enviando con el fin de recibirlos */
    public Message recieveMessage(Message message){
        message.setDate(new Date().getTime());/* Le agregamos al mensaje la fecha en milisegundos*/
        if(message.getType().equals("NEW_USER")){

            //Le asignamos un color al usuario
            message.setColor(this.colors[new Random().nextInt(colors.length)]);
            // le asignamos un texto de nuevo usuario en el mensaje
            message.setText("Nuevo usuario");
        }
        return message;/* Devolvemos el mensaje puede ser a los usuarios*/
    }


    @MessageMapping("/writing")/*Ruta para enviar la notificación que estamos escribiendo */
    @SendTo("/chat/writing") /*la ruta a la que nos tendremos que suscribir para ver cuando otro usuario esté escribiendo */
    public String isWriting(String username){
        return username.concat(" está escribiendo...");
    }
}
