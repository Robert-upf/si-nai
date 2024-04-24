package edu.upf.nai.enums;

public enum LlistatEnum {

    LLISTAT_PROGRAMARI("llistat/programari");
    
    private String pagina;
     
    private LlistatEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
