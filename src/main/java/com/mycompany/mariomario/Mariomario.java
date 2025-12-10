package com.mycompany.mariomario;

import java.util.Scanner;

public class Mariomario {
    
    Poblacion pob = new Poblacion();
    

    public static void main(String[] args) {
        //inicializar cosas
        TickControlador tickControl = TickControlador.getInstancia();
        Mapa mapa = Mapa.getInstancia();
        Poblacion pob = new Poblacion();
        Ventana ventana = Ventana.getInstancia();
        //leer mapa
        mapa.seleccionarMapa("world");
        mapa.cargarImagenes(1);
        mapa.calcularOrigen();
        mapa.mostrarMapa();
        System.out.println("");
        //mapa.mostrarMapaReal();
       int n;
        int c;
             
        //threads
        Thread t1 = new Thread(tickControl);
        Thread t2 = new Thread(ventana);
        
        //main//
        ////////////////////////////////////////////////////////////////////////////////////////////
        //////                                                                               ///////
        //////                                                                               ///////
        //////                                                                               ///////
        //////                                                                               ///////
        //////         mario mario                                                           ///////
        //////               luigi mario                                                     ///////
        //////                                                                               ///////
        //////                                                                               ///////
        //////     Se recomientda numero de iteraciones 1000 o mas                           ///////
        //////     Se recomiendadn mas de 100 marios                                         ///////
        //////                                                                               ///////
        ////////////////////////////////////////////////////////////////////////////////////////////
        
         //velocidad reproduccion
        Ventana.getInstancia().setMs(7);  //cambiar entre 1 a 10. o máss
        Calcular.getInstancia().setProbabilidadMutacion(80); //cambiar probabilidad mutacion
        Calcular.getInstancia().setLimiteGenes(60); //limite genes
        
        System.out.println("");
        
        
        do{
            Scanner sc = new Scanner(System.in);
            System.out.println("Ingrese cantidad de Marios:");
             c = sc.nextInt();
        }while( c<=0);
        TickControlador.getInstancia().setCantidadPiriguines(c);
        do{
            Scanner sc = new Scanner(System.in);
            System.out.println("Ingrese cantidad de Iteraciones:");
             n = sc.nextInt();
        }while( n<=0);
        TickControlador.getInstancia().setNumeroIteraciones(n);
        
         t1.start(); //calcula
         t2.start(); //muestra en pantalla 1 iteracion, mientras que t1 calcula

         
        
    }
}
