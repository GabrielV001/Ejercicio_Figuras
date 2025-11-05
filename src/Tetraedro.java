class Tetraedro extends Cuerpo {
    private double arista;

    public Tetraedro(double arista) {
        super("Tetraedro");
        this.arista = arista;
    }

    @Override
    public double calcularArea() {
        return Math.sqrt(3) * Math.pow(arista, 2);
    }

    @Override
    public double calcularPerimetro() {
        return 6 * arista;
    }

    @Override
    public double calcularVolumen() {
        return Math.pow(arista, 3) / (6 * Math.sqrt(2));
    }

    @Override
    public void imprimirInformacion() {
        System.out.println("Tetraedro - Arista: " + arista);
        System.out.println("Area superficial: " + calcularArea());
        System.out.println("Perimetro total: " + calcularPerimetro());
        System.out.println("Volumen: " + calcularVolumen());
    }
}