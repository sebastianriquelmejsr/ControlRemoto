/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlremoto;

import java.util.Scanner;

/**
 *
 * @author sebas
 */
public class Televisor {
    public enum Marca{
        SAMSUNG, LG, SONY, TCL, NOBLEX, XIAOMI;
        }
        int canal;
        int volumen;
        boolean encendido;
        boolean mute;
        Marca marca;

    public Televisor() {
        this.canal = 1;
        this.volumen = 10;
        this.encendido = false;
        this.mute = false;
        this.marca = null;
    }
    public Televisor(Marca marca) {
        this();
        this.marca = marca;
    }
    public Televisor(boolean encendido, Marca marca) {
        this();
        this.encendido = encendido;
        this.marca = marca;
    }

    public void encender() {
        this.encendido = true;
        System.out.println("La tv esta encendida");
    }
    public void apagar(){
        this.encendido = false;
        System.out.println("La tv esta apagada");
    }
    public void mutear() {
        mute = !mute;
        if (mute && encendido){
            System.out.println("La tv esta en Mute");
        } else if (mute == false && encendido)
            System.out.println("Mute desactivado");
    }
    public void subirVolumen(){
        if (mute != true && encendido){
            if (this.volumen < 100){
                this.volumen ++;
                    System.out.println("Se subio el volumen");
        } else
            System.out.println("Volumen maximo");
        }
    }
    public void bajarVolumen(){
        if (mute != true && encendido){
            if (this.volumen > 0){
                this.volumen --;
                System.out.println("Se bajo el volumen");
        } else 
                System.out.println("Volumen minimo");   
        }
    }

    public void cambiarCanal(int nuevoCanal){
        if (encendido){
            if (canal < 0 || canal > 100){
                this.canal = nuevoCanal;
                System.out.println("Se cambio al canal " + this.canal);
            } else 
                System.out.println("Canal inexistente");
        }
    }
    public void mostrarEstado(){
        if (encendido){
            StringBuilder sb = new StringBuilder();

            sb.append("Canal: ");
            sb.append(canal);

            sb.append(" | Volumen: ");
            sb.append(volumen);

            sb.append(" | Encendido: ");
            sb.append(encendido);
            
            sb.append(" | marca: ");
            sb.append(marca);
            
            sb.append(" | mute: ");
            sb.append(mute);
            
            System.out.println(sb.toString());
        } else 
            System.out.println("La tv esta apagada");
    }
    
    
    public int mostrarMenu(){
    System.out.println("Menu\n" +
"1 - Encender TV\n" +
"2 - Apagar TV\n" +
"3 - Subir volumen\n" +
"4 - Bajar volumen\n" +
"5 - Cambiar canal\n" +
"6 - Mostrar estado\n" +
"7 - Mute\n" +            
"0 - Salir ");
        System.out.print("Ingrese una opcion: ");
        Scanner input = new Scanner(System.in);
        int opcion = input.nextInt();
        if (opcion < 0 || opcion > 7 ){
            System.out.println("Opcion no valida");
        }
        return opcion;
    }
}
