public class MultiThreadExample {
    public static void main(String[] args) {

        // Потік для цифри 1 (кожна 1 секунда)
        Thread thread1 = new Thread(() -> {
            try {
                while (true) {
                    Thread.sleep(1000);
                    System.out.println("1");
                }
            } catch (InterruptedException e) {
                System.err.println("Потік 1 перервано");
            }
        });

        // Потік для цифри 2 (кожні 2 секунди)
        Thread thread2 = new Thread(() -> {
            try {
                while (true) {
                    Thread.sleep(2000);
                    System.out.println("2");
                }
            } catch (InterruptedException e) {
                System.err.println("Потік 2 перервано");
            }
        });

        // Потік для цифри 3 (кожні 3 секунди)
        Thread thread3 = new Thread(() -> {
            try {
                while (true) {
                    Thread.sleep(3000);
                    System.out.println("3");
                }
            } catch (InterruptedException e) {
                System.err.println("Потік 3 перервано");
            }
        });

        // Запуск усіх потоків
        thread1.start();
        thread2.start();
        thread3.start();
    }
}