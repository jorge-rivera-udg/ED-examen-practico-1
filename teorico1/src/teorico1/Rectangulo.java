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
public class Rectangulo extends Figura2D {

    public Rectangulo(double base, double altura) {
        super();
        this.base = base;
        this.altura = altura;
    }

    @Override
    public void calculaArea() {
        area = (base*altura);
    }
    
    @Override
    public void calculaPerimetro(){
        perimetro = (base*2)+(altura*2);
    }

}
