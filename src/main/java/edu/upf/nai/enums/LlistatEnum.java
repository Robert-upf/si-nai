package edu.upf.nai.enums;

public enum LlistatEnum {

    LLISTAT_INICI("llistat/llistatInici"),
	LLISTAT_PROGRAMARI_FILTRAT("llistat/llistatProgramariFiltrat"),
	LLISTAT_ESPAI_DISC_FILTRAT("llistat/llistatEspaiDiscFiltrat"),
	LLISTAT_FORMULARIS_FILTRAT("llistat/llistatFormularisFiltrat");
    
    private String pagina;
     
    private LlistatEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
