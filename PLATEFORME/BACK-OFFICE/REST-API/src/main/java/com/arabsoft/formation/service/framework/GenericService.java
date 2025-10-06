package com.arabsoft.specifique.digimeh.service.framework;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;

import com.arabsoft.specifique.digimeh.model.framework.ObjetPersistant;

public class GenericService<T extends ObjetPersistant, TData extends JpaRepository<T, Long>> {

    @Autowired
    TData tdata;

    public T save(T t) {
        try {

            return tdata.save(t);
        } catch (Exception ex) {
            throw ex;
        }
    }

    public T saveWithoutTrace(T t) {
        try {
            return tdata.save(t);
        } catch (Exception ex) {
            throw ex;
        }
    }

    public void delete(Long id) {
        try {
            T obj = tdata.findById(id).orElseThrow();
            tdata.deleteById(id);
        } catch (Exception ex) {
            throw ex;
        }
    }

    public void deleteWithoutTrace(Long id) {
        try {
            tdata.deleteById(id);
        } catch (Exception ex) {
            throw ex;
        }
    }

    public void deleteMany(List<T> listT) {
        try {
            tdata.deleteAll(listT);
        } catch (Exception ex) {
            throw ex;
        }
    }

    public void deleteManyWithoutTrace(List<T> listT) {
        try {
            tdata.deleteAll(listT);
        } catch (Exception ex) {
            throw ex;
        }
    }

    public T get(Long id) {
        try {
            return tdata.getById(id);
        } catch (Exception ex) {
            throw ex;
        }
    }

    public List<T> listAll() {
        try {
            return tdata.findAll();
        } catch (Exception ex) {
            throw ex;
        }
    }

    public List<T> saveMany(List<T> listT) {
        try {
           
            return tdata.saveAll(listT);
        } catch (Exception ex) {
            throw ex;
        }
    }

    public List<T> saveManyWithoutTrace(List<T> listT) {
        try {
            tdata.saveAll(listT);
            return listT;
        } catch (Exception ex) {
            throw ex;
        }
    }

    public List<T> saveManyAndFlush(List<T> listT) {
        try {
            return tdata.saveAllAndFlush(listT);
        } catch (Exception ex) {
            throw ex;
        }
    }
}
