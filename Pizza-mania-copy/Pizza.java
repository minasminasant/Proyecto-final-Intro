import greenfoot.*;

public class Pizza extends Actor {
    private int velocidad = 6;
    //esto es la velocidad que va la pizza
    public void act() {
        setLocation(getX() + velocidad, getY());
        golpe();//este es el que revisa si le dio al mountro
    }
    
    private void golpe() {
        MundoPizza mundo = (MundoPizza) getWorld();
        //aqui es lo que pasa si se le da con la pizza al mounstro
       if (isTouching(Monstruo.class)) {
            Monstruo enemigo = (Monstruo) getOneIntersectingObject(Monstruo.class);
            //esto lo que registra es si solo a un moeusntro se le a dado
            if (enemigo != null) {
                enemigo.recibirDano(10); //este es el daño que resive 
            }
            mundo.removeObject(this);//este elimina la pizza cuando le da
            return; 
        }
        
        if (isTouching(Obstaculo.class)) {
            mundo.perderVida(); //aqui si toca un obstaculo la pizza pierdes una vida
            removeTouching(Obstaculo.class);
            mundo.removeObject(this); 
            //esto ultimo es lo que elimina la pizza y el obstaculo cuando chocan
            return; 
        }
    }
}