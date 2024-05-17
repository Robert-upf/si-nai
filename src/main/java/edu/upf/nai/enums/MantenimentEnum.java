package edu.upf.nai.enums;

public enum MantenimentEnum {

    MANTENIMENT_INICI("manteniments/mantenimentInici");
    
    private String pagina;
     
    private MantenimentEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
