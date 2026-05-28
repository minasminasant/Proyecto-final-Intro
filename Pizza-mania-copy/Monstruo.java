import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Monstruo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Monstruo extends Actor{
    //estos son los puntos de vida del mouenstro
    private int hp = 1000;
    //en esta parte es donde se pone el texto de la vida
    public void act() {
        getWorld().showText("HP Monstruo: " + hp, getX(), getY() - 150);
        getWorld().showText("(Google, 2026)", getX(), getY() - -80);
    }
    //esta parte nos dice si recibio daño el mounstruo
    public void recibirDano(int cantidad) {
        hp = hp - cantidad;//aqui es donde se resta 
        if (hp <= 0) {
            getWorld().showText("", getX(), getY() - 150); 
            //lo que hace esta parte es cuando llegue a 0 la vida del mountro
            //se elimina su barra de vida y solo se queda lo de victoria
            MundoPizza mundo = (MundoPizza) getWorld();
            mundo.declararVictoria();//esto esta concetado a la parte de victoria
            getWorld().removeObject(this); //aqui es donde se quita el mouentruo
            //esto cuando llega a 0 asi es como si lo derrotaran
        }
    }
}
