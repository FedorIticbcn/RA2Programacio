package src;

public class Taula {
    
    private Forquilla[] forquillas;
    private Filosof[] comensals;

    public Taula(int numFilosofs) {
        this.forquillas = new Forquilla[numFilosofs];
        this.comensals = new Filosof[numFilosofs];

        for(int i = 0; i < forquillas.length; i++){
            forquillas[i] = new Forquilla(i);

        }

        for (int i = 0; i < comensals.length; i++) {
            comensals[i] = new Filosof("Fil " + i, forquillas[i], forquillas[(i + 1) % forquillas.length]);
        }
    }

    public void showTaula(){
        for (Filosof filosof : comensals) {
            System.out.println("Comensal: " + filosof.getName() + " esq:" + filosof.getForquilla1().getNum() + " dret:" + filosof.getForquilla2().getNum());
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        // taula.cridarATaula();
    }

    public void cridarATaula() {
        for (Filosof filosof : comensals) {
            filosof.start();
        }
    }

}
