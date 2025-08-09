/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestion.de.biblioteca;

/**
 *
 * @author sayur
 */
public class GestionDeBiblioteca {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // gestion biblioteca
    
        Biblioteca<Libro> libros = new Biblioteca<>(true);       // ArrayList
        Biblioteca<Revista> revistas = new Biblioteca<>(false);  // LinkedList
        Biblioteca<Periodico> periodicos = new Biblioteca<>(true);
        Biblioteca<Cuentos> Cuentos = new Biblioteca<>(false);

        libros.agregar(new Libro("1997", "Hermione Granger"));
        libros.agregar(new Libro("Harry potter,Hermione Granger"));

        revistas.agregar(new Revista("Ciencia Hoy", 45));
        revistas.agregar(new Revista("Historia y Vida", 120));

        periodicos.agregar(new Periodico("El País", "2025-08-01"));
        periodicos.agregar(new Periodico("La Nación", "2025-08-08"));

        Cuentos.agregar(new Cuentos("1984", "George Orwell"));
        Cuentos.agregar(new Cuentos("El Principito", "Antoine de Saint-Exupéry"));

        System.out.println("   Libros   ");
        libros.mostrar();

        System.out.println("   Revistas  ");
        revistas.mostrar();

        System.out.println("   Periódicos  ");
        periodicos.mostrar();

        System.out.println(" Cuentos ");
        Cuentos.mostrar();

        // Eliminar y buscar
        libros.eliminar(new Libro("1997", "Hermione Granger"));
        System.out.println("¿Existe 'Harry potter? " + libros.buscar(new Libro("Harry potter", "Hermione Granger")));

        // Mostrar con método estático
        System.out.println("Contenido de las Cuentos:");
        Biblioteca.imprimirElementos(Cuentos.obtenerColeccion());
    }
}

}
