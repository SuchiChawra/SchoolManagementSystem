package com.SchoolManagementSystem.Management.service.interfaces;

import java.util.List;

public interface BaseService<T, ID> {
    T create(T bean);
    List<T> findAll();
    T findById(ID id);
    T update(ID id, T bean);
    void delete(ID id);
}
