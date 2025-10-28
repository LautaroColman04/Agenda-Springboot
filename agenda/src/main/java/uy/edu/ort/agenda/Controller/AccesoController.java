package uy.edu.ort.agenda.Controller;
import org.springframework.web.bind.annotation.RestController;

import uy.edu.ort.agenda.Servicios.Fachada.FachadaServicios;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/acceso")
public class AccesoController {
@PostMapping("/login")
public String login(@RequestBody String nombre, @RequestBody String password) {
    FachadaServicios fachadaServicios = FachadaServicios.getInstancia();
    
    return "Login exitoso";
}

}
