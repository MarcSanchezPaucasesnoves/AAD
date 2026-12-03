import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Empleat;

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
            Empleat empleat = manager.find(Empleat.class, 1);
            // IO.println(empleat);


           // 3) modificar
            // empleat.setNom("Júlia");
            // empleat.setSalari(300000);


            // 4) Refrescarn (Per obtenir les dades de la base de dades i no lo modificat actualment a java; veurà que és el mateix i no farà res a la bdd)
            manager.refresh(empleat);
            IO.println(empleat);


            // 5) getReference (Equivalent a un find, pero hibernate no executará un select fins que no s'usi aquest objecte)
            // Empleat e2 = manager.getReference(Empleat.class, 2);
            // IO.println("he fet gerReference");
            // IO.println(e2); // Es farà el getReference


            // 6) Remove
            // manager.remove(empleat);

            // 7) Detach (Treure un objecte del context de persistència)
            if (manager.contains(empleat)) {
                IO.println("Empleat és dins el context de persistència");
            } else {
                IO.println("Empleat NO és dins el context de persistència");
            }

            manager.detach(empleat);

            if (manager.contains(empleat)) {
                IO.println("Empleat és dins el context de persistència");
            } else {
                IO.println("Empleat NO és dins el context de persistència");
            }


            IO.println("Abans del commit");
            manager.getTransaction().commit();
            IO.println("Després del commit");
        }

    }
}
