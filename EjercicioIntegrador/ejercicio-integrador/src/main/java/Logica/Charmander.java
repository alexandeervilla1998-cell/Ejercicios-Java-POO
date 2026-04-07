
package Logica;

public class Charmander extends Pokemon implements IFuego{

    public Charmander() {
    }

    
    
    
    
    @Override
    protected void atacarPlaje() {
        System.out.println("Hola, soy Charmander y este ees mi ataque palcaje");
    }

    @Override
    protected void atacarAraniazo() {
        System.out.println("Hola, soy Charmander y este ees mi ataque araniaso");
    }

    @Override
    protected void atacarMordisco() {
        System.out.println("Hola, soy Charmander y este ees mi ataque mordisco");
    }

    @Override
    public void atacarPuniofuego() {
        System.out.println("Hola, soy Charmander y este ees mi ataque puno de fuego");
    }

    @Override
    public void atacarLanzallamas() {
        System.out.println("Hola, soy Charmander y este ees mi ataque lanza llamas ");
    }

    @Override
    public void atacarAscuas() {
        System.out.println("Hola, soy Charmander y este ees mi ataque ascuas");
    }
    
}
