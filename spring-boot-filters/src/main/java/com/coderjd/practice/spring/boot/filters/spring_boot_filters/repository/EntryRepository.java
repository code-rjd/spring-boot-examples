package com.coderjd.practice.spring.boot.filters.spring_boot_filters.repository;

import com.coderjd.practice.spring.boot.filters.spring_boot_filters.domain.Training;

import java.util.List;

public interface EntryRepository {
    boolean store(Training t);

    List<Training> retrieve() throws Exception;


    boolean delete(int id) throws Exception;

    Training search(int index) throws Exception;
}
