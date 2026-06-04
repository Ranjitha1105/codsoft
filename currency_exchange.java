import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONObject;

public class CurrencyConverter {

    // Replace with your API key
    private static final String API_KEY = "YOUR_API_KEY";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Base Currency (e.g., USD, INR): ");
        String baseCurrency = sc.next().toUpperCase();

        System.out.print("Enter Target Currency (e.g., EUR, INR): ");
        String targetCurrency = sc.next().toUpperCase();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        try {
            String apiUrl =
                "https://v6.exchangerate-api.com/v6/"
                + API_KEY + "/latest/" + baseCurrency;

            URL url = new URL(apiUrl);
            HttpURLConnection conn =
                (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            BufferedReader br =
                new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                response.append(line);
            }

            br.close();

            JSONObject json = new JSONObject(response.toString());

            JSONObject rates =
                json.getJSONObject("conversion_rates");

            double exchangeRate =
                rates.getDouble(targetCurrency);

            double convertedAmount =
                amount * exchangeRate;

            System.out.println("\n----- Conversion Result -----");
            System.out.println("Base Currency   : " + baseCurrency);
            System.out.println("Target Currency : " + targetCurrency);
            System.out.println("Amount          : " + amount);
            System.out.println("Exchange Rate   : " + exchangeRate);
            System.out.println("Converted Amount: "
                    + convertedAmount + " "
                    + targetCurrency);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}