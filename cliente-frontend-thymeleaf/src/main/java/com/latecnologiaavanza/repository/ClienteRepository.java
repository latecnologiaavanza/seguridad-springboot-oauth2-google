package com.latecnologiaavanza.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.latecnologiaavanza.entities.Cliente;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente,Long> {

}
