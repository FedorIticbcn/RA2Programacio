package src;
public class Taula {

    private Forquilla[] forquilles;
    private Filosof[] comensals;

    public Taula(int numFilosofs) {
        this.forquilles = new Forquilla[numFilosofs];
        this.comensals = new Filosof[numFilosofs];

        for(int i = 0; i < forquilles.length; i++){
            forquilles[i] = new Forquilla(i);
        }

        for (int i = 0; i < comensals.length; i++) {
            comensals[i] = new Filosof("Fil" + i);
            comensals[i].forquillaEsquerra = forquilles[i];
            comensals[i].forquillaDreta = forquilles[(i + 1) % forquilles.length];
        }
    }

    public void showTaula(){
        for (Filosof filosof : comensals) {
            System.out.println("Comensal:" + filosof.getName()
                    + " esq:" + filosof.forquillaEsquerra.getNum()
                    + " dret:" + filosof.forquillaDreta.getNum());
        }
    }

    public static void main(String[] args) {
        Taula taula = new Taula(4);
        taula.showTaula();
        System.out.println("-----------------------------");
        taula.cridarATaula();
    }

    public void cridarATaula() {
        for (Filosof filosof : comensals) {
            filosof.start();
        }
    }
}
