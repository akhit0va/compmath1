
package rootfinding;

import java.util.function.Function;

public class Methods {

    public static double bisection(Function<Double, Double> f, double a, double b, double tol) {
        double fa = f.apply(a), fb = f.apply(b);
        if (fa * fb > 0) throw new IllegalArgumentException("No sign change");

        double c = a;
        while ((b - a) / 2 > tol) {
            c = (a + b) / 2;
            double fc = f.apply(c);
            if (Math.abs(fc) < tol) return c;
            if (fa * fc < 0) {
                b = c;
                fb = fc;
            } else {
                a = c;
                fa = fc;
            }
        }
        return c;
    }

    public static double fixedPoint(Function<Double, Double> g, double x0, double tol) {
        double x = x0;
        while (true) {
            double xNew = g.apply(x);
            if (Math.abs(xNew - x) < tol) return xNew;
            x = xNew;
        }
    }

    public static double newton(Function<Double, Double> f, Function<Double, Double> df,
                                double x0, double tol) {
        double x = x0;
        while (true) {
            double xNew = x - f.apply(x) / df.apply(x);
            if (Math.abs(xNew - x) < tol) return xNew;
            x = xNew;
        }
    }

    public static double secant(Function<Double, Double> f, double x0, double x1, double tol) {
        while (true) {
            double x2 = x1 - f.apply(x1) * (x1 - x0) / (f.apply(x1) - f.apply(x0));
            if (Math.abs(x2 - x1) < tol) return x2;
            x0 = x1;
            x1 = x2;
        }
    }

    public static double falsePosition(Function<Double, Double> f, double a, double b, double tol) {
        double fa = f.apply(a), fb = f.apply(b);
        if (fa * fb > 0) throw new IllegalArgumentException("No sign change");

        double c = a;
        while (true) {
            c = (a * fb - b * fa) / (fb - fa);
            double fc = f.apply(c);
            if (Math.abs(fc) < tol) return c;
            if (fa * fc < 0) {
                b = c;
                fb = fc;
            } else {
                a = c;
                fa = fc;
            }
        }
    }
}
