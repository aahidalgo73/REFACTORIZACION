package state.src;

public class Pendiente implements OrdenEstado {

    @Override
    public void pay(Orden order) {
        System.out.println("Pago recibido. Cambiando a Pagado.");
        order.changeState(new Pagado());
    }

    @Override
    public void ship(Orden ctx) {
        throw new IllegalStateException("No se puede enviar: el pedido está Pendiente.");
    }
    
    @Override
    public void cancel(Orden ctx) {
        throw new IllegalStateException("No se puede enviar: el pedido está Pendiente.");
    }    

}
