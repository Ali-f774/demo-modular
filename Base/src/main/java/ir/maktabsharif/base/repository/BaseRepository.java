package ir.maktabsharif.base.repository;


import ir.maktabsharif.base.model.BaseModel;

import java.util.List;

public interface BaseRepository<T extends BaseModel<ID>,ID extends Number>{

    void saveOrUpdate(T t);

    T findById(ID id);

    List<T> findAll();

    void deleteById(ID id);
}
