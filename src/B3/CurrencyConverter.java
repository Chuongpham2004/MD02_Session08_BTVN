package B3;

import java.text.DecimalFormat;

public class CurrencyConverter {
    private static double exchangeRate;

    private CurrencyConverter() {
    }

    public static void setRate(double r) {
        if (r <= 0) {
            System.err.println("Loi: Ti gia phai lon hon 0");
            return;
        }
        exchangeRate = r;
    }

    public static double getRate() {
        return exchangeRate;
    }

    public static double toUSD(long vnd) {
        if (vnd < 0) {
            System.err.println("Loi: So tien VND khong duoc am!");
            return 0.0;
        }
        return vnd / exchangeRate;
    }

    public static String formatUSD(double usd) {
        DecimalFormat df = new DecimalFormat("#,###.00");
        return "$" + df.format(usd);
    }
}
