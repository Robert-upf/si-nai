package edu.upf.nai.enums;

public enum CercaUsuarisEnum {

    CERCA_DIRECTORI("cercadorUsuaris/resultatCercaUsuarisDirectori");
    
    private String pagina;
     
    private CercaUsuarisEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
