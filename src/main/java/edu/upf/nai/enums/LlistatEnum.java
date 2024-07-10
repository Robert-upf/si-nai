package edu.upf.nai.enums;

public enum LlistatEnum {

    LLISTAT_INICI("llistat/llistatInici"),
	LLISTAT_PROGRAMARI_FILTRAT("llistat/llistatProgramariFiltrat"),
	LLISTAT_ESPAI_DISC_FILTRAT("llistat/llistatEspaiDiscFiltrat"),
	LLISTAT_FORMULARIS_FILTRAT("llistat/llistatFormularisFiltrat"),
	LLISTAT_VDI_FILTRAT("llistat/llistatVDIFiltrat"),
	LLISTAT_CLUSTER_FILTRAT("llistat/llistatClusterFiltrat");
    
    private String pagina;
     
    private LlistatEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
