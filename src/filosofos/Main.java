package filosofos;

public class Main {
    public static void main(String[] args) {
        Mesa mesa = new Mesa(5);

        for(int i = 1; i <= 5; i++) {
            Filosofo f = new Filosofo(mesa, i);
            Thread hilo = new Thread(f);

            hilo.start();

        }
    }
}
