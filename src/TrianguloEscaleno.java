// Triángulo Escaleno
class TrianguloEscaleno extends Triangulo {
    public TrianguloEscaleno(double l1, double l2, double l3) {
        super(l1, l2, l3);
        this.nombre = "Triangulo Escaleno";
    }

    @Override
    public void imprimirInformacion() {
        System.out.println("Triangulo Escaleno - Lados: " + lado1 + ", " + lado2 + ", " + lado3);
        System.out.println("Perimetro: " + calcularPerimetro());
        System.out.println("Area: " + calcularArea());
    }
}
