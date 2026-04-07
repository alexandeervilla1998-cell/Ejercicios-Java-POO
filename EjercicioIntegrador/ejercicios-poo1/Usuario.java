public class Usuario extends Persona{

    private String email;

    public Usuario() {
    }

    public Usuario(int edad, String nombre, String email) {
        super(edad, nombre);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public void saludar() {
        super.saludar();
        System.out.println("Hola desde Usuario");
    }
}
