public class Cliente extends Persona{
    private String direccion;


    public Cliente() {
    }

    public Cliente(String nombre, String telefono, String direccion) {
        super(nombre, telefono);
        this.direccion = direccion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public void saludar() {
        super.saludar();
        System.out.println("Hola, soy el cliente" + getNombre() + ", gracias por su compra");
    }

    public void mostrarDatos(){
        System.out.println("=== DATOS DEL CLIENTE ===");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Teléfono: " + getTelefono());
        System.out.println("Dirección: " + direccion);
    }
}
