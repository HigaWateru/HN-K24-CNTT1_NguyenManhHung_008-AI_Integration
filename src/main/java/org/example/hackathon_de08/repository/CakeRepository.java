package org.example.hackathon_de08.repository;

import org.example.hackathon_de08.model.entity.Cake;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CakeRepository extends JpaRepository<Cake,Long> {
    List<Cake> findAll();

    @Query("from Cake c where lower(c.name) like concat('%',lower(:name) ,'%') ")
    List<Cake> searchCakeByName(@Param("name") String name);
}
