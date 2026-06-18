import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TworzenieBazy {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:baza_laboratorium.db";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            String sqlKlienci = "CREATE TABLE IF NOT EXISTS Klienci (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "imie TEXT, " +
                    "nazwisko TEXT);";

            String sqlProdukty = "CREATE TABLE IF NOT EXISTS Produkty (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nazwa TEXT, " +
                    "cena REAL);";

            String sqlZamowienia = "CREATE TABLE IF NOT EXISTS Zamowienia (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "klient_id INTEGER, " +
                    "produkt_id INTEGER);";

            stmt.execute(sqlKlienci);
            stmt.execute(sqlProdukty);
            stmt.execute(sqlZamowienia);

            System.out.println("Sukces: Plik bazy powstał, a tabele zostały utworzone.");

        } catch (Exception e) {
            System.out.println("Wystąpił błąd podczas pracy z bazą: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
