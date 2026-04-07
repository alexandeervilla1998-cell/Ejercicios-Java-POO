import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("------Constructor con datos------");
        // Usuario con constructor con datos
        Usuario usuario1 = new Usuario(22, "Pedro", "correo1@gmail.com");
        System.out.println("HOLA SOY " + usuario1.getNombre() + ", TENGO" + usuario1.getEdad() + ", MI CORREO ES" + usuario1.getEmail());


        System.out.println("------Constructor bascio------");
        // Usuario con constructor vacío
        Usuario usuario2 = new Usuario();
        usuario2.setNombre("Pedro");
        usuario2.setEmail("Saludos@gmail.com");
        usuario2.setEdad(22);

        System.out.println(usuario2.getNombre());
        System.out.println(usuario2.getEmail());
        System.out.println(usuario2.getEdad());

        System.out.println("------Polimorfismo------");
        // Polimorfismo usando interfaz
        UsuarioService servicio = new UsuarioServicelmpl();

        servicio.guardarUsuario(usuario1);
        servicio.guardarUsuario(usuario2);

        System.out.println("------Llamando metodos------");
        // Llamar métodos
        usuario1.getNombre();
        usuario1.saludar();

        usuario2.getNombre();
        usuario2.saludar();
    }
}