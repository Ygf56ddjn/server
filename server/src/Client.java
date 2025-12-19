package ru.demo.socket.inc;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 8080);
             InputStream inputStream = socket.getInputStream();
             OutputStream outputStream = socket.getOutputStream()) {

            System.out.println("Подключение к серверу установлено");


            int number = 1;
            System.out.println("Отправлено серверу: " + number);
            outputStream.write(number);
            outputStream.flush();

            while (true) {

                int response = inputStream.read();
                if (response == -1) {
                    System.out.println("Сервер отключился");
                    break;
                }

                System.out.println("Получено от сервера: " + response);


                if (response >= 10) {
                    System.out.println("Достигнут предел (10), завершаем...");
                    break;
                }

                number = response + 1;
                System.out.println("Отправлено серверу: " + number);
                outputStream.write(number);
                outputStream.flush();
            }

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}