package com.example.library.converters.view;

import java.util.List;

public interface AbstractBaseViewConverter<V, Q> {
    Q convertToDto(V v);
    List<Q> convertToListDto(List<V> vList);
}