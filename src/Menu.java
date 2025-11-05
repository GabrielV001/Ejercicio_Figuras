import java.util.Scanner;
import java.util.List;

class Menu {
    private Coleccion coleccion;
    private Scanner scanner;

    public Menu() {
        coleccion = new Coleccion();
        scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1. Agregar figura");
        System.out.println("2. Agregar cuerpo");
        System.out.println("3. Listar figuras");
        System.out.println("4. Listar cuerpos");
        System.out.println("5. Calcular area total");
        System.out.println("6. Calcular perimetro total");
        System.out.println("7. Calcular volumen total");
        System.out.println("8. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    public void ejecutar() {
        int opcion = 0;
        do {
            mostrarMenu();
            try {
                opcion = scanner.nextInt();
                procesarOpcion(opcion);
            } catch (Exception e) {
                System.out.println("Error: Ingrese un número valido");
                scanner.nextLine();
            }
        } while(opcion != 8);
        scanner.close();
    }

    public void procesarOpcion(int opcion) {
        switch(opcion) {
            case 1:
                agregarFigura();
                break;
            case 2:
                agregarCuerpo();
                break;
            case 3:
                listarFiguras();
                break;
            case 4:
                listarCuerpos();
                break;
            case 5:
                System.out.println("Area total: " + coleccion.calcularAreaTotal());
                break;
            case 6:
                System.out.println("Perimetro total: " + coleccion.calcularPerimetroTotal());
                break;
            case 7:
                System.out.println("Volumen total: " + coleccion.calcularVolumenTotal());
                break;
            case 8:
                System.out.println("Saliendo del programa...");
                break;
            default:
                System.out.println("Opcion no valida");
        }
    }

    private void agregarFigura() {
        System.out.println("\nSeleccione el tipo de figura:");
        System.out.println("1. Circulo");
        System.out.println("2. Rectangulo");
        System.out.println("3. Cuadrado");
        System.out.println("4. Triangulo");
        System.out.println("5. Rombo");
        System.out.print("Seleccione una opcion: ");

        try {
            int opcion = scanner.nextInt();
            switch(opcion) {
                case 1:
                    System.out.print("Ingrese el radio: ");
                    double radio = scanner.nextDouble();
                    coleccion.agregarFigura(new Circulo(radio));
                    System.out.println("Circulo agregado con exito");
                    break;
                case 2:
                    System.out.print("Ingrese la base: ");
                    double base = scanner.nextDouble();
                    System.out.print("Ingrese la altura: ");
                    double altura = scanner.nextDouble();
                    coleccion.agregarFigura(new Rectangulo(base, altura));
                    System.out.println("Rectangulo agregado con exito");
                    break;
                case 3:
                    System.out.print("Ingrese el lado: ");
                    double lado = scanner.nextDouble();
                    coleccion.agregarFigura(new Cuadrado(lado));
                    System.out.println("Cuadrado agregado con exito");
                    break;
                case 4:
                    System.out.println("Ingrese los tres lados del triangulo:");
                    System.out.print("Lado 1: ");
                    double l1 = scanner.nextDouble();
                    System.out.print("Lado 2: ");
                    double l2 = scanner.nextDouble();
                    System.out.print("Lado 3: ");
                    double l3 = scanner.nextDouble();
                    coleccion.agregarFigura(Triangulo.crearTriangulo(l1, l2, l3));
                    System.out.println("Triangulo agregado con exito");
                    break;
                case 5:
                    System.out.print("Ingrese la diagonal mayor: ");
                    double diagMayor = scanner.nextDouble();
                    System.out.print("Ingrese la diagonal menor: ");
                    double diagMenor = scanner.nextDouble();
                    coleccion.agregarFigura(new Rombo(diagMayor, diagMenor));
                    System.out.println("Rombo agregado con exito");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        } catch (Exception e) {
            System.out.println("Error: Ingrese un valor valido");
            scanner.nextLine();
        }
    }

    private void agregarCuerpo() {
        System.out.println("\nSeleccione el tipo de cuerpo:");
        System.out.println("1. Cubo");
        System.out.println("2. Cilindro");
        System.out.println("3. Tetraedro");
        System.out.println("4. Esfera");
        System.out.print("Seleccione una opcion: ");

        try {
            int opcion = scanner.nextInt();
            switch(opcion) {
                case 1:
                    System.out.print("Ingrese el lado del cubo: ");
                    double lado = scanner.nextDouble();
                    coleccion.agregarCuerpo(new Cubo(lado));
                    System.out.println("Cubo agregado con exito");
                    break;
                case 2:
                    System.out.print("Ingrese el radio de la base: ");
                    double radio = scanner.nextDouble();
                    System.out.print("Ingrese la altura: ");
                    double altura = scanner.nextDouble();
                    coleccion.agregarCuerpo(new Cilindro(radio, altura));
                    System.out.println("Cilindro agregado con exito");
                    break;
                case 3:
                    System.out.print("Ingrese la arista del tetraedro: ");
                    double arista = scanner.nextDouble();
                    coleccion.agregarCuerpo(new Tetraedro(arista));
                    System.out.println("Tetraedro agregado con exito");
                    break;
                case 4:
                    System.out.print("Ingrese el radio de la esfera: ");
                    double radioEsfera = scanner.nextDouble();
                    coleccion.agregarCuerpo(new Esfera(radioEsfera));
                    System.out.println("Esfera agregada con exito");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        } catch (Exception e) {
            System.out.println("Error: Ingrese un valor valido");
            scanner.nextLine();
        }
    }
    private void listarFiguras() {
        System.out.println("\n=== FIGURAS EN LA COLECCION ===");
        List<Figura> figuras = coleccion.getFiguras();
        if (figuras.isEmpty()) {
            System.out.println("No hay figuras en la coleccion");
        } else {
            for (Figura figura : figuras) {
                figura.imprimirInformacion();
                System.out.println("------------------------");
            }
        }
    }

    private void listarCuerpos() {
        System.out.println("\n=== CUERPOS EN LA COLECCION ===");
        List<Cuerpo> cuerpos = coleccion.getCuerpos();
        if (cuerpos.isEmpty()) {
            System.out.println("No hay cuerpos en la coleccion");
        } else {
            for (Cuerpo cuerpo : cuerpos) {
                cuerpo.imprimirInformacion();
                System.out.println("------------------------");
            }
        }
    }
}