package state.src;

public interface OrdenEstado {
    void pay(Orden ctx);
    void ship(Orden ctx);
    void cancel(Orden ctx);
}
