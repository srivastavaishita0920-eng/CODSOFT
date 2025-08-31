import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class CurrencyConverter
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter base currency (e.g. USD, INR, EUR): ");
            String baseCurrency = sc.next().toUpperCase();

            System.out.print("Enter target currency (e.g. USD, INR, EUR): ");
            String targetCurrency = sc.next().toUpperCase();
            
            System.out.print("Enter amount to convert: ");
            double amount = sc.nextDouble();
            
            String apiUrl = "https://open.er-api.com/v6/latest/" + baseCurrency;

            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                response.append(line);
            }
            in.close();

            String json = response.toString();

            String searchKey = "\"" + targetCurrency + "\":";
            int index = json.indexOf(searchKey);

            if (index == -1) {
                System.out.println("Error: Could not find exchange rate for " + targetCurrency);
                return;
            }

            int start = index + searchKey.length();
            int end = json.indexOf(",", start);
            if (end == -1) end = json.indexOf("}", start);

            String rateStr = json.substring(start, end).trim();
            double rate = Double.parseDouble(rateStr);
            
            double convertedAmount = amount * rate;
            
            System.out.printf("%.2f %s = %.2f %s%n", amount, baseCurrency, convertedAmount, targetCurrency);

        } catch (Exception e) {
            System.out.println("Error fetching exchange rates: " + e.getMessage());
        }

        sc.close();
    }
}