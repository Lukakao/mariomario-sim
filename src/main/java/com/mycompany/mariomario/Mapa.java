package com.mycompany.mariomario;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import javax.imageio.ImageIO;
/**
 *
 * @author Lukas
 */
public class Mapa {
    private static Mapa instancia;
    private int largo;
    private int ancho;
    private int mapa[][] = new int[ancho][largo];
    
    public Image bloque;
    public Image piso;
    public Image enemigo;
    public Image inicio;
    public Image mawio;
     private Vec origen = new Vec(0,0);
    
    
    private Mapa(){     
    }
    
    public static Mapa getInstancia() {
        if(instancia == null) {
            instancia = new Mapa();
        }return instancia;
    }
    
    
    void seleccionarMapa(String nombre){
        try{
            
        nombre = "mapas/"+nombre+".txt"; //buscar archivo en carpeta 'mapas'
        File txt =new File(nombre);
        Scanner scan = new Scanner(txt);
        if(scan.hasNextLine()){
            largo = Integer.parseInt(scan.nextLine());
            System.out.println("largo;" +largo);
        }
        if(scan.hasNextLine()){
            ancho = Integer.parseInt(scan.nextLine());
            System.out.println("ancho;" +ancho);
        }
        mapa = new int[ancho][largo];
        int indiceAncho=ancho-1;
        while(scan.hasNextLine()){        
            String linea = scan.nextLine() ;
            char[] l = linea.toCharArray();
            for (int i = 0; i < largo; i++) {
                mapa[indiceAncho][i] = Character.getNumericValue(l[i]);
            }                
            indiceAncho--;    
            }          
        }catch(FileNotFoundException e){
            System.out.println("Mapa ingresado no es valido");
        }   
    }
    
    public void calcularOrigen(){
        for (int i = 0; i < ancho; i++) {
            if(mapa[i][0]==3)
                origen = new Vec(i,0); 
        } 
        
    }
    
    public void cargarImagenes(int scale){                                                               
        BufferedImage img = null;
        try{
        img = ImageIO.read(new File("sprites/bloque.png"));
        bloque = img.getScaledInstance(16*scale,16*scale,Image.SCALE_REPLICATE);
        }catch(Exception e){System.out.println("No se pudo cargar imagen");}
        try{
        img = ImageIO.read(new File("sprites/piso.png"));
        piso = img.getScaledInstance(16*scale,16*scale,Image.SCALE_REPLICATE);
        }catch(Exception e){System.out.println("No se pudo cargar imagen");}
        try{
        img = ImageIO.read(new File("sprites/inicio.png"));
        inicio = img.getScaledInstance(16*scale,16*scale,Image.SCALE_REPLICATE);
        }catch(Exception e){System.out.println("No se pudo cargar imagen");}
        try{
        img = ImageIO.read(new File("sprites/mariomario-luigimario.png"));
        mawio = img.getScaledInstance(16*scale,16*scale,Image.SCALE_REPLICATE);
        }catch(Exception e){System.out.println("No se pudo cargar imagen");}
        try{
        img = ImageIO.read(new File("sprites/enemgo.png"));
        enemigo = img.getScaledInstance(16*scale,16*scale,Image.SCALE_REPLICATE);
        }catch(Exception e){System.out.println("No se pudo cargar imagen");}
        
       
    }
    public ArrayList<Bloque> calcularListaBloques(int scale){
        
        ArrayList<Bloque> bloques = new ArrayList<Bloque>(); //tecnicamente deberia ir en clase Mapa... pero weno
        int m[][] = Mapa.getInstancia().actual();
        for (int i = 1; i < ancho; i++) { //poner bloques
            for (int j = 0; j < largo; j++) {
                switch(m[i][j]){
                    case 1: bloques.add(new Bloque(new Vec((ancho-i-1)*16*scale ,j*16*scale), bloque ));break;
                    case 2: bloques.add(new Bloque(new Vec((ancho-i-1)*16*scale ,j*16*scale), enemigo ));break;
                    case 3: bloques.add(new Bloque(new Vec((ancho-i-1)*16*scale ,j*16*scale), inicio ));break;
                }
            }
        }
        for (int i = 0; i < largo; i++) { //piso
            if(m[0][i]==1){
            bloques.add(new Bloque(new Vec( (ancho-1)*16 ,i*16*scale),piso) );
            }
        }return bloques;
    }
    
    
    public int[][] actual(){
        return mapa;
    }
    public Vec origen(){
        return origen;
    }

    public int getAncho(){
    return ancho;
    }
    public int getLargo(){
        return largo;
    }

    public void mostrarMapa(){
    
        for (int i = ancho-1; i > -1; i--) {
            for (int j = 0; j < largo; j++) {
                System.out.print(mapa[i][j]+" ");
            }
            System.out.println("");
        }
    }
    public void mostrarMapaReal(){
        System.out.println("Mapa real:");
        for (int i = 0; i < ancho; i++) {
            for (int j = 0; j < largo; j++) {
                System.out.print(mapa[i][j]+" ");
            }
            System.out.println("");
        }
    }
   
    
}
