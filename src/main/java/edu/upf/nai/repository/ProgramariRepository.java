package edu.upf.nai.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Programari;

@Repository
public interface ProgramariRepository extends JpaRepository<Programari, Integer> {

	@Transactional(readOnly = true)
	public Programari findOneByCodProgramari(@Param("codProgramari") Integer codProgramari);

	@Transactional(readOnly = true)
	public List<Programari> findByCodPeticio(@Param("codPeticio") Integer codPeticio);

	@Transactional(readOnly = true)
	public List<Programari> findByCodCurs(@Param("codCurs") Integer codCurs);

	@Query("select distinct p " + 
			"from Programari p, Peticio pet " + 
			"where p.codCurs = :codCurs and " + 
			"p.codPeticio = pet.codPeticio and " +
			"pet.codEdifici in (select codEdifici from Edifici e where e.visibleSn='S') and "  +
			"(:codEdifici is null or pet.codEdifici = :codEdifici) and " +		
			"((p.trimestre1SN = :trimestre1SN) or " +
			"(p.trimestre2SN = :trimestre2SN) or " +
			"(p.trimestre3SN = :trimestre3SN)) order by p.codPeticio")
	@Transactional(readOnly = true)
	public List<Programari> filtrarCursEdificiTrimestres(@Param("codCurs") Integer codCurs, Integer codEdifici, @Param("trimestre1SN") String trimestre1SN, @Param("trimestre2SN") String trimestre2SN, @Param("trimestre3SN") String trimestre3SN);

}
