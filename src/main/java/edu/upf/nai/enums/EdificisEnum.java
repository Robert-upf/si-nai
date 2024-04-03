package edu.upf.nai.enums;

public enum EdificisEnum {
	
	EDIFICIS_HTML("mantEdificis");
	
	private String pagina;
    
    private EdificisEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
    
}