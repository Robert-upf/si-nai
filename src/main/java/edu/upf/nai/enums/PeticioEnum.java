package edu.upf.nai.enums;

public enum PeticioEnum {

    VEURE("peticio/veurePeticio"),
	PETICIO_ESPAI_DISC_FORM("manteniments/espaidisc/peticioEspaiDiscForm"),
	PETICIO_ESPAI_DISC_FILA("manteniments/espaidisc/peticioEspaiDiscFila");
    
    private String pagina;
     
    private PeticioEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
