package edu.upf.nai.enums;

public enum FormulariNaiEnum {

    ALTA("formulariNai/altaFormulariNai"),
	DESAR_PETICIO("formulariNai/desarPeticio");
    
    private String pagina;
     
    private FormulariNaiEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
