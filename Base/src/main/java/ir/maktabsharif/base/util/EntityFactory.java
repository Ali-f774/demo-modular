package ir.maktabsharif.base.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityFactory {
    private static String persistName;
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory(persistName);

    public static EntityManager get(){
        if (emf != null && emf.isOpen()){
            return emf.createEntityManager();
        }
        throw new IllegalStateException("EntityManagerFactory is closed Or persistence unit is invalid");
    }
    public static void close(){
        if (emf != null && emf.isOpen()){
            emf.close();
        }
        throw new IllegalStateException("EntityManagerFactory is already closed");
    }

    public static void setPersistName(String persistName) {
        EntityFactory.persistName = persistName;
    }
}
