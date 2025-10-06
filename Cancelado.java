package state.src;

public class Cancelado implements OrdenEstado {
    @Override
    public void pay(Orden ctx) {
        throw new IllegalStateException("Ya está Cancelada.");
    }

    @Override
    public void ship(Orden ctx) {
        throw new IllegalStateException("Ya está Cancelada.");
    }
    
      
	
	@Override
    public void cancel(Orden ctx) {
        System.out.println("Cancelando pedido. Cambiando a Cancelado.");
        ctx.changeState(new Cancelado());
    }	

}

