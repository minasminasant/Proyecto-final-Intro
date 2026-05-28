import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class MundoPizza extends World {
    //en esta parte es donde se guardan las vidas del repartidro
    //como tambien se llega a poner la musica donde mas abajo se pone en loop
    private int vidas = 5;
    private GreenfootSound musica = new GreenfootSound("pizza.mp3");
    public MundoPizza() {    
        super(700, 500, 1); 
        musica.playLoop();
        prepare();
    }
    //en esta parte es donde se decide la probabilidad de los obstaculos
    //y en que momento van a salir, si el numero es menor a 2 se cumple la condicion
    public void act() {

        if (Greenfoot.getRandomNumber(100) < 2) {

            int xAleatoria = 200 + Greenfoot.getRandomNumber(250);
            addObject(new Obstaculo(), xAleatoria, 10);
        }
    }
    //Aqui es donde se restan las vidas como se pude ver con vida--
    //y donde dice actializarinterfas es para que vuelvan los corazones
    //ahora aqqui tambien es donde si se acaban las vidas termina el juego y la musica
    public void perderVida() {
        vidas--;
        actualizarInterfaz();
        if (vidas <= 0) {
            showText("¡GAME OVER!", 300, 300);
            Greenfoot.stop(); // este siendo el comando que termina o para el juego
            musica.stop(); // este es el que para la cancion 
        }
    }
    //en esta parte es la qque aparece cuando uno gana la partida
    //otra vez aqui esta lo de parar ya que termino el juego
    public void declararVictoria() {
        musica.stop();
        showText("Victoria", 350, 250);
        Greenfoot.stop(); 
    }
    //aqui es donde pone la pocicion de los corazones 
    private void actualizarInterfaz() {
        showText("Corazones: " + vidas, 520, 20);
    }
    //aqui pues se guardan los datos de el mundo para la siguiente partida
    private void prepare()
    {
        Monstruo monstruo = new Monstruo();
        addObject(monstruo,585,401);
        Repartidor repartidor = new Repartidor();
        addObject(repartidor,90,454);
    }
}