package ru.yandex.practicum.catsgram.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ImageData { // дополнительный класс для скачивания изображений
    private final byte[] data; //  массив байтов
    private final String name; // название изображения
}