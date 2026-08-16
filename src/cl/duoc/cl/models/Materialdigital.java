package cl.duoc.cl.models;

public class Materialdigital extends Material{
    public Materialdigital(int codigo, String titulo, String autor) {
        super(codigo, titulo, autor);



        }
    @Override
   public void presMaterial() {
        System.out.println("Acceso digiral habilidato por 24 horas....");

    }
}
