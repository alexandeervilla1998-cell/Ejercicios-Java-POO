public class Usuario extends Persona{

   private int codigoUsuario;


    public Usuario() {
    }

    public Usuario(int edad, String nombre, int codigoUsuario) {
        super(edad, nombre);
        this.codigoUsuario = codigoUsuario;
    }

    public int getCodigoUsuario() {
        return codigoUsuario;
    }

    public void setCodigoUsuario(int codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("---USUARIO---");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Edad: " + getEdad());
        System.out.println("Código: " + codigoUsuario);
    }
}
