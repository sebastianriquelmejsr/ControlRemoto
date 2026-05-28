/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controlremoto;

import java.util.Scanner;

/**
 *
 * @author sebas
 */
public class ControlRemoto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Televisor tele = new Televisor(Televisor.Marca.TCL);
                

        boolean bandera = true;
        
        while (bandera) { 
            switch (tele.mostrarMenu()) {
                case 1:
                    tele.encender();
                    break;
                case 2:
                    tele.apagar();
                    break;
                case 3:
                    tele.subirVolumen();
                    break;
                case 4:
                    tele.bajarVolumen();
                    break;
                case 5:
                    if (tele.encendido){
                    System.out.println("Ingrese un canal: ");
                    Scanner input = new Scanner(System.in);
                    int canaln = input.nextInt();
                    tele.cambiarCanal(canaln);
                    break;}
                case 6:
                    tele.mostrarEstado();
                    break;
                case 7:
                    tele.mutear();
                    break;
                case 0:
                    bandera = false;
            }           
        }   
    }   
}
