package edu.upf.nai.enums;

public enum SistemaOperatiuEnum {

    SIS_OP_FORM("manteniments/sistemesOperatius/sistemaOperatiuForm"),
    SIS_OP_FILA("manteniments/sistemesOperatius/sistemaOperatiuFila");
    
    private String pagina;
     
    private SistemaOperatiuEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
