package ru.yandex.practicum.catsgram.model;

import java.time.Instant;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(of = "id")
public class Post {
    Long id; // уникальный идентификатор сообщения
    long authorId; // пользователь, который создал сообщение
    String description; // текстовое описание сообщения
    Instant postDate; // дата и время создания сообщения
}
