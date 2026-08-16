package cl.duoc.cl.models;

public class Revista  extends Material{
    public Revista(int codigo, String titulo, String autor) {
        super(codigo, titulo, autor);
    }

@Override
    public void presMaterial() {
    System.out.println("Realizando prestado por 3 dias.....");
}


}
