/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author kevin
 */
public class Modelo {
    
    private int dia1;
    private int mes1;
    private int año1;
    
    private int dia2;
    private int mes2;
    private int año2;
    
    public Modelo(){}

    public int getDia1() {
        return dia1;
    }

    public void setDia1(int dia1) {
        this.dia1 = dia1;
    }

    public int getMes1() {
        return mes1;
    }

    public void setMes1(int mes1) {
        this.mes1 = mes1;
    }

    public int getAño1() {
        return año1;
    }

    public void setAño1(int año1) {
        this.año1 = año1;
    }

    public int getDia2() {
        return dia2;
    }

    public void setDia2(int dia2) {
        this.dia2 = dia2;
    }

    public int getMes2() {
        return mes2;
    }

    public void setMes2(int mes2) {
        this.mes2 = mes2;
    }

    public int getAño2() {
        return año2;
    }

    public void setAño2(int año2) {
        this.año2 = año2;
    }
    
    public int calcularDiferenciaDias (){
        int totalDias1 = (año1*360) + (mes1*30)+dia1;
        int totalDias2 = (año2*360) + (mes2*30)+dia2;
       return Math.abs(totalDias1-totalDias2);}
    
    
}
