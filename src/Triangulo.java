// Implementación de Triángulo
abstract class Triangulo extends Figura {
    protected double lado1, lado2, lado3;

    public Triangulo(double l1, double l2, double l3) {
        super("Triangulo");
        this.lado1 = l1;
        this.lado2 = l2;
        this.lado3 = l3;
    }

    @Override
    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }

    @Override
    public double calcularArea() {
        // Fórmula de Herón
        double s = calcularPerimetro() / 2;
        return Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));
    }

    public static Triangulo crearTriangulo(double l1, double l2, double l3) {
        if (l1 == l2 && l2 == l3) {
            return new TrianguloEquilatero(l1);
        } else if (l1 == l2 || l2 == l3 || l1 == l3) {
            return new TrianguloIsosceles(l1, l2, l3);
        } else {
            return new TrianguloEscaleno(l1, l2, l3);
        }
    }
}
