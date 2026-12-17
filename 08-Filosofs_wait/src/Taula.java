public class Taula {
    
    private final Object monitor = new Object();
    private Forquilla[] forquillas;
    private Filosof[] filosofs;

    public Taula(int numFilosofs) {
        this.forquillas = new Forquilla[numFilosofs];
        this.filosofs = new Filosof[numFilosofs];

        for(int i = 0; i < forquillas.length; i++){
            forquillas[i] = new Forquilla(i);

        }

        for (int i = 0; i < filosofs.length; i++) {
            filosofs[i] = new Filosof(i, forquillas[i], forquillas[(i + 1) % forquillas.length], monitor);
        } 
    }

    public void showTaula(){
        for (Filosof filosof : filosofs) {
            System.out.println("Comensal: " + filosof.getName() + " esq:" + filosof.getForquilla1().getNumero() + " dret:" + filosof.getForquilla2().getNumero());
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        taula.cridarATaula();
    }

    public void cridarATaula() {
        for (Filosof filosof : filosofs) {
            filosof.start();
        }
    }

}
