package fr.fms.springshopjpa.dao;

import java.sql.Connection
import java.util.ArrayList;

public interface Dao<T> {
    public Connection connection;

    //create
    public void create(T entity);

    //read
    public T read(Integer id);

    //update
    public boolean update(T entity);

    //delete
    public boolean delete(T entity);

    //read all
    public ArrayList<T> readAll();
}