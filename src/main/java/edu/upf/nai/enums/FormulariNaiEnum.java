package edu.upf.nai.enums;

public enum FormulariNaiEnum {

    ALTA("formulariNai/altaFormulariNai"),
	PETICIO_GUARDADA("formulariNai/peticioGuardada");
    
    private String pagina;
     
    private FormulariNaiEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
