// Clase abstracta para cuerpos sólidos
abstract class Cuerpo implements Forma {
    protected String nombre;

    public Cuerpo(String nombre) {
        this.nombre = nombre;
    }

    public abstract double calcularVolumen();
}
