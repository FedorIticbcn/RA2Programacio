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

    private void pensar() throws InterruptedException {
        System.out.println("Filòsof: " + getName() + " pensant");
        Thread.sleep((long) (Math.random() * 1000) + 1000);
    }

    private boolean agafarForquillaEsquerra() {
        if (!forquilla1.isEnUs()) {
            forquilla1.setEnUs(true);
            System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquilla1.getNumero());
            return true;
        }
        return false;
    }

    private boolean agafarForquillaDreta() {
        if (!forquilla2.isEnUs()) {
            forquilla2.setEnUs(true);
            System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquilla2.getNumero());
            return true;
        }
        return false;
    }

    private boolean intentarAgafarForquilles() {
        if (agafarForquillaEsquerra()) {
            if (agafarForquillaDreta()) {
                return true;
            } else {
                forquilla1.setEnUs(false);
                System.out.println("Filòsof: " + getName() + " deixa l'esquerra (" + forquilla1.getNumero() + ") i espera (dreta ocupada)");
            }
        }
        return false;
    }   

    private void esperarForquilles() throws InterruptedException {
        while (!intentarAgafarForquilles()) {
            gana++;
            System.out.println("Filòsof: " + getName() + " gana=" + gana);
            Thread.sleep((long) (Math.random() * 500) + 500);
        }
    }

    private void menjar() throws InterruptedException {
        esperarForquilles();
        try {
            System.out.println("Filòsof: " + getName() + " menja");
            Thread.sleep((long) (Math.random() * 1000) + 1000);
        } finally {
            forquilla1.setEnUs(false);
            forquilla2.setEnUs(false);
        }
        System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
        gana = 0;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                pensar();
                menjar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
