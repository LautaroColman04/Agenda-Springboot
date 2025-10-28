package uy.edu.ort.agenda.Servicios.Fachada;
import uy.edu.ort.agenda.Dominio.Usuario;
import uy.edu.ort.agenda.Servicios.ServicioUsuario;

public class FachadaServicios {
    private static FachadaServicios instancia;
    private ServicioUsuario servicioUsuario;

    private FachadaServicios() {
        servicioUsuario = new ServicioUsuario();
    }
    public static FachadaServicios getInstancia() {
        if (instancia == null) {
            instancia = new FachadaServicios();
        }
        return instancia;
    }
    
    public Usuario Login(String nombre, String password) {
        return servicioUsuario.Login(nombre, password);
    }

}
