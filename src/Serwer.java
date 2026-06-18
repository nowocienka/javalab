import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Serwer {
    public static void main(String[] args) {
        int port = 8080; // Port komunikacyjny
        String urlBazy = "jdbc:sqlite:baza_laboratorium.db";

        System.out.println("Uruchamianie serwera...");

        // Otwieramy gniazdo serwera na porcie 8080
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serwer nasłuchuje na porcie: " + port);
            System.out.println("Czekam na podłączenie klienta...");

            // Metoda accept() blokuje program i czeka, aż ktoś się podłączy
            try (Socket clientSocket = serverSocket.accept();
                 PrintWriter wyjscie = new PrintWriter(clientSocket.getOutputStream(), true);
                 BufferedReader wejscie = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                 Connection conn = DriverManager.getConnection(urlBazy);
                 Statement stmt = conn.createStatement()) {

                System.out.println("Klient podłączony pomyślnie!");

                // Odczytujemy to, co przysłał klient
                String komendaOdKlienta = wejscie.readLine();
                System.out.println("Otrzymano zapytanie: " + komendaOdKlienta);

                if ("POBIERZ_DANE".equals(komendaOdKlienta)) {
                    // Pobieramy dane łącząc tabelę Zamowienia, Klienci i Produkty
                    String sql = "SELECT Klienci.imie, Klienci.nazwisko, Produkty.nazwa AS produkt " +
                            "FROM Zamowienia " +
                            "JOIN Klienci ON Zamowienia.klient_id = Klienci.id " +
                            "JOIN Produkty ON Zamowienia.produkt_id = Produkty.id;";

                    ResultSet rs = stmt.executeQuery(sql);

                    // Budujemy odpowiedź z pobranych wierszy
                    StringBuilder odpowiedz = new StringBuilder();
                    while (rs.next()) {
                        String imie = rs.getString("imie");
                        String nazwisko = rs.getString("nazwisko");
                        String produkt = rs.getString("produkt");

                        odpowiedz.append(imie).append(" ").append(nazwisko).append(" kupił: ").append(produkt).append(" || ");
                    }

                    // Wysyłamy zbudowanego stringa z powrotem do klienta
                    wyjscie.println(odpowiedz.toString());
                    System.out.println("Dane z bazy zostały wysłane do klienta.");
                } else {
                    wyjscie.println("Błąd: Nierozpoznana komenda.");
                }

            }
        } catch (Exception e) {
            System.out.println("Błąd serwera: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
