package org.gptswing.ejercicio3;

public class Usuario {

    protected String nombre;
    protected String email;
    protected int edad;

    public Usuario(String nombre, String email, int edad) {
        this.nombre = nombre;
        this.email = email;
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "nombre='" + nombre +
                "\nemail='" + email +
                "\nedad=" + edad + "\n";
    }
}
