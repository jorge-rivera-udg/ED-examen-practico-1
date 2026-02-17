/*
 * Ambriz Cordero Diego Said
 * Medeles Bryan Jonathan
 * Rivera Andrade Jorge
 */
package teorico1;

import java.util.Scanner;
/**
 *
 * @author jra
 */
public class TextoANumeroUtils {
    private static Scanner sc = new Scanner(System.in);
    
    public static int obtenerEntero(String text) {
        System.out.println(text);
        try{
            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException nfe) {
            return 0;
        }
    }
    
    public static float obtenerFlotante(String text) {
        System.out.println(text);
        try {
            return Float.parseFloat(sc.nextLine());
        } catch (NumberFormatException nfe){
            return 0;
        }
    }
    
    public static double obtenerDoble(String text) {
        System.out.println(text);
        try {
            return Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException nfe){
            return 0;
        }
    }

}
