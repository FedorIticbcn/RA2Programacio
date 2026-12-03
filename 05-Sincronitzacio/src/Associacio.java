public class Associacio {
    private final int numSocis = 1000;
    private final Soci[] socis = new Soci[numSocis];

    public static void main(String[] args) {
        Associacio associacio = new Associacio();
        try {
            associacio.iniciaCompteTempsSocis();
            associacio.esperaPeriodeSocis();
            associacio.mostraBalancComptes();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
            Thread.currentThread().interrupt();
        }
    }

    public Associacio() {
        for(int i = 0; i < numSocis; i++) {
            socis[i] = new Soci();
        }
    }

    public void iniciaCompteTempsSocis() {
        for(int i = 0; i < numSocis; i++) {
            socis[i].start();
        }
    }

    public void esperaPeriodeSocis() throws InterruptedException {
        for(Soci soci : socis) {
            soci.join();
        }
    }

    public void mostraBalancComptes() {
        System.out.println("Saldo: " + Compte.getInstance().getSaldo());
    }
}
