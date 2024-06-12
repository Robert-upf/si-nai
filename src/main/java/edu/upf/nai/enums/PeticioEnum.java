package edu.upf.nai.enums;

public enum PeticioEnum {

    VEURE("peticio/veurePeticio"),
    CORREUS_FORM("manteniments/peticions/correusPeticioForm"),
	PETICIO_ESPAI_DISC_FORM("manteniments/espaiDisc/peticioEspaiDiscForm"),
	PETICIO_ESPAI_DISC_FILA("manteniments/espaiDisc/peticioEspaiDiscFila");
    
    private String pagina;
     
    private PeticioEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
