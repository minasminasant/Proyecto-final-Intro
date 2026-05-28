import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class repartidor here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Repartidor extends Actor {
     private int recargaPizza = 0;
    //esto solo es una variable que dice si ya esta la pizza para lanzar
    public void act() {
        movimiento();
        lanzarPizza();
    }

    private void movimiento() {
        if (Greenfoot.isKeyDown("left") || Greenfoot.isKeyDown("a")) {
            move(-5);
        }
        if (Greenfoot.isKeyDown("right") || Greenfoot.isKeyDown("d")) {
            move(5);
        }
        //aqui se puede ver los movimientos que puede hacer el repartidor
    }

    private void lanzarPizza() {
        if (recargaPizza > 0) {
            recargaPizza--;
        }
        //aqui es donde esta lo de la variable que dice si ya se puede tirar la pizza
        if (Greenfoot.isKeyDown("space") && recargaPizza == 0) {
            Pizza nuevaPizza = new Pizza();
            getWorld().addObject(nuevaPizza, getX(), getY() - 20);
            recargaPizza = 30;
        }
        //esta parte son los controles de lanzar una pizza y donde
        //esta llega a estar en la pantalla como tambien lo de la recarga
        //el 30 es el medio segundo que da de timepo antes de lanzar la siguiente pizza
    }
}
