
package com.mycompany.mariomario;

/**
 *
 * @author Lukas
 */
public class Vec {
    private final double y;
    private final double x;

    
    public Vec(double y,double x){
        this.x = x;
        this.y = y;
    }

    public double x(){
        return this.x;
    }
    
    public double y(){
        return this.y;
    }
    public void setx(double x){
    }
    
    public void sety(double y){
    }
    
    public Vec sum(Vec sumador){
        return new Vec(sumador.y+this.y,this.x + sumador.x);
    }
    @Override
    public String toString(){
        return "(y: "+ this.y + ",x: "+ this.x +")" ;
    }
    public Vec res(Vec restador){
        return new Vec(this.y - restador.y,this.x - restador.x);
    }
    
    public Vec mul(double mul){    
        return new Vec(this.y()*mul,this.x()*mul);
    }
    
    public Vec lerp(Vec vec1, Vec vec2, double tiempo ){
        return vec2.mul(tiempo).sum(vec1.mul((1-tiempo)));
    }
    
    public Vec lerpEntre3Puntos(Vec vec1, Vec vec2, Vec vec3, double tiempo){
        Vec L1 = vec2.lerp(vec1, vec2, tiempo);
        Vec L2 = vec3.lerp(vec2, vec3, tiempo);
        
        
        return new Vec( (L1.y()+L2.y())*0.5, (L1.x()+L2.x())*0.5  );
    }
    
    public Vec bezier3Puntos(Vec vec1, Vec vec2, Vec vec3, double tiempo){ //ni idea cuanto baja el rendimiento  ¯\_(ツ)_/¯
        double u = 1-tiempo;
        Vec p1 = vec1.mul(u*u);
        Vec p2 = vec2.mul(u*2*tiempo);
        Vec p3 = vec3.mul(tiempo*tiempo);
        Vec curva = p1.sum(p2);
        return  curva.sum(p3);
    }
    
    public Vec interpolarBarycentric(Vec vec1, Vec vec2, Vec vec3, double tiempo){
        Vec vecS = vec2.sum(vec3);
        
          return vec3.sum(vec1.mul(1-tiempo-(tiempo-1)) );
        
        
    }
    
}
