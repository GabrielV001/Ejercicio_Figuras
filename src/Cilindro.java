class Cilindro extends Cuerpo {
    private Circulo base;
    private double altura;

    public Cilindro(double radio, double altura) {
        super("Cilindro");
        this.base = new Circulo(radio);
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return 2 * base.calcularArea() + base.calcularPerimetro() * altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * base.calcularPerimetro() + 4 * altura;
    }

    @Override
    public double calcularVolumen() {
        return base.calcularArea() * altura;
    }

    @Override
    public void imprimirInformacion() {
        System.out.println("Cilindro - Radio: " + base.getRadio() + ", Altura: " + altura);
        System.out.println("Area superficial: " + calcularArea());
        System.out.println("Perimetro total: " + calcularPerimetro());
        System.out.println("Volumen: " + calcularVolumen());
    }
}

