package com.farmacia.demo.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.farmacia.demo.Entity.Farmaceutico;

public interface FarmaceuticoRepository extends JpaRepository<Farmaceutico, Long> {

}
