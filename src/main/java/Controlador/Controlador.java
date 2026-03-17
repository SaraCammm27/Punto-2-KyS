/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Controlador;
import Modelo.Modelo;
import Vista.Vista;
import java.util.HashSet;
/**
 *
 * @author kevin
 */
public class Controlador {

    public static void main(String[] args) {
        
            Vista vista = new Vista();
    Modelo modelo = new Modelo();
    
    
    int d1 = vista.pedirDato("dia de la primera fecha");
    int m1 = vista.pedirDato("mes de la primera fecha");
    int a1 = vista.pedirDato("año de la primera fecha");
    
    int d2 = vista.pedirDato("dia de la segunda fecha");
    int m2 = vista.pedirDato("mes de la segunda fecha");
    int a2 = vista.pedirDato("año de la segunda fecha");
    
    modelo.setDia1(d1);
    modelo.setMes1(m1);
    modelo.setAño1 (a1);
    
    modelo.setDia2(d2);
    modelo.setMes2(m2);
    modelo.setAño2(a2);
    
    int diferencia =modelo.calcularDiferenciaDias();
    
    vista.mostrarResultado(diferencia);
        
        
        
        
        
    }
}
