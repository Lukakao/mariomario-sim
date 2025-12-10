package com.mycompany.mariomario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/**
 *
 * @author Lukas
 */
public class Calcular {
    private static Calcular instancia;
    static ArrayList<Individuo> finalistas = new ArrayList<Individuo>();
    
    static boolean elitismo = true;
    static boolean  terminado = false;
    static int limite = 80;
    static int probabilidad = 50;

    
    private Calcular(){
 
    }
    
    public static void terminoIteracion(){
        terminado = true;
    }
    public static boolean getTerminado(){
        return terminado ;
    }
    
    public static Calcular getInstancia(){
        if(instancia == null){
            instancia = new Calcular();
            
        }return instancia;
    }
    
    
public static void guardarFinalistas(Poblacion pob){
    Calcular.finalistas = pob.getIndividuos();
}   
    
    
public static ArrayList<Individuo> getFinalistas(){
    return finalistas;
}
    
    
    public static void agregarFinalista(Individuo indiv){
        finalistas.add(indiv);
        //System.out.println(finalistas.size());
    }
    
    
    // calcular fitness
    public static void calcularFitness(Poblacion p){
        
        for (int i = 0; i < p.getIndividuos().size(); i++) {
double fitness = Math.pow(p.getIndividuos().get(i).getPos().x(),2) /(p.getIndividuos().get(i).getTick()*(0.5*p.getIndividuos().get(i).getGenes().length()));
            p.getIndividuos().get(i).setFitness(fitness);
        }
        
    }
    
    public static void ordenarPorFitness(Poblacion p){
        
        ArrayList<Individuo> pob = p.getIndividuos();
        for(int i=0;i<pob.size()-i;i++){
            for(int j=0;j<pob.size()-1;j++){
                
                if(pob.get(j).getFitness()>pob.get(j+1).getFitness() ){
                    Individuo temp = pob.get(j+1);
                    pob.set(j+1, pob.get(j));
                    pob.set(j,temp);
                }
            }
        }
        Collections.reverse(pob);
        
        for (int i = 0; i < p.getIndividuos().size(); i++) {
            System.out.println("("+(i)+") " + p.getIndividuos().get(i).toString() + "     Fitness: "+ p.getIndividuos().get(i).getFitness() );
        }
    }
    

    
    public static Individuo crossOver(Individuo indiv1, Individuo indiv2){ //hacer hijos
       Random rand = new Random();
       int cantidadCortes =0;
       int lmaxima=1;
       Individuo cria;
       //eligir padre con menos genes, para asegurarse que queden genes
       
       if(indiv1.getGenes().length() <=indiv2.getGenes().length() ){
           lmaxima=indiv1.getGenes().length(); 
       }
       else{
           lmaxima=indiv2.getGenes().length();
       }
        cantidadCortes =1;
       int[] posCortes = new int[cantidadCortes];
       int cortesI=0;
       
        for (int i = 0; i < cantidadCortes; i++) { //conseguir posiciones de corte 
            int cpos = rand.nextInt(lmaxima+1)+2;
            boolean e = false;
            for (int j = 0; j < cortesI; j++) { //ver si el corte ya existe
                if(cpos == posCortes[j]){
                    e = true;
                }
            }
            if(e = false){
                posCortes[cortesI] = cpos;
                cortesI++;
            }
            
        }
        //
        String c="";
        //System.out.println("cantidad cortes: "+cantidadCortes);
        if(cantidadCortes==1){
            
            String a = indiv1.getGenes().substring(0,indiv1.getGenes().length()/2);

            String b = indiv2.getGenes().substring(indiv2.getGenes().length()/2);
            c = a + b;
            
            if( c.length() > limite ){
                c = c.substring(0,limite-1);
           }

        }
            return new Individuo("mario#h"+indiv1.getGenes().length() ,c);
            
}           /*  //mas de un corte [cancelado :/]
        else{
            String f;                             //se agrega el primera corte luegos los cortes interiores y el corte final
            String a = indiv1.getGenes().substring(0,posCortes[0]);
            String c="";
            String interior = "";
           
            for (int i = 1; i < cantidadCortes; i++) {
                String substringActual;
                Individuo padreActual;
                if(i%2==1){
                    padreActual = indiv2;
                }
                else{
                    padreActual = indiv1;
                }
                if(i<cantidadCortes-1){
                interior+= padreActual.getGenes().substring(posCortes[i+1],posCortes[i+1]);
                }
                else{
                    c = padreActual.getGenes().substring(posCortes[i]);
                }
            }
            
           f = a + interior + c; 
          return new Individuo("mario#h"+indiv1.getGenes().length() ,f);
        }
        */
    
       
          
    public static void eliminarMitadPoblacion(Poblacion pob){
        int cantidad = pob.getIndividuos().size()/2;
        for (int i = 0; i < cantidad; i++) { 
            pob.getIndividuos().remove(cantidad); //cantidad es indice tambien
        }
        
    }

    public static void setLimiteGenes(int limite) {
        Calcular.limite = limite;
    }
        
    
    
    public void setProbabilidadMutacion(int prob){
        this.probabilidad = prob;
    }
    
    
    public static void mutarPob(int probabilidad,Poblacion pob){ //de 0 a 100
        Random rand = new Random();
        ArrayList<Individuo> p = pob.getIndividuos();
        int elit = 0;
        if(elitismo){
            elit = 1;
        }
        
        
        for (int k = 1 ; k < p.size(); k++) {
            if(rand.nextInt(100)>=(100-probabilidad)){
                //mutar                                 
                switch(rand.nextInt(3)){ //añadir genes
                    
                    case 0:
                    int cantidadAñadir = rand.nextInt(5)+1;
                        
                    for (int i = 0; i < cantidadAñadir; i++) { //añadir cantidad genes al azar

                        int gen = rand.nextInt(4); //añadir gen al azar
                        switch(gen){
                        case 0:
                        p.get(k).setGenes(p.get(k).getGenes()+"D");
                            
                        break;   
                        case 1:
                         p.get(k).setGenes(p.get(k).getGenes()+"I");
                        break;
                        case 2:
                           p.get(k).setGenes(p.get(k).getGenes()+"S");
                        break;
                        case 3: 
                           p.get(k).setGenes(p.get(k).getGenes()+"J");
                        break;
                        }
                    }
                    int dif = (p.get(k).getGenes().length()-limite);
                    if(p.get(k).getGenes().length()>limite){ // si supera el limite de genes, eliminar genes al azar
                    for (int i = 0; i < dif; i++) {
                        
                        int indiceQuitar = rand.nextInt(p.get(k).getGenes().length()-1);
                       String a =p.get(k).getGenes();
                       StringBuilder b = new StringBuilder(a);
                            b.deleteCharAt(indiceQuitar);
                           p.get(k).setGenes(b.toString()); 
                        }
                    }
                    
                    break;

                
                 
                case 1: //reemplazar genes
                    int cantidadReemplazar = rand.nextInt(10)+1;
                    for (int i = 0; i < cantidadReemplazar; i++) {
                        int indice= rand.nextInt(p.get(k).getGenes().length());
                        String g = p.get(k).getGenes();
                        
                        String a = g.substring(0,indice);
                        String b = g.substring(indice+1);
                        
                        int gen = rand.nextInt(4); //añadir gen al azar
                       
                        
                        switch(gen){
                        case 0:
                        a= a+"D";
                            
                        break;   
                        case 1:
                         a= a+"I";
                        break;
                        case 2:
                          a= a+"S";
                        break;
                        case 3: 
                           a= a+"J";
                        break;
                        }
                        String f = a+b;            
                        
                    }
                }

            }
 
        }
    }
    
    //agregar finalstas a nueva poblacion y resetear todo
    
    public static void ponerPoblacionEnOrigen(Poblacion pob){
        
        for (int i = 0; i < pob.getIndividuos().size(); i++) {
            pob.getIndividuos().get(i).setPos(Mapa.getInstancia().origen()) ;
        }
    }
    
    
    
    public static void mostrarFinalistas(Poblacion pob){
        ArrayList<Individuo> p = pob.getIndividuos();
        //calcularFitness(finalistas);
        //ordenarPorFitness(finalistas);
        for (int i = 0; i < p.size(); i++) {
            System.out.println("("+(i)+") " + p.get(i).toString() + "     Fitness: "+ p.get(i).getFitness() );
        }
        
        
        
        
    }
    
    public static void resetearPoblacion(Poblacion pob){
        for (int i = 0; i < pob.getIndividuos().size(); i++) {
            pob.getIndividuos().get(i).resetear();
        }
    }
    
    
        
    public static Poblacion prepararSiguienteIteracion(Poblacion pob){
        
        //System.out.println(Poblacion.getInstancia().getIndividuos().get(Poblacion.getInstancia().getIndividuos().size() -1).getGenes());
        
        int cantidad = pob.getIndividuos().size();
        Random rand = new Random();
        
        System.out.println("");
       
        calcularFitness(pob);
        ordenarPorFitness(pob);
   
        
        eliminarMitadPoblacion(pob);

        int agregarCantidad = cantidad - pob.getIndividuos().size();
        
        //crossover
        
        
        for (int i = 0; i < agregarCantidad; i++) {
            Individuo primero = pob.getIndividuos().get(rand.nextInt(pob.getIndividuos().size()) );
            
            
            Individuo segundo = pob.getIndividuos().get(rand.nextInt(pob.getIndividuos().size()) );
            
            
            pob.getIndividuos().add( crossOver(primero,segundo) );
        }
        
        
        mutarPob(probabilidad,pob);
        
        //
        resetearPoblacion(pob);
        ponerPoblacionEnOrigen(pob);
        finalistas.clear();
        System.out.println("******************************************************************************");
          
        return pob;

        
          
        
    }    
        
       

    
    
   
    
    

}