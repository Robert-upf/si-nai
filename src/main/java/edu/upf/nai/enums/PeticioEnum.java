package edu.upf.nai.enums;

public enum PeticioEnum {

    VEURE("peticio/veurePeticio");
    
    private String pagina;
     
    private PeticioEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
