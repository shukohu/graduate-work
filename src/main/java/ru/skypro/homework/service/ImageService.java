package ru.skypro.homework.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * Сервис для работы с изображениями
 * Обеспечивает загрузку, хранение и получение изображений
 *
 * @author SkyPro Team
 * @version 1.0
 */



public interface ImageService {
    /**
     * Сохранение изображения
     *
     * @param file файл изображения
     * @return имя сохраненного файла
     * @throws IOException если произошла ошибка при сохранении
     */


    String saveImage(MultipartFile file) throws IOException;

    /**
     * Получение изображения по имени файла
     *
     * @param filename имя файла изображения
     * @return byte array с данными изображения
     * @throws IOException если файл не найден или произошла ошибка чтения
     */


    byte[] getImage(String fileName) throws IOException;

    /**
     * Удаление изображения
     *
     * @param filename имя файла изображения
     * @return true если удаление прошло успешно
     */


    void deleteImage(String fileName) throws IOException;


    /**
     * Обновление изображения
     *
     * @param oldFilename старое имя файла
     * @param newFile новый файл изображения
     * @return новое имя файла
     * @throws IOException если произошла ошибка при обновлении
     */


}
