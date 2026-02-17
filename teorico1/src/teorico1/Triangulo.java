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
public class Triangulo extends Figura2D {

    public Triangulo(double base, double altura) {
        super();
        this.base = base;
        this.altura = altura;
    }

    @Override
    public void calculaArea() {
        area = (base*altura)/2;
    }
    
    @Override
    public void calculaPerimetro() {
        perimetro = calculaDiagonal() + base + altura;
    }
    
    private double calculaDiagonal() {
        return Math.sqrt(Math.pow(base, 2)+Math.pow(altura, 2));
    }
}
