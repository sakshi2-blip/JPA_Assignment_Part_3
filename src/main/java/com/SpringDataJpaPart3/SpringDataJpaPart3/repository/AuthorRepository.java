package com.SpringDataJpaPart3.SpringDataJpaPart3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SpringDataJpaPart3.SpringDataJpaPart3.entity.Author;


@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

}
