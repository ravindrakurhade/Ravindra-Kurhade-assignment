import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONObject;

public class BitcoinRate {


    static String[] ones = {
        "", "One", "Two", "Three", "Four", "Five",
        "Six", "Seven", "Eight", "Nine", "Ten",
        "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen",
        "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    };

    static String[] tens = {
        "", "", "Twenty", "Thirty", "Forty", "Fifty",
        "Sixty", "Seventy", "Eighty", "Ninety"
    };

   
    static String belowThousand(int n) {
        if (n == 0) {
            return "";
        } else if (n < 20) {
            return ones[n] + " ";
        } else if (n < 100) {
            return tens[n / 10] + " " + ones[n % 10] + " ";
        } else {
            return ones[n / 100] + " Hundred " + belowThousand(n % 100);
        }
    }

    
    static String numberToWords(long n) {
        if (n == 0) return "Zero";

        String result = "";

        
        if (n / 10000000 > 0) {
            result += belowThousand((int)(n / 10000000)) + "Crore ";
            n %= 10000000;
        }

      
        if (n / 100000 > 0) {
            result += belowThousand((int)(n / 100000)) + "Lakh ";
            n %= 100000;
        }

        if (n / 1000 > 0) {
            result += belowThousand((int)(n / 1000)) + "Thousand ";
            n %= 1000;
        }

      
        if (n > 0) {
            result += "and " + belowThousand((int) n);
        }

        return result.trim();
    }

   
    public static void main(String[] args) throws Exception {

        // 1. API URL
        String url = "https://api.coingecko.com/api/v3/simple/price?ids=bitcoin&vs_currencies=usd,inr,eur";

        // 2. Create HTTP Client
        HttpClient client = HttpClient.newHttpClient();

        // 3. Build Request
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        // 4. Send Request & Get Response
        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        String jsonResponse = response.body();
        System.out.println("Raw JSON Response:");
        System.out.println(jsonResponse);
        System.out.println();

        // 6. Parse JSON
        JSONObject root    = new JSONObject(jsonResponse);
        JSONObject bitcoin = root.getJSONObject("bitcoin");

       
        long   inrRate = bitcoin.getLong("inr");
        long   usdRate = bitcoin.getLong("usd");
        long   eurRate = bitcoin.getLong("eur");

       
        System.out.println("==============================");
        System.out.println("     BITCOIN LIVE RATES       ");
        System.out.println("==============================");
        System.out.println("USD : $ " + usdRate);
        System.out.println("EUR : EUR " + eurRate);
        System.out.println("INR : INR " + inrRate);
        System.out.println("==============================");

       
        System.out.println("\nBitcoin Rate in Words:");
        System.out.println("INR " + numberToWords(inrRate));
        System.out.println("==============================");
    }
}