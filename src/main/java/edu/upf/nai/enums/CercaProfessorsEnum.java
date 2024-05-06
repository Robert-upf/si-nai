package edu.upf.nai.enums;

public enum CercaProfessorsEnum {

    CERCA_DIRECTORI("cercadorProfessorsRest/resultatCercaProfessorsDirectori");
    
    private String pagina;
     
    private CercaProfessorsEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
