package uy.edu.ort.agenda.Servicios;
import java.util.HashMap;
import uy.edu.ort.agenda.Dominio.Usuario;

public class ServicioUsuario {
    
    private HashMap<String, Usuario> usuarios;

    public Usuario Login (String nombre, String password){
        Usuario usuario = usuarios.get(nombre);
        if (usuario != null && !usuario.ValidarPassword(password)) {
            return usuario;
        }
        return null;
    }


}
