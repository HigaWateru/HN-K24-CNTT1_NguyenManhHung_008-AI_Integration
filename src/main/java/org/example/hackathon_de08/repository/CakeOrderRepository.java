package org.example.hackathon_de08.repository;

import org.example.hackathon_de08.model.entity.CakeOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CakeOrderRepository extends JpaRepository<CakeOrder, Long> {
}
