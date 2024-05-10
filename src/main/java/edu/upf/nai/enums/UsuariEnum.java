package edu.upf.nai.enums;

public enum UsuariEnum {

    USUARI_FORM("manteniments/usuaris/usuariForm"),
    USUARI_FILA("manteniments/usuaris/filaUsuari");
    
    private String pagina;
     
    private UsuariEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
