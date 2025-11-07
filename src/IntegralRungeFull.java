import java.util.function.DoubleUnaryOperator;

public class IntegralRungeFull {

    // Funkcija f(x) = ln(x) / (e^x * sin(x))
    static double f(double x) {
        return Math.log(x) / (Math.exp(x) * Math.sin(x));
    }

    // Trapecijos metodas
    static double trap(double a, double b, int N, DoubleUnaryOperator f) {
        double h = (b - a) / N;
        double sum = 0.5 * (f.applyAsDouble(a) + f.applyAsDouble(b));
        for (int i = 1; i < N; i++) {
            double x = a + i * h;
            sum += f.applyAsDouble(x);
        }
        return h * sum;
    }

    // Simpsono metodas (N turi būti lyginis)
    static double simpson(double a, double b, int N, DoubleUnaryOperator f) {
        if (N % 2 != 0)
            throw new IllegalArgumentException("Simpson's rule requires even N.");
        double h = (b - a) / N;
        double sum = f.applyAsDouble(a) + f.applyAsDouble(b);
        for (int i = 1; i < N; i++) {
            double x = a + i * h;
            sum += (i % 2 == 0 ? 2 : 4) * f.applyAsDouble(x);
        }
        return h * sum / 3.0;
    }

    // Runge paklaida: ε₂N ≈ |I₂N − I_N| / (2^p − 1)
    static double runge(double IN, double I2N, int p) {
        return Math.abs(I2N - IN) / (Math.pow(2, p) - 1);
    }

    public static void main(String[] args) {
        double a = 0.5;
        double b = 1.0;

        int N1 = 8;
        int N2 = 16;

        // Skaičiuojame integralus
        double T8  = trap(a, b, N1, IntegralRungeFull::f);
        double T16 = trap(a, b, N2, IntegralRungeFull::f);
        double S8  = simpson(a, b, N1, IntegralRungeFull::f);
        double S16 = simpson(a, b, N2, IntegralRungeFull::f);

        // Runge paklaidos
        double epsTrap = runge(T8, T16, 2);
        double epsSimp = runge(S8, S16, 4);

        // Išvedimas
        System.out.println("Funkcija: f(x) = ln(x) / (e^x * sin(x))");
        System.out.println("Intervalas: [0.5 ; 1]");
        System.out.println("-------------------------------------------");
        System.out.printf("Trapecijų metodas:%n");
        System.out.printf("  I_8  = %.10f%n", T8);
        System.out.printf("  I_16 = %.10f%n", T16);
        System.out.printf("  Runge paklaida (p=2): ε ≈ %.10e%n", epsTrap);
        System.out.println();

        System.out.printf("Simpsono metodas:%n");
        System.out.printf("  I_8  = %.10f%n", S8);
        System.out.printf("  I_16 = %.10f%n", S16);
        System.out.printf("  Runge paklaida (p=4): ε ≈ %.10e%n", epsSimp);
        System.out.println("-------------------------------------------");

        System.out.printf("Apytikslis galutinis integralas: I ≈ %.6f%n", S16);
    }
}
