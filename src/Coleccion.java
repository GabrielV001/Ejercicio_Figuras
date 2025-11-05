import java.util.ArrayList;
import java.util.List;

// Clase principal de coleccion
class Coleccion {
    private List<Figura> figuras;
    private List<Cuerpo> cuerpos;

    public Coleccion() {
        figuras = new ArrayList<>();
        cuerpos = new ArrayList<>();
    }

    public void agregarFigura(Figura figura) {
        figuras.add(figura);
    }

    public void agregarCuerpo(Cuerpo cuerpo) {
        cuerpos.add(cuerpo);
    }

    public double calcularAreaTotal() {
        double areaTotal = 0;
        for(Figura f : figuras) {
            areaTotal += f.calcularArea();
        }
        for(Cuerpo c : cuerpos) {
            areaTotal += c.calcularArea();
        }
        return areaTotal;
    }

    public List<Figura> getFiguras() {
        return figuras;
    }

    public List<Cuerpo> getCuerpos() {
        return cuerpos;
    }

    public double calcularPerimetroTotal() {
        double perimetroTotal = 0;
        for(Figura f : figuras) {
            perimetroTotal += f.calcularPerimetro();
        }
        for(Cuerpo c : cuerpos) {
            perimetroTotal += c.calcularPerimetro();
        }
        return perimetroTotal;
    }

    public double calcularVolumenTotal() {
        double volumenTotal = 0;
        for(Cuerpo c : cuerpos) {
            volumenTotal += c.calcularVolumen();
        }
        return volumenTotal;
    }
}