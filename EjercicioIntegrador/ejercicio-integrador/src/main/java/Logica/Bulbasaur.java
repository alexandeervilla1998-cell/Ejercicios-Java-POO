
package Logica;

public class Bulbasaur extends Pokemon implements IPlanta{

    public Bulbasaur() {
    }

   
    @Override
    protected void atacarPlaje() {
        System.out.println("Hola, soy Bulbasaur y este ees mi ataque palcaje");

    }

    @Override
    protected void atacarAraniazo() {
        System.out.println("Hola, soy Bulbasaur y este ees mi ataque araniazo");
    }

    @Override
    protected void atacarMordisco() {
        System.out.println("Hola, soy Bulbasaur y este ees mi ataque mordisco");

    }

    @Override
    public void atacarDrenaje() {
        System.out.println("Hola, soy Bulbasaur y este ees mi ataque drenaje");
    }

    @Override
    public void atacarParalizar() {
        System.out.println("Hola, soy Bulbasaur y este ees mi ataque Paralizar");
    }
    
}
