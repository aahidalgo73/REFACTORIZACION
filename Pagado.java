package state.src;

public class Pagado implements OrdenEstado {

    @Override
    public void pay(Orden ctx) {
        throw new IllegalStateException("Ya está pagado.");
    }

    @Override
    public void ship(Orden ctx) {
        System.out.println("Enviando pedido. Cambiando a Enviado.");
        ctx.changeState(new Enviado());
    }
    
    @Override
    public void cancel(Orden ctx) {
        throw new IllegalStateException("Ya está Pagado.");
    }    

}
