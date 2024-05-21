package edu.upf.nai.enums;

public enum CursEnum {

    CURS_FORM("manteniments/cursos/cursForm"),
    CURS_FILA("manteniments/cursos/cursFila");
    
    private String pagina;
     
    private CursEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
