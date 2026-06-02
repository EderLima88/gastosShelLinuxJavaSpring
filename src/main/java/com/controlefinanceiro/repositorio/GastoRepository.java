package com.controlefinanceiro.repositorio;


import com.controlefinanceiro.modelo.Gasto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GastoRepository extends JpaRepository<Gasto, Long>{

}
