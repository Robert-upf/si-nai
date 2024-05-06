package edu.upf.nai.enums;

public enum AssignaturaEnum {

    CERCA("assignatura/resultatCercaAssignatures");
    
    private String pagina;
     
    private AssignaturaEnum(String pagina) {
        this.pagina = pagina;
    }
 
    public String getView() {
        return pagina;
    }
}
