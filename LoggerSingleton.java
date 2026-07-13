public class LoggerSingleton {
    // 1. Membuat instance statis tunggal (Eager Initialization)
    private static final LoggerSingleton instance = new LoggerSingleton();

    // 2. Private constructor agar tidak bisa di-instansiasi dengan kata kunci 'new' dari luar
    private LoggerSingleton() {}

    // 3. Metode publik untuk mendapatkan satu-satunya instance
    public static LoggerSingleton getInstance() {
        return instance;
    }

    // Metode untuk mencatat log aktivitas
    public void catat(String event) {
        System.out.println("LOG SERVER: [" + event + "]");
    }
}