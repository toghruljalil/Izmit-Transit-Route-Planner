import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONArray;
import org.json.JSONObject;

public class LocationFinder {

    public static double[] getCoordinates(String address) {
        try {
            String urlString = "https://nominatim.openstreetmap.org/search?format=json&q=" +
                    address.replace(" ", "+");
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("User-Agent", "Mozilla/5.0");
            conn.connect();

            int responseCode = conn.getResponseCode();
            if (responseCode != 200) {
                System.out.println("HTTP Hatası: " + responseCode);
                return null;
            } else {
                Scanner scanner = new Scanner(url.openStream());
                StringBuilder inline = new StringBuilder();
                while (scanner.hasNext()) {
                    inline.append(scanner.nextLine());
                }
                scanner.close();

                JSONArray jsonArray = new JSONArray(inline.toString());
                if (jsonArray.isEmpty()) {
                    System.out.println("Adres bulunamadı!");
                    return null;
                } else {
                    JSONObject location = jsonArray.getJSONObject(0);
                    double latitude = location.getDouble("lat");
                    double longitude = location.getDouble("lon");

                    return new double[]{latitude, longitude};
                }
            }
        } catch (IOException e) {
            System.out.println("Hata: " + e.getMessage());
            return null;
        }
    }
}
