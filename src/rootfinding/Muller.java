
package rootfinding;

public class Muller {

    public static double solve(Function f, double x0, double x1, double x2, double tol) {
        while (true) {
            double y0 = f.f(x0), y1 = f.f(x1), y2 = f.f(x2);

            double h1 = x1 - x0, h2 = x2 - x1;
            double d1 = (y1 - y0) / h1;
            double d2 = (y2 - y1) / h2;

            double a = (d2 - d1) / (h1 + h2);
            double b = a * h2 + d2;
            double c = y2;

            double disc = Math.sqrt(b * b - 4 * a * c);
            double denom = Math.abs(b + disc) > Math.abs(b - disc) ? b + disc : b - disc;
            double dx = -2 * c / denom;

            double x3 = x2 + dx;
            if (Math.abs(dx) < tol) return x3;

            x0 = x1;
            x1 = x2;
            x2 = x3;
        }
    }

    public interface Function {
        double f(double x);
    }
}
