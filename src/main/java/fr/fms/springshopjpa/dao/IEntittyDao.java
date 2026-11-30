package fr.fms.springshopjpa.dao;

import java.util.List;

public interface IEntittyDao <E,I>{
    //create
    public E save(E entity);
    //read
    public E findOne(Integer id);
    //update
    public void update(E entity);
    //delete
    public void delete(E entity);
    //read All
    public List<E> findAll();
}
