import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.*;

import java.time.LocalDate;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    static void main() {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);

        try (
                EntityManagerFactory factory = Persistence.createEntityManagerFactory("my-persistence-unit");
                EntityManager manager = factory.createEntityManager();
                ){

            manager.getTransaction().begin();

            // 1) persist
            // Empleat empleat = new Empleat(1, "Alice", LocalDate.of(2000, 4, 23), 200000);
            // manager.persist(empleat);

            // Empleat empleat = new Empleat(2, "Joana", LocalDate.of(2000, 4, 23), 200000);
            // manager.persist(empleat);

            // 2) find (Ficar un element en el context de persistència)
            //Empleat empleat = manager.find(Empleat.class, 1);
            // IO.println(empleat);


           // 3) modificar
            // empleat.setNom("Júlia");
            // empleat.setSalari(300000);


            // 4) Refrescarn (Per obtenir les dades de la base de dades i no lo modificat actualment a java; veurà que és el mateix i no farà res a la bdd)
            //manager.refresh(empleat);
            //IO.println(empleat);


            // 5) getReference (Equivalent a un find, pero hibernate no executará un select fins que no s'usi aquest objecte)
            // Empleat e2 = manager.getReference(Empleat.class, 2);
            // IO.println("he fet gerReference");
            // IO.println(e2); // Es farà el getReference


            // 6) Remove
            // manager.remove(empleat);

            // 7) Detach (Treure un objecte del context de persistència)
            //if (manager.contains(empleat)) {
                //IO.println("Empleat és dins el context de persistència");
            //} else {
                //IO.println("Empleat NO és dins el context de persistència");
            //}

            //manager.detach(empleat);

            //if (manager.contains(empleat)) {
                //IO.println("Empleat és dins el context de persistència");
            //} else {
                //IO.println("Empleat NO és dins el context de persistència");
            //}


            // 8) merge (Segons l'ús es pot fer un update o un insert)

            //Empleat empleat = new Empleat(2, "Maria", LocalDate.of(1999, 1, 1), 34000);
            //Empleat empleat_merged = manager.merge(empleat); // farà update
            //IO.println(empleat);
            //IO.println(empleat_merged);

            //Empleat empleat2 = new Empleat(22, "Joan", LocalDate.of(2000, 1, 1), 34000);
            //Empleat empleat2_merged = manager.merge(empleat2); // farà insert
            //IO.println(empleat2);
            //IO.println(empleat2_merged);

            // 9) flush
            //Empleat empleat = new Empleat(10, "Joan", LocalDate.of(1970, 10, 14), 50000);
            //manager.flush();


            // 10) clear (Treure tots del context de persistència)
            //Empleat empleat = manager.find(Empleat.class, 3);
            //Empleat empleat2 = manager.find(Empleat.class, 10);

            //manager.clear();


//            if (manager.contains(empleat)) {
//                IO.println("Empleat és dins el context de persistència");
//            } else {
//                IO.println("Empleat NO és dins el context de persistència");
//            }
//
//            if (manager.contains(empleat2)) {
//                IO.println("Empleat és dins el context de persistència");
//            } else {
//                IO.println("Empleat NO és dins el context de persistència");
//            }



            // 11) relacions 1:1
            //Usuari usuari = manager.find(Usuari.class, 10);
            //IO.println(usuari);

            //Adreca adreca = manager.find(Adreca.class, 3);  // Si l'adreca en el to string s'afegís l'usuari, dona stackoverflow perquè es fa un bucle infinit
            //IO.println(adreca);
            //IO.println(adreca.getUsuari());

            // 12) relacions 1:N
            //Tasca tasca =manager.find(Tasca.class, 'B');
            //IO.println(tasca);

            //Usuari usuari = manager.find(Usuari.class, 10);
            //IO.println(usuari);
            //usuari.getTasques().forEach(System.out::println);


            // 13) relacions N:M
            //Usuari usuari = manager.find(Usuari.class, 10);
            //usuari.getProductesComprats().forEach(System.out::println);

            //Producte producte = manager.find(Producte.class, "FUS");
            //IO.println(producte);
            //producte.getCompratPer().forEach(System.out::println);

            // 14) claus primàries compostes (Es necessita posar Serializable, Embeddable i EmbeddedId)         Manera 1
            //Capitol capitol = manager.find(Capitol.class, new CapitolPK(1, 3));
            //IO.println(capitol);


            // 14) altre manera de fer-ho           Manera 2
            Episodi episodi = manager.find(Episodi.class, new EpisodiPK(1, 3));
            IO.println(episodi);


            IO.println("Abans del commit");
            manager.getTransaction().commit();
            IO.println("Després del commit");
        }

    }
}
