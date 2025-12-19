package ru.demo.socket.inc;

public class MainLauncher {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Программа инкремента чисел через сокеты ===");

       
        Thread serverThread = new Thread(() -> {
            try {
                ru.demo.socket.inc.Server.main(new String[]{});
            } catch (Exception e) {
                System.out.println("Ошибка сервера: " + e.getMessage());
            }
        });

        serverThread.start();


        System.out.println("Ждем запуска сервера...");
        Thread.sleep(2000);


        System.out.println("\n=== Запуск клиента ===");
        ru.demo.socket.inc.Client.main(new String[]{});


        serverThread.join(3000);

        System.out.println("\n=== Программа завершена ===");
    }
}