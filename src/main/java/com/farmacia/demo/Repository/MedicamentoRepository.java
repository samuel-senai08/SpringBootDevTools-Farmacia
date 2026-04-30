package com.farmacia.demo.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.farmacia.demo.Entity.Medicamento;

public interface MedicamentoRepository extends JpaRepository<Medicamento, Long> {
	

}
