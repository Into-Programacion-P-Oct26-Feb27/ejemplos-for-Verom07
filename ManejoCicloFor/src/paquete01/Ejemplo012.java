/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;

/**
 *
 * @author reroes
 */
public class Ejemplo012 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String informe = "Ciclo con incremente de contador de 5 en 5";
        int suma1 = 0 ;  
        int suma2 = 0;
        
      
        for (int i = 0; i < 10; i += 5) {
            informe = String.format("%s%d\n",informe, i);
            suma1 = suma1 + i;
            
        }
        informe = String.format("%sLa suma es:%d\n",informe, suma1);
        informe = String.format("%sCiclo con incremente de contador de 3 en 3", informe);            
        
        for (int i = 0; i < 10; i += 3) {
            informe = String.format("%s%d\n",informe, i);
            suma2 = suma2 + i;
            
        }
        informe = String.format("%sLa suma es:%d\n",informe, suma2);
        System.out.printf("%s",informe);
        
    }
    
}
