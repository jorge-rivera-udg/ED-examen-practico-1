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
public class Circulo extends Figura2D {
    public Circulo(double radio) {
        super();
        this.base = radio;

    }
    
    @Override
    public void calculaArea(){
        area = Math.pow(Math.PI,2) * base;
    }
    
    @Override
    public void calculaPerimetro() {
        perimetro = Math.PI*base*2;
    }
}
