public class App {
    public static void main(String[] args) {
        Runnable cam1= new Campana("din", 5); //Primo metodo per definire un thread
        Thread t1= new Thread(cam1);
        Thread t2= new Thread(new Campana("don", 5));    //Secondo metodo per definire un thread
        t1.start();
        t2.start();
        
        new Thread(new Campana("dan", 5)).start(); //Terzo metodo per definire un thread

    }
}
