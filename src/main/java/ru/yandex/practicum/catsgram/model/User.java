package ru.yandex.practicum.catsgram.model;

import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.web.bind.annotation.RestController;

@Data
@EqualsAndHashCode(of = "email")
public class User {
    Long id; // уникальный идентификатор пользователя
    String username; // имя пользователя
    String email; // электронная почта пользователя
    String password; // пароль пользователя
    Instant registrationDate; // дата и время регистрации
}
