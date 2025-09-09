package com.example.todo_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "todo")
@Data
public class Todo {

    @Id @GeneratedValue
    private Long id;

    @Column(nullable = false)
    private String title;

    private boolean completed = false;
}
