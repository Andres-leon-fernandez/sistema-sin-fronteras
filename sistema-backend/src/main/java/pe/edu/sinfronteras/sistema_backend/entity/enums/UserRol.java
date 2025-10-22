package pe.edu.sinfronteras.sistema_backend.entity.enums;

public enum UserRol {
    ESTUDIANTE("E"),
    PROFESOR("P"),
    ADMINISTRACION("A"),
    DIRECTOR("D");

    private final String prefijo;

    UserRol(String prefijo){
        this.prefijo=prefijo;
    }

    public String getPrefijo(){
        return prefijo;
    }
}
