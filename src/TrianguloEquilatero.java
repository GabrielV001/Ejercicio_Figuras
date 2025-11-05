// Triángulo Equilatero
class TrianguloEquilatero extends Triangulo {
    public TrianguloEquilatero(double lado) {
        super(lado, lado, lado);
        this.nombre = "Triangulo Equilatero";
    }

    @Override
    public void imprimirInformacion() {
        System.out.println("Triangulo Equilatero - Lado: " + lado1);
        System.out.println("Perimetro: " + calcularPerimetro());
        System.out.println("Area: " + calcularArea());
    }
}
