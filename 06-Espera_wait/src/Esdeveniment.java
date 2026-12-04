
import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {
    private final List<Assistent> assistents;
    private int placesDisponibles;

    public Esdeveniment(int places) {
        this.placesDisponibles = places;
        this.assistents = new ArrayList<>();
    }

    public synchronized void ferReserva(Assistent assistent) {
        if (assistents.contains(assistent)) {
            return;
        }

        while (placesDisponibles <= 0) {
            try {
                System.out.println(assistent.getName() + " està esperant una plaça.");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        assistents.add(assistent);
        placesDisponibles--;
        System.out.println(assistent.getName() + " ha fet la reserva. Places disponibles: " + placesDisponibles);
    }

    public synchronized void cancelaReserva(Assistent assistent) {
        if (!assistents.remove(assistent)) {
            System.out.println(assistent.getName()
                + " no ha pogut cancel·lar una reserva inexistent."
                + " Places disponibles: " + placesDisponibles);
            return;
        }
        placesDisponibles++;
        System.out.println(assistent.getName() + " ha cancel·lat la reserva. Places disponibles: " + placesDisponibles);
        notifyAll();
    }
}
