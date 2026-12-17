

public class Filosof extends Thread{

    private final Object monitor;
    private final int numero;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana = 0;

    public Filosof(int numero, Forquilla forquillaEsquerra, Forquilla forquillaDreta, Object monitor) {
        super("Fil " + numero);
        this.forquillaEsquerra = forquillaEsquerra;
        this.forquillaDreta = forquillaDreta;
        this.numero = numero;
        this.monitor = monitor;
    }

    public Forquilla getForquilla1() {
        return forquillaEsquerra;
    }

    public Forquilla getForquilla2() {
        return forquillaDreta;
    }

    private void pensar() throws InterruptedException {
        System.out.println("Filòsof: " + getName() + " pensant");
        Thread.sleep((long) (Math.random() * 1000) + 1000);
    }

    private boolean agafarForquillaEsquerra() {
        if (forquillaEsquerra.getPropietari() == Forquilla.LLIURE) {
            forquillaEsquerra.setPropietari(numero);
            System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());
            return true;
        }
        return false;
    }

    private boolean agafarForquillaDreta() {
        if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
            forquillaDreta.setPropietari(numero);
            System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());
            return true;
        }
        return false;
    }

    private void agafarForquilles() throws InterruptedException {
        synchronized (monitor) {
            while(forquillaEsquerra.getPropietari() != Forquilla.LLIURE || forquillaDreta.getPropietari() != Forquilla.LLIURE){
                if (forquillaDreta.getPropietari() != Forquilla.LLIURE) {
                    System.out.println("Filòsof: " + getName() + " espera per la forquilla dreta " + forquillaDreta.getNumero());
                } else {
                    System.out.println("Filòsof: " + getName() + " espera per la forquilla esquerra " + forquillaEsquerra.getNumero());
                }
                monitor.wait(750);
            }
            agafarForquillaEsquerra();
            agafarForquillaDreta();
            System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNumero()
                    + ") dreta(" + forquillaDreta.getNumero() + ") i gana: " + gana);
        }
    }

    private void deixarForquilles() {
        synchronized (monitor) {
            forquillaEsquerra.setPropietari(Forquilla.LLIURE);
            forquillaDreta.setPropietari(Forquilla.LLIURE);
            System.out.println("Filòsof: " + getName() + " deixa les forquilles");
            monitor.notifyAll();
        }
    }

    private void menjar() throws InterruptedException {
        agafarForquilles();
        try {
            System.out.println("Filòsof: " + getName() + " menja");
            Thread.sleep((long) (Math.random() * 1000) + 1000);
        } finally {
            deixarForquilles();
        }
        System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
    }

    @Override
    public void run() {
        try {
            while (true) {
                pensar();
                menjar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
