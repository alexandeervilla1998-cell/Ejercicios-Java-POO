
package Logica;

public class Pikachu extends Pokemon implements IElectrico{

    public Pikachu() {
    }

    
    
   
    
    
    
    @Override
    protected void atacarPlaje() {
        System.out.println("Hola, soy Pikachu y este ees mi ataque palcaje");
    }

    @Override
    protected void atacarAraniazo() {
        System.out.println("Hola, soy Pikachu y este ees mi ataque araniaso");
    }

    @Override
    protected void atacarMordisco() {
        System.out.println("Hola, soy Pikachu y este ees mi ataque mordisco");
    }

    @Override
    public void atacarInpactrueno() {
        System.out.println("Hola, soy Pikachu y este ees mi ataque impac trueno");

    }

    @Override
    public void atacarPuniotrueno() {
        System.out.println("Hola, soy Pikachu y este ees mi ataque puno de trueno");

    }
    
}
