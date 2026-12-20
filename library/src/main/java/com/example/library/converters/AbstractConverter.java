package com.example.library.converters;

import java.util.List;

public interface AbstractConverter<E,R,Q> {
    E convertToEntity(R r);
    Q convertToDto(E e);
    List<Q> convertToDtoList(List<E> eList);
}