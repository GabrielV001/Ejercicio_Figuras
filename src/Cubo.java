// Implementación de una clase de cuerpo: Cubo
class Cubo extends Cuerpo {
    private Cuadrado cara;

    public Cubo(double lado) {
        super("Cubo");
        this.cara = new Cuadrado(lado);
    }

    @Override
    public double calcularArea() {
        return 6 * cara.calcularArea();
    }

    @Override
    public double calcularPerimetro() {
        return 12 * cara.base;
    }

    @Override
    public double calcularVolumen() {
        return Math.pow(cara.base, 3);
    }

    @Override
    public void imprimirInformacion() {
        System.out.println("Cubo - Lado: " + cara.base);
        System.out.println("Area superficial: " + calcularArea());
        System.out.println("Perimetro total: " + calcularPerimetro());
        System.out.println("Volumen: " + calcularVolumen());
    }
}
