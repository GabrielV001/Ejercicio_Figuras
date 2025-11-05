class Esfera extends Cuerpo {
    private double radio;

    public Esfera(double radio) {
        super("Esfera");
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return 4 * Math.PI * Math.pow(radio, 2);
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    @Override
    public double calcularVolumen() {
        return (4.0/3.0) * Math.PI * Math.pow(radio, 3);
    }

    @Override
    public void imprimirInformacion() {
        System.out.println("Esfera - Radio: " + radio);
        System.out.println("Area superficial: " + calcularArea());
        System.out.println("Perimetro máximo: " + calcularPerimetro());
        System.out.println("Volumen: " + calcularVolumen());
    }
}
