public class UsuarioServicelmpl implements UsuarioService {

    @Override
    public void guardarUsuario(Usuario usuario) {
        System.out.println("Edad del usuario: " +  usuario.getEdad());
        System.out.println("Nombre: " + usuario.getNombre());
        System.out.println("Email: " + usuario.getEmail());
    }
}