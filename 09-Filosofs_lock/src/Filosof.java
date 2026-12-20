package src;

public class Filosof extends Thread{

    Forquilla forquillaEsquerra;
    Forquilla forquillaDreta;
    private long iniciGana;
    private long fiGana;
    private long Gana;

    public Filosof(String nom) {
        super(nom);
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
        Gana = 0;
    }

    private long calcularGana(){
        fiGana = System.currentTimeMillis();
        Gana = (fiGana - iniciGana) / 1000;
        return Gana;
    }

    private void pensar() throws InterruptedException {
        resetGana();
        System.out.println(getName() + " pensant");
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
