
package rootfinding;

public class Main {
    public static void main(String[] args) {

        double tol = 1e-6;

        var f = (java.util.function.Function<Double, Double>) x -> x*x*x - 2*x - 5;
        var df = (java.util.function.Function<Double, Double>) x -> 3*x*x - 2;

        System.out.println("Bisection: " +
                Methods.bisection(f, 2, 3, tol));

        System.out.println("Newton: " +
                Methods.newton(f, df, 3, tol));

        System.out.println("Secant: " +
                Methods.secant(f, 2, 3, tol));

        System.out.println("False Position: " +
                Methods.falsePosition(f, 2, 3, tol));

        double rootMuller = Muller.solve(x -> x*x*x - 2*x - 5, 2, 2.5, 3, tol);
        System.out.println("Muller: " + rootMuller);
    }
}
