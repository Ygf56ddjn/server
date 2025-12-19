package ru.demo.socket.inc;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(8080);
        System.out.println("Сервер запущен на порту 8080, ждет клиента...");

        try (Socket clientSocket = serverSocket.accept();
             InputStream inputStream = clientSocket.getInputStream();
             OutputStream outputStream = clientSocket.getOutputStream()) {

            System.out.println("Новое соединение: " + clientSocket.getInetAddress().toString());
            int request;
            while ((request = inputStream.read()) != -1) {
                System.out.println("Получено от клиента: " + request);
                int response = request + 1;
                outputStream.write(response);
                System.out.println("Отправлено клиенту: " + response);
                outputStream.flush();

                if (response >= 10) {
                    System.out.println("Достигнут предел (10), завершаем...");
                    break;
                }
            }
            System.out.println("Клиент отключился");
        } finally {
            serverSocket.close();
            System.out.println("Сервер остановлен");
        }
    }
}