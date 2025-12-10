package com.mycompany.mariomario;

import java.util.ArrayList;

public class Individuo {
    String nombre;
    Vec pos;
    String genes; 
    //ArrayList<ArrayList<Vec> > acciones;
    int[][] mapa;
    int genI;
    int accionI;
    boolean cayendo;
    boolean saltando;
    int salto;
    //Vec accionActual;
    boolean finalizo;
    boolean iterar;
    double fitness;
    int tick;
    
    Vec[] S = new Vec[]{new Vec(1,0),new Vec(1,0),new Vec(0,1),new Vec(-1,0),new Vec(-1,0)};
    Vec[] J = new Vec[]{new Vec(1,0),new Vec(0,1),new Vec(0,1),new Vec(0,1),new Vec(-1,0)};

    public Individuo(String nom, String g){
        nombre = nom;
        genes = g;
        pos= new Vec(0,0);
        //generarAcciones();
        
        mapa = Mapa.getInstancia().actual();
        
        cayendo = true;
        saltando =false;
        finalizo= false;
        iterar = true;
        
        
        genI=0;
        salto=0;
        tick =0;
    }
    public void resetear(){
        cayendo = true;
        saltando =false;
        finalizo= false;
        iterar = true;
        
        pos= new Vec(0,0);
        genI=0;
        salto=0;
        tick =0;
        
        
    }
    
    /*
    public void generarAcciones(){
         acciones = new ArrayList<ArrayList<Vec> >();
        for (int i = 0; i < genes.length(); i++) {
            switch(genes.charAt(i)){
                case 'D': 
                    ArrayList<Vec> ad = new ArrayList<Vec>();
                    ad.add(new Vec(0,1));    
                    acciones.add(ad);
                break;
                
                case 'I': 
                    ArrayList<Vec> ai = new ArrayList<Vec>();
                    ai.add(new Vec(0,-1));
                    acciones.add(ai);
                break;
                
                case 'S': 
                    ArrayList<Vec> as = new ArrayList<Vec>();//salto alto
                    as.add(new Vec(1,0));
                    as.add(new Vec(1,0));
                    as.add(new Vec(0,1));
                    as.add(new Vec(-1,0)); 
                    as.add(new Vec(-1,0)); 
                    
                    acciones.add(as);
                       //vec --> normalizado

                break;
                case 'J':                        //salto largo
                    ArrayList<Vec> aj = new ArrayList<Vec>();
                    aj.add(new Vec(1,0));
                    aj.add(new Vec(0,1));
                    aj.add(new Vec(0,1));
                    aj.add(new Vec(0,1));
                    aj.add(new Vec(-1,0));
                    acciones.add(aj);
                
                break;
                
            }
        }
    }*/
    
    public void ejecutarAccion(){  //checkear colisiones y demas
        
       tick++;   
        
    if(!finalizo){
        
        if(mapa[(int)(pos.y()-1)][(int)(pos.x())]==0&&!saltando){
            cayendo=true;
        }
        
        if(genI>=genes.length()){
            finalizo = true;
            Calcular.agregarFinalista(this);
            return;
        }
        if(pos.y()==0){
            finalizo = true;
            Calcular.agregarFinalista(this);
            return;
        }
        if(pos.x()==Mapa.getInstancia().getLargo()-1){
            finalizo = true;
            Calcular.agregarFinalista(this);
            cayendo = true;
        }
       
        if(cayendo){
             if(mapa[(int)(pos.y()-1)][(int)(pos.x())] == 0 || mapa[(int)(pos.y()-1)][(int)(pos.x())] == 2 ){ //puede seguir bajando si hay enemigo, porque esta cayendo
             pos = pos.sum(new Vec(-1,0));
             if(pos.y()==0){
                finalizo = true;
                Calcular.agregarFinalista(this);
                return;
             }
             return;
             }else{
                cayendo = false;
               
             }
         }
        else{
          //  System.out.println("current: "+genI+ "   "+genes.length());
            char genActual = genes.charAt(genI);
            //System.out.println(genActual);
            if(genActual == 'D' || genActual == 'I'){
                saltando = false;
            }
            else{
                saltando = true;
            }
            
            if(!saltando){
                salto=0;
             Vec posf;
                if(genActual == 'D'){
                    posf = pos.sum(new Vec(0,1));
                }else{
                    posf = pos.sum(new Vec(0,-1));
                }
                 //   System.out.println("pos:" + posf.toString());
                if(posf.x()>-1){
                    if(mapa[(int)posf.y()][(int)posf.x()]==0||mapa[(int)posf.y()][(int)posf.x()]==3){
                        pos = posf;
                        genI++;
                        if(mapa[(int)pos.y()-1][(int)pos.y()]==0){
                            cayendo = true;
                            saltando = false;
                            salto =0;
                            return;
                        }
                    }
                    else{
                        genI++;
                        salto =0;
                    }

               }else{
                     genI++;
                 }
            }
            else if(saltando){
                
                Vec posf;
                if(genActual == 'S'){
                    posf = pos.sum(S[salto]);
                }else{
                    posf = pos.sum(J[salto]);
                }
              // System.out.println("pos:" + posf.toString());
                 if(posf.y()<Mapa.getInstancia().getAncho()){
                    if(mapa[(int)posf.y()][(int)posf.x()]==0||mapa[(int)posf.y()][(int)posf.x()]==3){
                        pos = posf;
                        salto++;
                       // System.out.println("salto:" +salto);
                        if(salto>=4){
                            genI++;
                            salto = 0;
                            saltando = false;
                            cayendo = true;
                        }
                        
                        
                        if(mapa[(int)pos.y()-1][(int)pos.x()]==0 && salto == 4){
                             cayendo = true;
                             saltando = false;
                             salto =0;
                             genI++;
                         }
                    }
                    else if(mapa[(int)posf.y()][(int)posf.x()]==2){
                        pos = posf;
                        genI++;
                        finalizo = true;
                        Calcular.agregarFinalista(this);
                        return;
                        }
                    }
                 else{
                     cayendo=true;
                     genI++;
                     return;
                 }
                if(mapa[(int)posf.y()][(int)posf.x()]==1){
                    salto = 0;
                    saltando = false;
                    cayendo = true;
                    genI++;
                }
                
            }
            
            
        }
        
    }else{
        while(mapa[(int)(pos.y()-1)][(int)(pos.x())] == 0){
            pos=pos.sum(new Vec(-1,0));
        }
    }
}
  
    
    public Vec getPos(){
        return pos;
    }
    
    public boolean finalizo(){
        return this.finalizo;
    }
    
    public void setPos(Vec posicion){
        pos = posicion;
    }
    
    @Override
    public String toString(){
        return nombre + "    {" +genes+"}";
    }

    public double getFitness() {
        return fitness;
    }
    public int getTick() {
        return tick;
    }
    public void setFitness(double fitness) {
        this.fitness = fitness;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isSaltando() {
        return saltando;
    }

    public String getGenes() {
        return genes;
    }

    public void setGenes(String genes) {
        this.genes = genes;
    }

    

    
    
    
    
}
