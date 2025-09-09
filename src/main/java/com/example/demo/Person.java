package com.example.demo;

import java.util.UUID;

public class Person {
    private UUID id;
    private String name;
    private int age;

    public Person(UUID id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Геттеры (без сеттеров, чтобы вернуть только в ответе)

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
