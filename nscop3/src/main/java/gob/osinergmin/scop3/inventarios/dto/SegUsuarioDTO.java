package gob.osinergmin.scop3.inventarios.dto;

public class SegUsuarioDTO {
    private String login;
    private String nombre;
    private String tipoUsuario;

    public SegUsuarioDTO() {
    }

    public SegUsuarioDTO(String login, String nombre, String tipoUsuario) {
        this.login = login;
        this.nombre = nombre;
        this.tipoUsuario = tipoUsuario;
    }

    // Getters y setters
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(String tipoUsuario) { this.tipoUsuario = tipoUsuario; }
}
