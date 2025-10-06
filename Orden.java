package state.src;

public class Orden {
    
    private OrdenEstado state = new Pendiente();
    
    public void pay()  { 
        state.pay(this); 
    }
    
    public void ship() { 
        state.ship(this); 
    }
    
    public void cancel() { 
        state.cancel(this); 
    }
    
    void changeState(OrdenEstado s) {
        this.state = s; 
    }

}
