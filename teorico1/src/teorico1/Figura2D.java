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
public class Figura2D {
    protected double base;
    protected double altura;
    protected double perimetro;
    protected double area;
    
    public void calculaArea(){
        area = base*altura;
    }
    
    public void calculaPerimetro() {
        perimetro = (base*2) + (altura*2);
    }

    public double getBase() {
        return base;
    }

    public void setBase(float base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public double getPerimetro() { return perimetro; }

    public double getArea() { return area; }
    
    
}
