// Clase abstracta para figuras planas
abstract class Figura implements Forma {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }
}
