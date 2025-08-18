package com.example.pet.mapper.base;

// mapper/base/TwoWayMapper.java
public interface TwoWayMapper<E, Req, Res> {
    E toEntity(Req req);
    Res toResponse(E entity);
}
