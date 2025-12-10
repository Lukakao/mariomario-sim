package com.mycompany.mariomario;

import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Lukas
 */
public class TickControlador implements Runnable{
    private static TickControlador instancia;
    int tickActual=0;
    int tickLimite = 1000;
    int cantidadIteraciones = 500;
    int iteracion;
    private boolean puedeIterar = false;
    private int cantidadPiriguines = 100;
    
    private ArrayList<ArrayList<Vec>> ultimaIteracion = new ArrayList<ArrayList<Vec>>();
   // private ArrayList<Individuo> finalistas = null;
    
    
    private TickControlador(){

    }
    public static TickControlador getInstancia(){
        if(instancia == null){
            instancia = new TickControlador();
            
        }return instancia;
    }
    
    public void avanzarTick(Poblacion pob){
        ArrayList<Individuo> participantes = pob.getIndividuos();
        for (int i = 0; i < participantes.size(); i++) {
            try{    
            participantes.get(i).ejecutarAccion();
            }catch(Exception e){}
        }
        
    }
   
    
    public ArrayList<Vec> guardarTick(Poblacion pob){
        //guardar // copiar poblacion con copias de los individuos
        
        ArrayList<Vec > posiciones = new ArrayList<Vec>();
        ArrayList<Individuo> participantes= pob.getIndividuos();
        for (int i = 0; i < participantes.size(); i++) { //por cada individuo en poblacion 
                 posiciones.add(participantes.get(i).getPos());// guardar su posicion en este tick 
        }
        return posiciones;
    }
    
    
    public ArrayList<ArrayList<Vec>> getUltimaIteracion(){
        
        return ultimaIteracion;
    }
    
    public boolean puedeIterar(){
        return puedeIterar;
    }
    public int getTickActual(){
        return tickActual;
    }
    public String textPorcentaje(){
        return "Completado " +  (Math.round( ((double)iteracion/(double)cantidadIteraciones)*100)) +"%     Iteraciones: "+iteracion+"/"+cantidadIteraciones+" completadas";
    }
    
        
public void setNumeroIteraciones(int i){
    this.cantidadIteraciones = i;
}

 public void setCantidadPiriguines(int cantidadPiriguines) {
        this.cantidadPiriguines = cantidadPiriguines;
    }
  
    
    
public void run(){
iteracion =0;
        
//ArrayList<ArrayList<Vec>> iteracionActual = new ArrayList<ArrayList<Vec>>();
Poblacion pobActual = new Poblacion() ;          

/*
pobActual.agregarInd("sergio");
         pobActual.agregarInd("piriguin");
         pobActual.agregarInd("carlo");
         pobActual.agregarInd("gordon");
         pobActual.agregarInd("fabrisio");
         */
         
         for (int i = 0; i < cantidadPiriguines; i++) {
            pobActual.agregarInd();
        }
         System.out.println("tamaño poblacion : "+ pobActual.getIndividuos().size());
        
         
         for (int i = 0; i < pobActual.getIndividuos().size(); i++) {
            pobActual.getIndividuos().get(i).setPos(Mapa.getInstancia().origen()) ;
        }



 int tickOriginal = tickLimite;
 
while( iteracion < cantidadIteraciones) { ///iteraciones

boolean terminado = false;
        terminado=false;   
ArrayList<ArrayList<Vec>> iteracionActual = new ArrayList<ArrayList<Vec>>();
            
            while(tickActual<tickLimite){ // o todos finalizaron
                iteracionActual.add(guardarTick(pobActual));
                avanzarTick(pobActual);
                tickActual++; 
                if(!terminado){
                    if(Calcular.getFinalistas().size()==pobActual.getSize()){
                            terminado = true;
                            tickLimite=tickActual +15;
                            Calcular.terminoIteracion();
                        }
                
                    
                }  
                
            }
 tickLimite = tickOriginal;           
 tickActual = 0;   
ultimaIteracion = iteracionActual;
Ventana.getInstancia().guardarUltimaIteracion(iteracionActual);  
puedeIterar = true; 

   
        //System.out.println("se genero iteracion");
        
        
        
        
        pobActual = Calcular.prepararSiguienteIteracion(pobActual);
        
        //System.out.println("Poblacion : "+ pobActual.getSize());
        try {
        Thread.sleep(1);
        }catch (InterruptedException ex) {}

        
iteracion++;
}
        
        
        
}
    
    
   
}
