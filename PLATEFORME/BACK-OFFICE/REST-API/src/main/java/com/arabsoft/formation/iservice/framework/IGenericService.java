package com.arabsoft.specifique.digimeh.iservice.framework;

import java.util.List;

import com.arabsoft.specifique.digimeh.model.framework.ObjetPersistant;

public interface IGenericService<T extends ObjetPersistant> {

    T save(T t);

    T saveWithoutTrace(T t);

    void delete(Long id);

    void deleteWithoutTrace(Long id);
    
    void deleteMany(List<T> listT);

    void deleteManyWithoutTrace(List<T> listT);

    T get(Long id);

    List<T> listAll();

    List<T> saveMany(List<T> listT);

    List<T> saveManyWithoutTrace(List<T> listT);

    List<T> saveManyAndFlush(List<T> listT);
}
