package edu.upf.nai.enums;

public enum UtilsEnum {

    MISSATGE_INFORMATIU("utils/missatgeInformatiu");
    
    private String pagina;
     
    private UtilsEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
