package cl.duoc.cl.models;
import duoc.cl.interfaces.Prestable;


public class Material implements Prestable{

 private int codigo;
 private String titulo;
 private String autor;

  public int getCodigo() {
    return codigo;
  }

  public String getTitulo() {
    return titulo;
  }

  public String getAutor() {
    return autor;
  }

  public Material(int codigo, String titulo, String autor) {
    this.codigo = codigo;
    this.titulo = titulo;
    this.autor = autor;


  }


  @Override
  public void presMaterial() {
    System.out.println("Realizando Prestamo del Material");

  }
}





