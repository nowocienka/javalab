import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class WypelnianieBazy {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:baza_laboratorium.db";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            // Wstawianie 5 klientów
            String insertKlienci = "INSERT INTO Klienci (imie, nazwisko) VALUES " +
                    "('Jan', 'Kowalski'), " +
                    "('Anna', 'Nowak'), " +
                    "('Piotr', 'Wiśniewski'), " +
                    "('Katarzyna', 'Wójcik'), " +
                    "('Michał', 'Kamiński');";

            // Wstawianie 5 produktów
            String insertProdukty = "INSERT INTO Produkty (nazwa, cena) VALUES " +
                    "('Laptop', 4500.0), " +
                    "('Myszka', 150.0), " +
                    "('Klawiatura', 300.0), " +
                    "('Monitor', 1200.0), " +
                    "('Sluchawki', 400.0);";

            // Wstawianie 5 zamówień (łączymy klientów z produktami po ich ID)
            String insertZamowienia = "INSERT INTO Zamowienia (klient_id, produkt_id) VALUES " +
                    "(1, 1), " + // Jan kupuje Laptop
                    "(2, 3), " + // Anna kupuje Klawiaturę
                    "(3, 4), " + // Piotr kupuje Monitor
                    "(4, 2), " + // Katarzyna kupuje Myszkę
                    "(5, 5);";   // Michał kupuje Słuchawki

            // Wykonujemy zapytania modyfikujące bazę (executeUpdate)
            stmt.executeUpdate(insertKlienci);
            stmt.executeUpdate(insertProdukty);
            stmt.executeUpdate(insertZamowienia);

            System.out.println("Sukces: Baza została wypełniona 15 nowymi rekordami!");

        } catch (Exception e) {
            System.out.println("Wystąpił błąd podczas dodawania danych: " + e.getMessage());
            e.printStackTrace();
        }
    }
}