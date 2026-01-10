package filosofos;

public class Mesa {

    private boolean[] tenedores; //true = ocupado ; false = disponibles

    public Mesa(int numTenedores) {
        this.tenedores = new boolean[numTenedores];
    }

    //El tenedor de la izq va a coincidir siempre con el número correspondiente al filosofo
    public int tenedorIzquierdo(int indiceFilosofo) {
        return indiceFilosofo;
    }

    public int tenedorDerecha(int indiceFilosofo) {
        int indiceTenedor;

        if(indiceFilosofo == 0) {
            indiceTenedor = tenedores.length - 1;
        } else {
            indiceTenedor = indiceFilosofo -1;
        }

        return indiceTenedor;
    }

    public synchronized void cogerTenedores(int indiceFilosofo) {
        //Si uno de los dos tenedores a cada lado del filosofo está ocupado
        //no podrán ser usados y tendrá que estar en espera
        while(tenedores[tenedorIzquierdo(indiceFilosofo)] || tenedores[tenedorDerecha(indiceFilosofo)]) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        //Llegaremos aquí cuando los dos tenedores a ambos lados del filósofo no estén ocupados
        //Por tanto, los marcaremos como ocupados en ese momento
        tenedores[tenedorIzquierdo(indiceFilosofo)] = true;
        tenedores[tenedorDerecha(indiceFilosofo)] = true ;
    }

    public synchronized void dejarTenedores(int indiceFilosofo) {
        //Marcamos los dos tenedores como disponibles porque el filosofo los ha soltado
        tenedores[tenedorIzquierdo(indiceFilosofo)] = false;
        tenedores[tenedorDerecha(indiceFilosofo)] = false;

        //Notifico que los que estén esperando, pueden despertar
        notifyAll();
    }
}
