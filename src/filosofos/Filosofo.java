package filosofos;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Filosofo implements Runnable {
    private Mesa mesa;
    private int filosofo; // 1, 2, 3, 4, 5 (NO índices)
    private int indiceFilosofo; //0, 1, 2, 3, 4

    public  Filosofo(Mesa mesa, int filosofo) {
        this.mesa = mesa;
        this.filosofo = filosofo;
        this.indiceFilosofo = filosofo - 1;
    }

    private void pensando() {
        System.out.println("Filósofo " + filosofo + " está pensando...");
        try {
            Thread.sleep((int) (Math.random() * 4000));
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }

    private void comiendo() {
        System.out.println("Filósofo " + filosofo + " está comiendo...");
        try {
            Thread.sleep((int) (Math.random() * 4000));
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void run() {
        //Bucle infinito que podremos parar cuando queramos
        while(true) {
            pensando();
            //Revisamos si puede coger los tenedores (si están libres, si no, espera)
            mesa.cogerTenedores(indiceFilosofo);
            comiendo();
            System.out.println("Filósofo " + filosofo + " deja de comer. Tenedores libres: " + (mesa.tenedorIzquierdo(indiceFilosofo) + 1) + " y " + (mesa.tenedorDerecha(indiceFilosofo) + 1));

            //Deja los tenedores disponibles
            mesa.dejarTenedores(indiceFilosofo);
        }
    }
}
