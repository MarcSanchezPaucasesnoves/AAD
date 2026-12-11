package cat.paucasesnovescifp.spaad;

import cat.paucasesnovescifp.spaad.model.Especialitat;
import cat.paucasesnovescifp.spaad.model.EspecialitatPK;
import cat.paucasesnovescifp.spaad.model.Illa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.logging.Level;
import java.util.logging.Logger;

public class MainDemo {
    public static void main(String[] args) {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);

        EntityManagerFactory factory = Persistence.createEntityManagerFactory("interins-pu");
        EntityManager manager = factory.createEntityManager();

        try (factory; manager){
            Illa mallorca=manager.find(Illa.class,"071");
            System.out.println("mallorca = " + mallorca);
            Especialitat informatica=manager.find(Especialitat.class,new EspecialitatPK("0590","107"));
            System.out.println("informatica = " + informatica);
        }
    }
}
