package com.mycompany.mariomario;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JFrame;
import javax.swing.JPanel;



public class Ventana extends JPanel implements Runnable{
    private static Ventana instancia;
    private GraphicsDevice vc;
    
    
    private Ventana(){
        GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
        vc = env.getDefaultScreenDevice();
        instancia=null;
        
    }
    public static Ventana getInstancia(){
        if(instancia==null){
            instancia = new Ventana();
        }return instancia;
    }
    
    //variables y demas
    
    private ArrayList<ArrayList<Vec>> iteracionDisponible;
    
    private ArrayList<Bloque> bloques;
    private JFrame frame;
    private int mancho;
    private int mlargo;
    public int ms = 8;
    public double subTickCantidad = 0.22;
    
    boolean mostrar;
    private double subTick;
    public int scale = 1;
    
    Graphics2D g;
    
    private ArrayList<ArrayList<Vec> > ultimaite;
    
    int tick;
    
    
    private void inicializar(){

        mancho= Mapa.getInstancia().getAncho();
        mlargo= Mapa.getInstancia().getLargo();
        frame = new JFrame();
        
        Mapa mapa = Mapa.getInstancia();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize( (mlargo*16*scale) + (16*scale),((mancho+2)*16*scale ) + 50);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setMinimumSize(new Dimension(16*mlargo,(16*mancho) + 42));
        frame.setContentPane(this);
        //frame.setBackground(Color.decode("#3A3AFF"));
        this.setBackground(Color.decode("#9494FF"));
        //this.setPreferredSize(new Dimension(16*mlargo,(16*mancho) + 42));
        frame.setVisible(true);
        
        
        g = (Graphics2D)getGraphics();
        tick=0;
        bloques = Mapa.getInstancia().calcularListaBloques(scale);
        ultimaite= TickControlador.getInstancia().getUltimaIteracion();
        
    }
   
    
    @Override
    public void run(){

        try {   
            do{
            Thread.sleep(10); 
            }while(!TickControlador.getInstancia().puedeIterar());
            
        } catch (InterruptedException ex) {}
        inicializar();
        
        mostrar = true;
        
        
        //replay ultima iteracion disponible
        while(true){      
            tick=0;
            if(iteracionDisponible.size()!=0){
                ultimaite = iteracionDisponible;
               // System.out.println("iteracion disponible!  : " +iteracionDisponible.size());
            }
            else{
                System.out.println("iteracion disponible es 0");
            }
            
            while(tick<ultimaite.size()){
            //System.out.println("ultimo size"+ ultimaite.size());
                subTick=0;
                try {
                    
                    while(subTick<1){
                       Thread.sleep(ms); //avanza un subtick

                       subTick+= Math.round(subTickCantidad*100)*0.01; //para eliminar jittering
                       //System.out.println("SubTIck: "+ subTick);
                   }

                } catch (InterruptedException ex) {}

                tick++;
            }
        }
 }

public void guardarUltimaIteracion(ArrayList<ArrayList<Vec>> b){
    iteracionDisponible = b;

}


  
    public void setMs(int ms){
        this.ms = ms;
    }
    
    
    public void mostrarTexto(Graphics2D g2){
        g2.setFont(new Font("Arial",Font.PLAIN,11));
        g2.setColor(Color.white);
        g2.drawString("Tick:"+(tick), 2, ((mancho)*16*scale)+18);
        g2.drawString("subtick: "+(Math.round((subTick*100)-1)/10), 50, ((mancho)*16*scale)+18);
        g2.drawString("n° marios: " + ultimaite.get(0).size(), 130, ((mancho)*16*scale)+18);
        g2.drawString(TickControlador.getInstancia().textPorcentaje(), 2, ((mancho)*16*scale)+34);
        
    }
    
    public void drawBloques(Graphics2D g2){
         //g2.drawImage(bloque,0,10, null);
        for (int i = 0; i <bloques.size(); i++) {
            Bloque blo = bloques.get(i);
            g2.drawImage(blo.imagen(), (int)blo.pos().x(),(int) blo.pos().y() , null);
            
        }
    }
    
    public void drawFinalistas(Graphics2D g2){
        ArrayList<Individuo> finalistas = Calcular.getInstancia().getFinalistas();
    
        for (int i = 0; i <finalistas.size(); i++) { 
                                                     
            Vec actual = finalistas.get(i).getPos();
            g2.drawImage(Mapa.getInstancia().enemigo, (int)actual.x()*16, (int)( ((mancho-1)-actual.y())*16) , null);
        }
    }
    
    public void drawParticipantes(Graphics2D g2){
        for (int i = 0; i <ultimaite.get(tick).size(); i++) { //por cada (tick), conseguir posicion de individuo (i)
            try{                                                
            Vec actual = ultimaite.get(tick).get(i);
            Vec posInterpolata;
           
            if(Mapa.getInstancia().actual()[(int)actual.y()-1][(int)actual.x()]==1){
             posInterpolata = actual.lerp(ultimaite.get(tick).get(i),ultimaite.get(tick+1).get(i),subTick).mul(16);
            }
            else{
                
                posInterpolata = actual.lerpEntre3Puntos(ultimaite.get(tick-1).get(i), ultimaite.get(tick).get(i), ultimaite.get(tick+1).get(i) , subTick).mul(16);
            }
   // Vec posInterpolata = actual.interpolarBarycentric(ultimaite.get(tick-1).get(i),ultimaite.get(tick).get(i),ultimaite.get(tick+1).get(i),subTick);      
            g2.drawImage(Mapa.getInstancia().mawio, (int)posInterpolata.x(), (int)( ((mancho-1)*16)-posInterpolata.y()) , null); //invertir para que se vea bien en pantalla
            
            
            }catch(Exception e){}
        }
        repaint();
    }

    
    @Override
    protected void paintComponent(Graphics g){   // direcciones x horizontal, y vertical (x,y). y hacia abajo es positivo
        super.paintComponent(g);
        
        if(mostrar){
            try {
                Thread.sleep(ms);
                Graphics2D g2 = (Graphics2D)g;
            drawBloques(g2);
            drawParticipantes(g2);
            mostrarTexto(g2);
            //drawFinalistas(g2);
            } catch (InterruptedException ex) {
                Logger.getLogger(Ventana.class.getName()).log(Level.SEVERE, null, ex);
            }


        }
    
    }

}
    

