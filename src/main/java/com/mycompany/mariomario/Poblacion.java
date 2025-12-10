package com.mycompany.mariomario;

import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author Lukas
 */
public class Poblacion {
    private Poblacion instancia;
    public ArrayList<Individuo> individuos = new ArrayList<Individuo>();;
    
    public Poblacion(){
    }
    

    
    
    public int getSize(){
        return individuos.size();
    }
    
    public ArrayList<Individuo> getIndividuos(){
        return individuos;
    }
    
    public void agregarInd(){  //random
        Random rand = new Random();
        String genes = ""; 
        for (int i = 0; i < 50; i++) {//10 es default
            switch(rand.nextInt(4)){
                case 0: genes+= 'D'; break;
                case 1: genes+= 'I'; break;
                case 2: genes+= 'S'; break;
                case 3: genes+= 'J'; break;
            } 
        }
        individuos.add(new Individuo("mario-#"+individuos.size(),genes));
    }
    
    public void agregarInd(String nombre){  //random
        Random rand = new Random();
        String genes = ""; 
        for (int i = 0; i < 50; i++) {//10 es default
            switch(rand.nextInt(4)){
                case 0: genes+= 'D'; break;
                case 1: genes+= 'I'; break;
                case 2: genes+= 'S'; break;
                case 3: genes+= 'J'; break;
            } 
        }
        individuos.add(new Individuo(nombre,genes));
    }
    
    
    public void agregarInd(String nombre, String g){
        individuos.add(new Individuo(nombre, g));
    }
    
    
    
    public void agregarInd(Individuo ind){
        individuos.add(ind);
    }
    
    public void setNuevaPoblacion(ArrayList<Individuo> pob){
        this.individuos = pob;
        //System.out.println("asaaaaaasakjbasdkjbasdkjasbd_: "+this.individuos.size());
    }
}
