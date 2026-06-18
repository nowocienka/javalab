import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Klient {
    public static void main(String[] args) {
        String adresIP = "127.0.0.1"; // Localhost - nasz własny komputer
        int port = 8080;

        System.out.println("Próba połączenia z serwerem...");

        // Łączymy się z serwerem
        try (Socket socket = new Socket(adresIP, port);
             PrintWriter wyjscie = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader wejscie = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Połączono z serwerem!");

            // 1. Wysyłamy żądanie do serwera
            String komenda = "POBIERZ_DANE";
            System.out.println("Wysyłam komendę: " + komenda);
            wyjscie.println(komenda);

            // 2. Czekamy na odpowiedź i ją drukujemy
            String odpowiedzOdSerwera = wejscie.readLine();
            System.out.println("\n--- DANE OTRZYMANE Z SERWERA ---");

            // Dzielimy odpowiedź, żeby ładnie wyświetlić ją w nowych linijkach
            String[] rekordy = odpowiedzOdSerwera.split(" \\|\\| ");
            for (String rekord : rekordy) {
                System.out.println(rekord);
            }
            System.out.println("--------------------------------");

        } catch (Exception e) {
            System.out.println("Błąd klienta: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
