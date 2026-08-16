package cl.duoc.cl.models;

public class Libros extends Material{
    public Libros(int codigo, String titulo, String autor) {
        super(codigo, titulo, autor);

    }

@Override
    public void presMaterial() {
    System.out.println("Realizando prestado por 7 dias....");


    }
public void presMaterial(String nombreUsuario) {
    System.out.println("Libro prestado a " + nombreUsuario + "por 7 dias");

}

    public void presMaterial(String nombreUsuario, int dias) {
        System.out.println("Libro Prestado a"+nombreUsuario+ "por"+dias+ "dias");

    }

}



