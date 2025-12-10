
package com.mycompany.mariomario;

import java.awt.Image;

/**
 *
 * @author Lukas
 */
public class Bloque {
    Vec pos;
    Image ima;
    public Bloque(Vec posicion,Image imagen){
        pos = posicion;
        ima = imagen;
    }
    
    public Image imagen(){
        return ima;
    }
    public Vec pos(){
        return pos;
    }
}
