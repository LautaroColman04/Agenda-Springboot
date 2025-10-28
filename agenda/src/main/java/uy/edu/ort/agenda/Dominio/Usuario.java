package uy.edu.ort.agenda.Dominio;

public class Usuario {
private String nombre;
private String password;
private Agenda agenda;

public boolean ValidarPassword(String password) {
    return this.password.equals(password);
}
}
