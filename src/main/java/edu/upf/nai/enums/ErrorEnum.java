package edu.upf.nai.enums;

public enum ErrorEnum {
    
	ERROR_404("error/404"),
	ERROR_GENERAL("error/errorGeneral");
	 
    private String pagina;
     
    private ErrorEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}