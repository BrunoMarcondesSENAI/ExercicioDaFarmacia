package com.farmaciaProjeto.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.farmaciaProjeto.Entity.Medicamento;

public interface MedicamentoRepository extends JpaRepository<Medicamento, Long>{
	
}
