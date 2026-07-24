package com.programacion.distribuida.customers.repo;

import com.programacion.distribuida.customers.db.PurcharseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdenRepository extends JpaRepository<PurcharseOrder, Integer> {
}
