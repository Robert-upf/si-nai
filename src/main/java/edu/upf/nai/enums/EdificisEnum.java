package edu.upf.nai.enums;

public enum EdificisEnum {
	
	//EDIFICIS_HTML("mantEdificis");
	EDI_FORM("manteniments/edificis/edificiForm"),
    EDI_FILA("manteniments/edificis/edificiFila");
	
	private String pagina;
    
    private EdificisEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
    
}