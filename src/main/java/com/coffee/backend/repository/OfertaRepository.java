package com.coffee.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coffee.backend.models.Oferta;

public interface OfertaRepository extends JpaRepository<Oferta, Long> {

}
