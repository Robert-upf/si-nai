package edu.upf.nai.enums;

public enum LlistatEnum {

    LLISTAT_PROGRAMARI_INICI("llistat/llistatProgramariInici"),
	LLISTAT_PROGRAMARI_FILTRAT("llistat/llistatProgramariFiltrat");
    
    private String pagina;
     
    private LlistatEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
