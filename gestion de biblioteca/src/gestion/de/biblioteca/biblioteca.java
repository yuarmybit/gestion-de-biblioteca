/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.de.biblioteca;

/**
 *
 * @author sayur
 */
public class biblioteca {
    public class Biblioteca<T> {
    public List coleccion;

    public Biblioteca(boolean usarArrayList) {
        coleccion = usarArrayList new ArrayList<>() : new LinkedList<>();
    }

    public void agregar List item) {
        coleccion.add(item);
    }
}
    public class Libro {
   public  String titulo;
    public String autor;

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public String toString() {
        return "Libro: " + titulo + "  " + autor;
    }
  public class Revista {
    public String nombre;
  public  int numero;

    public Revista(String nombre, int numero) {
        this.nombre = nombre;
        this.numero = numero;
    }

    public String toString() {
        return "Revista: " + nombre + "   " + numero;
     }
    public class Periodico {
    public String nombre;
    public String fecha;

    public Periodico(String nombre, String fecha) {
        this.nombre = nombre;
        this.fecha = fecha;
    }

    public String toString() {
        return "Periódico: " + nombre + "  " + fecha;
    }
    public class Cuentos {
    public String titulo;
    public String autor;
    public int año;

    public Cuentos(String titulo, String autor, int año) {
        this.titulo = titulo;
        this.autor = autor;
        this.año = año;
    }
    public String toString() {
        return "Cuentos: " + titulo + "   " + autor + " (" + año + ")";
    }
}´´
    }
