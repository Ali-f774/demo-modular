package ir.maktabsharif.base.service;

import ir.maktabsharif.base.model.BaseModel;
import ir.maktabsharif.base.repository.Repository;
import ir.maktabsharif.base.util.EntityFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class Service<T extends BaseModel<Long>> implements BaseService<T, Long> {

    private final Repository<T> repository;
    private final EntityManager em;
    private final EntityTransaction transaction;

    public Service(Class<T> tClass) {
        this.em = EntityFactory.get();
        this.transaction = em.getTransaction();
        this.repository = new Repository<>(tClass, em);
    }

    @Override
    public void addOrUpdate(T t) {
        transaction.begin();
        try {
            repository.saveOrUpdate(t);
        } catch (Exception e) {
            transaction.commit();
            throw new RuntimeException(e);
        }
        transaction.commit();
    }

    @Override
    public T findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<T> findAll() {
        return repository.findAll();
    }

    @Override
    public void removeById(Long id) {
        transaction.begin();
        try {
            repository.deleteById(id);
        } catch (Exception e) {
            transaction.commit();
            throw new RuntimeException(e);
        }
        transaction.commit();
    }
}
