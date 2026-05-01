package com.sprinboot.backend.websocketChat.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name ="message")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Message {

    @Id
    private Integer id;

    private String text;

    private Long date;

    private String username;

    private String type;

    private String color;
}
