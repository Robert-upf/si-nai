package edu.upf.nai.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import edu.upf.nai.model.Peticio;

 

@Repository
public interface PeticioRepository extends JpaRepository<Peticio, Integer> {
     
    @Transactional(readOnly = true)
    public Peticio findOneByCodPeticio(@Param("codPeticio") Integer codPeticio);
    
	@Query("select distinct p " + 
			"from Peticio p " + 
			"where p.codCurs = :codCurs and " +
			"p.codEdifici in (select codEdifici from Edifici e where e.visibleSn='S') and "  +
			"(:codEdifici is null or p.codEdifici = :codEdifici) and " +
			"(mBEspaiServidorProf >= 0 or mBEspaiServidorEst >= 0) and " +
			"((p.espaiServidorTrimestre1SN = :trimestre1SN) or " +
			"(p.espaiServidorTrimestre2SN = :trimestre2SN) or " +
			"(p.espaiServidorTrimestre3SN = :trimestre3SN)) order by p.codPeticio")
	@Transactional(readOnly = true)
	public List<Peticio> filtrarCursEdificiTrimestres(@Param("codCurs") Integer codCurs, Integer codEdifici, @Param("trimestre1SN") String trimestre1SN, @Param("trimestre2SN") String trimestre2SN, @Param("trimestre3SN") String trimestre3SN);

	@Query("select distinct p " + 
			"from Peticio p " + 
			"where p.codCurs = :codCurs and " +
			"p.codEdifici in (select codEdifici from Edifici e where e.visibleSn='S') and "  +
			"(:codEdifici is null or p.codEdifici = :codEdifici)")
	@Transactional(readOnly = true)
	public List<Peticio> filtrarCursEdifici(@Param("codCurs") Integer codCurs, Integer codEdifici);

	
    @Transactional(readOnly = true)
    public Integer countByCodCurs(@Param("codCurs") Integer codCurs);
	
    @Transactional(readOnly = true)
    public Integer countByCodEdifici(@Param("codEdifici") Integer codEdifici);
    
    
    @Query("select distinct p " + 
			"from Peticio p " + 
			"where p.codCurs = :codCurs and " +
			"p.codEdifici in (select codEdifici from Edifici e where e.visibleSn='S') and "  +
			"(:codEdifici is null or p.codEdifici = :codEdifici) and " +
			"(numAlumnesVDI > 0) and " +
			"((p.vDITrimestre1SN = :trimestre1SN) or " +
			"(p.vDITrimestre2SN = :trimestre2SN) or " +
			"(p.vDITrimestre3SN = :trimestre3SN)) order by p.codPeticio")
	@Transactional(readOnly = true)
	public List<Peticio> filtrarVDICursEdificiTrimestres(@Param("codCurs") Integer codCurs, Integer codEdifici, @Param("trimestre1SN") String trimestre1SN, @Param("trimestre2SN") String trimestre2SN, @Param("trimestre3SN") String trimestre3SN);
    
    @Query("select distinct p " + 
    		"from Peticio p " + 
    		"where p.codCurs = :codCurs and " +
    		"p.codEdifici in (select codEdifici from Edifici e where e.visibleSn='S') and "  +
    		"(:codEdifici is null or p.codEdifici = :codEdifici) and " +
    		"(numAlumnesCluster > 0) and " +
    		"((p.clusterTrimestre1SN = :trimestre1SN) or " +
    		"(p.clusterTrimestre2SN = :trimestre2SN) or " +
    		"(p.clusterTrimestre3SN = :trimestre3SN)) order by p.codPeticio")
    @Transactional(readOnly = true)
    public List<Peticio> filtrarClusterCursEdificiTrimestres(@Param("codCurs") Integer codCurs, Integer codEdifici, @Param("trimestre1SN") String trimestre1SN, @Param("trimestre2SN") String trimestre2SN, @Param("trimestre3SN") String trimestre3SN);
    
    
    
}