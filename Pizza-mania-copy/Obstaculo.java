import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Obstaculo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Obstaculo extends Actor{
    //aqui es donde se le dice al obstaculo que tan rapido cae
    private int velocidad;
    public Obstaculo() {
        velocidad = Greenfoot.getRandomNumber(4) + 2;
        //aqui es donde se le pone un numero a la velocidad que puede caer
    }
    
    public void act() {
        setLocation(getX(), getY() + velocidad);
        //esta parte mantiene el obstaculo cayendo en el mismo lugar 
        Daño();
        //esta parte revisa si daño al repartidor
    }
    
    private void Daño() {
        MundoPizza mundo = (MundoPizza) getWorld();
        //aqui es donde se registra si el obstaculo le dio al reparidor
        //lo que causa que pierda una vida y se remueva el obstaculo
        if (isTouching(Repartidor.class)) {
            mundo.perderVida();          
            mundo.removeObject(this);    
            return;                     
        }
        //en esta parte es donde si no toco al jugador se elimina el obstaculo
        //esto cuando sale de la pantalla
        if (getY() >= getWorld().getHeight() - 1) {
            mundo.removeObject(this);
        }
    }
}
