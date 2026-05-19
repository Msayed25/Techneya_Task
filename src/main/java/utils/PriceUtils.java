package utils;

public class PriceUtils {

    public static double extractPriceValue(String priceText) {
        String digitsOnly = priceText.replaceAll("[^0-9]", "");

        return Double.parseDouble(digitsOnly) / 100;
    }
}