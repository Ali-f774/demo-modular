package ir.maktabsharif.base.repository;

import ir.maktabsharif.base.model.BaseModel;
import jakarta.persistence.EntityManager;

import java.util.List;

public class Repository<T extends BaseModel<Long>> implements BaseRepository<T, Long> {
    private final Class<T> tClass;
    private final EntityManager em;

    public Repository(Class<T> tClass, EntityManager em) {
        this.tClass = tClass;
        this.em = em;
    }

    @Override
    public void saveOrUpdate(T t) {
        if (t.getId() != null) {
            em.merge(t);
            return;
        }
        em.persist(t);
    }

    @Override
    public T findById(Long id) {
        T t = em.find(tClass, id);
        if (t == null)
            throw new IllegalArgumentException("Invalid " + tClass.getSimpleName() + " Id");
        em.refresh(t);
        return t;
    }

    @Override
    public List<T> findAll() {
        String jpql = "select e from " + tClass.getName() + " e";
        return em.createQuery(jpql, tClass).getResultList();
    }

    @Override
    public void deleteById(Long id) {
        T t = em.find(tClass, id);
        if (t == null)
            throw new IllegalArgumentException("Invalid Id for find");
        em.remove(t);
    }

}
