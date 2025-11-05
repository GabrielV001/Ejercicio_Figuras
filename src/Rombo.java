class Rombo extends Figura {
    private double diagonalMayor;
    private double diagonalMenor;

    public Rombo(double diagonalMayor, double diagonalMenor) {
        super("Rombo");
        this.diagonalMayor = diagonalMayor;
        this.diagonalMenor = diagonalMenor;
    }

    @Override
    public double calcularArea() {
        return (diagonalMayor * diagonalMenor) / 2;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * Math.sqrt(Math.pow(diagonalMayor/2, 2) + Math.pow(diagonalMenor/2, 2));
    }

    @Override
    public void imprimirInformacion() {
        System.out.println("Rombo - Diagonal Mayor: " + diagonalMayor + ", Diagonal Menor: " + diagonalMenor);
        System.out.println("Perimetro: " + calcularPerimetro());
        System.out.println("Área: " + calcularArea());
    }
}
