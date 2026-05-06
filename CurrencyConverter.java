
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class CurrencyConverter {

    
    public static double getExchangeRate(String baseCurrency, String targetCurrency) {

        try {

            String apiURL = "https://api.exchangerate-api.com/v4/latest/" + baseCurrency;

            URL url = new URL(apiURL);

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

           
            String jsonData = response.toString();

           
            String searchKey = "\"" + targetCurrency + "\":";

            int start = jsonData.indexOf(searchKey);

            if (start == -1) {
                return -1;
            }

            start += searchKey.length();

            int end = jsonData.indexOf(",", start);

            if (end == -1) {
                end = jsonData.indexOf("}", start);
            }

            String rate = jsonData.substring(start, end);

            return Double.parseDouble(rate);

        } catch (Exception e) {

            System.out.println("Error fetching exchange rate.");
            return -1;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CURRENCY CONVERTER =====");

        
        System.out.print("Enter Base Currency (e.g., USD): ");
        String baseCurrency = sc.next().toUpperCase();

        System.out.print("Enter Target Currency (e.g., INR): ");
        String targetCurrency = sc.next().toUpperCase();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

       
        double exchangeRate = getExchangeRate(baseCurrency, targetCurrency);

        if (exchangeRate == -1) {

            System.out.println("Currency conversion failed.");

        } else {

            
            double convertedAmount = amount * exchangeRate;

            
            System.out.println("\n===== CONVERSION RESULT =====");
            System.out.println(amount + " " + baseCurrency +
                    " = " + convertedAmount + " " + targetCurrency);
        }

        sc.close();
    }
}