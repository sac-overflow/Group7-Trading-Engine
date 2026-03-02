package com.trading.group3demo.pricing;

/**
 * Black-Scholes option pricing. No external libs.
 * Edge cases: T<=0 or sigma<=0 => intrinsic value.
 * Validates inputs (rejects NaN/Infinite).
 */
public final class BlackScholesEngine {

    private BlackScholesEngine() {}

    public static double callPrice(double S, double K, double r, double sigma, double T) {
        if (!valid(S, K, r, sigma, T) || T <= 0 || sigma <= 0) return Math.max(0, S - K);
        double d1 = (Math.log(S / K) + (r + 0.5 * sigma * sigma) * T) / (sigma * Math.sqrt(T));
        double d2 = d1 - sigma * Math.sqrt(T);
        return S * normalCDF(d1) - K * Math.exp(-r * T) * normalCDF(d2);
    }

    public static double putPrice(double S, double K, double r, double sigma, double T) {
        if (!valid(S, K, r, sigma, T) || T <= 0 || sigma <= 0) return Math.max(0, K - S);
        double d1 = (Math.log(S / K) + (r + 0.5 * sigma * sigma) * T) / (sigma * Math.sqrt(T));
        double d2 = d1 - sigma * Math.sqrt(T);
        return K * Math.exp(-r * T) * normalCDF(-d2) - S * normalCDF(-d1);
    }

    public static double normalCDF(double x) {
        if (Double.isNaN(x) || Double.isInfinite(x)) return 0.5;
        return 0.5 * (1 + erf(x / Math.sqrt(2)));
    }

    private static boolean valid(double S, double K, double r, double sigma, double T) {
        return !(Double.isNaN(S) || Double.isNaN(K) || Double.isNaN(r) || Double.isNaN(sigma) || Double.isNaN(T)
                || Double.isInfinite(S) || Double.isInfinite(K) || S <= 0 || K <= 0);
    }

    private static double erf(double x) {
        if (x < 0) return -erf(-x);
        double[] a = {0.254829592, -0.284496736, 1.421413741, -1.453152027, 1.061405429};
        double p = 0.3275911;
        double t = 1.0 / (1.0 + p * x);
        return 1.0 - ((((a[4] * t + a[3]) * t + a[2]) * t + a[1]) * t + a[0]) * t * Math.exp(-x * x);
    }
}
