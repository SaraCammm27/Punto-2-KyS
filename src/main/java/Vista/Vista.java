/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import java.util.Scanner;

/**
 *
 * @author kevin
 */
public class Vista {
    
        private Scanner scanner;

    public Vista() {
        scanner = new Scanner(System.in);
    }

    public int pedirDato(String mensaje) {
        System.out.println("Ingrese el " + mensaje + ": ");
        return scanner.nextInt();
    }

    public void mostrarResultado(int dias) {
        System.out.println("La diferencia es de "+ dias +" dias");
    
}

}