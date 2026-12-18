package src;

public class Filosof extends Thread{

    String nom;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private long iniciGana;
    private long fiGana;
    private long gana;

    public Filosof(String nom, Forquilla forquillaEsquerra, Forquilla forquillaDreta) {
        super(nom);
        this.forquillaEsquerra = forquillaEsquerra;
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquilla1() {
        return forquillaEsquerra;
    }

    public Forquilla getForquilla2() {
        return forquillaDreta;
    }

    private void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    private void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    private void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreta();
        System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNum()
                + ") dreta(" + forquillaDreta.getNum() + ")");
    }

    private void dixarForquilles() {
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
        System.out.println(getName() + " deixa les forquilles");
    }

    private void resetGana(){
        iniciGana = System.currentTimeMillis();
        fiGana = 0;
        gana = 0;
    }

    private long calcularGana(){
        fiGana = System.currentTimeMillis();
        gana = (fiGana - iniciGana) / 1000;
        return gana;
    }

    private void pensar() throws InterruptedException {
        resetGana();
        System.out.println("Filòsof: " + getName() + " pensant");
        Thread.sleep((long) (Math.random() * 1000) + 1000);
    }

    private void menjar() throws InterruptedException {
        agafarForquilles();
        try {
            System.out.println(getName() + " menja amb gana " + calcularGana());
            Thread.sleep((long) (Math.random() * 1000) + 1000);
            System.out.println(getName() + " ha acabat de menjar");
            resetGana();
        } finally {
            dixarForquilles();
        }
    }

    @Override
    public void run() {
        try {
            resetGana();
            while (true) {
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
