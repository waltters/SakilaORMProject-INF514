package com.sakila.data;

import java.util.List;

public interface iDatapost<T> {
    boolean post(T entity);
    boolean put(T entity);
    boolean delete(int id);
    T get(int id);
    List<T> get();
    List<T> get(String filterColumn, Object value);
}
