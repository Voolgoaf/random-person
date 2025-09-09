package com.example.demo;

import com.example.demo.Person;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Random;
import java.util.UUID;

@RestController
public class PersonController {

    private final List<String> names = List.of(
            "Алексей", "Мария", "Иван", "Екатерина", "Сергей", "Ольга", "Дмитрий", "Наталья"
    );

    private final Random random = new Random();

    @PostMapping("/random-person")
    public Person getRandomPerson() {
        UUID id = UUID.randomUUID();
        String name = names.get(random.nextInt(names.size()));
        int age = 18 + random.nextInt(60); // возраст от 18 до 77 лет
        return new Person(id, name, age);
    }
}
