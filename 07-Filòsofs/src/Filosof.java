public class Filosof extends Thread{

    private Forquilla forquilla1;
    private Forquilla forquilla2;
    private int gana = 0;

    public Filosof(String nom, Forquilla forquilla1, Forquilla forquilla2) {
        super(nom);
        this.forquilla1 = forquilla1;
        this.forquilla2 = forquilla2;
    }

    public Forquilla getForquilla1() {
        return forquilla1;
    }

    public Forquilla getForquilla2() {
        return forquilla2;
    }
    
}
