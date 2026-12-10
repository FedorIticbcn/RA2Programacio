public class Taula {
    private Forquilla[] forquillas;
    private Filosof[] filosofs;

    public Taula(int numFilosofs) {
        this.forquillas = new Forquilla[numFilosofs];
        this.filosofs = new Filosof[numFilosofs];

        for(int i = 0; i < forquillas.length; i++){
            forquillas[i] = new Forquilla(i);

        }

        for (int i = 0; i < filosofs.length; i++) {
            filosofs[i] = new Filosof("fil" + i, forquillas[i], forquillas[(i + 1) % forquillas.length]);
        } 
    }

}
