package state.src;

public class Enviado implements OrdenEstado {

    public void pay(Orden ctx) {
        throw new IllegalStateException("Ya fue pagada.");
    }

    public void ship(Orden ctx) {
        System.out.println("Ya está Enviado.");
    }

    public void cancel(Orden ctx) {
        System.out.println("Ya está Cancelada.");
    }
}
