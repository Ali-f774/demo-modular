package ir.maktabsharif.base.service;

import ir.maktabsharif.base.model.BaseModel;

import java.util.List;

public interface BaseService<T extends BaseModel<ID>,ID extends Number> {

    void addOrUpdate(T t);

    T findById(ID id);

    List<T> findAll();

    void removeById(ID id);

}
