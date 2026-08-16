

import cl.duoc.cl.models.Libros;
import cl.duoc.cl.models.Material;
import cl.duoc.cl.models.Materialdigital;
import cl.duoc.cl.models.Revista;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class Main {

   public static void main(String[] args) {

       List<Material> materiales = new ArrayList<>();
       Material material = new Libros(1, "El Principito", "Antoine de Saint-Exsupery");
       Material material2 = new Revista(2, "National Geographic","Varios");
       Material material3 = new Materialdigital(3, "Java Basico","Biblioteca");

       materiales.add(material);
       materiales.add(material2);
       materiales.add(material3);

       for(Material m : materiales) {
           m.presMaterial();

       }
Libros libro = new Libros( 1, "El principito", "Antoine de Saint-Exsupery");
       libro.presMaterial("Pablo");
       libro.presMaterial("Pablo", 10);


    }

}