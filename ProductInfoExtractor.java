
package sct.sd.task4;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ProductInfoExtractor {

    public static void main(String[] args) {

        String api = "https://dummyjson.com/products?limit=10";

        try {
            URL url = new URL(api);
            BufferedReader br = new BufferedReader(
                new InputStreamReader(url.openStream())
            );

            StringBuilder data = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                data.append(line);
            }

            br.close();

            Pattern pattern = Pattern.compile(
                "\"title\":\"(.*?)\".*?\"price\":([0-9.]+).*?\"rating\":([0-9.]+)"
            );

            Matcher matcher = pattern.matcher(data.toString());

            FileWriter writer = new FileWriter("products.csv");

            writer.write("Product Name,Price,Rating\n");

            while (matcher.find()) {

                String name = matcher.group(1);
                String price = matcher.group(2);
                String rating = matcher.group(3);

                writer.write("\"" + name + "\"," + price + "," + rating + "\n");

                System.out.println("Product: " + name);
                System.out.println("Price: " + price);
                System.out.println("Rating: " + rating);
                System.out.println();
            }

            writer.close();

            System.out.println("Product details saved to products.csv");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
