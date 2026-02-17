/*
 * Ambriz Cordero Diego Said
 * Medeles Bryan Jonathan
 * Rivera Andrade Jorge
 */
package teorico1;

/**
 *
 * @author jra
 */
public class TestFiguras {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int opcion = 0;
        Figura2D figura;
        do {
            menu();
            opcion = TextoANumeroUtils.obtenerEntero("Seleccione una opcion: ");
            
            switch(opcion) {
                case 1:
                    double radio = TextoANumeroUtils.obtenerDoble("Proporcione el radio: ");
                    figura = new Circulo(radio);
                    acciones(figura);
                    break;
                case 2: 
                    double base = TextoANumeroUtils.obtenerDoble("Proporcione la base: ");
                    double altura = TextoANumeroUtils.obtenerDoble("Proporcione la altura: ");
                    figura = new Rectangulo(base, altura);
                    acciones(figura);
                    break;
                case 3:
                    double baseT = TextoANumeroUtils.obtenerDoble("Proporcione la base: ");
                    double alturaT = TextoANumeroUtils.obtenerDoble("Proporcione la altura: ");
                    figura = new Triangulo(baseT, alturaT);
                    acciones(figura);
                    break;
                default:
                    System.out.println("Adios");
            }
            
        } while (opcion !=0);
    }
    
    private static void acciones(Figura2D f) {
        int opcion = 0;
        
        do {
            submenu();
            opcion = TextoANumeroUtils.obtenerEntero("Seleccione una opcion: ");
            switch(opcion) {
                case 1:
                    f.calculaPerimetro();
                    System.out.print("El perimetro es: ");
                    System.out.println(f.getPerimetro());
                    break;
                case 2:
                    f.calculaArea();
                    System.out.print("El area es: ");
                    System.out.println(f.getArea());
                    break;
                default:
                    return;
            }
        } while (opcion !=0);
    }
    
    private static void menu() {
        System.out.println("===============================");
        System.out.println("= 1.- Crear Circulo ");
        System.out.println("= 2.- Crear Rectangulo ");
        System.out.println("= 3.- Crear Triangulo ");
        System.out.println("= 0.- Crear Salir ");
        System.out.println("===============================");
    }
    
    private static void submenu() {
        System.out.println("===============================");
        System.out.println("= 1.- Calcular perimetro ");
        System.out.println("= 2.- Calcular Area ");
        System.out.println("= 0.- Salir");
        System.out.println("===============================");
    }
    
}
