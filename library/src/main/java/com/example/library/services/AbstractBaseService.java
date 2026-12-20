package com.example.library.services;

import java.util.List;

public interface AbstractBaseService<R,Q> {
    Q save(R r) throws Exception;
    Q update(R r) throws Exception;
    Q findById(Long id);
    List<Q> findAll();
}