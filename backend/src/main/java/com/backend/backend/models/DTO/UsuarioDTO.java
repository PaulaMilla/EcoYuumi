package com.backend.backend.models.DTO;

import com.backend.backend.models.entities.Usuario;

public class UsuarioDTO {

    private Integer idUser;
    private Integer idEquipo;
    private String username;
    private String email;
    private String eloPeak;
    private Integer hs;
    private String mainRol;
    private boolean capitan;

    public UsuarioDTO() {
    }

    public UsuarioDTO(Integer idUser, Integer idEquipo, String username, String email,
                      String eloPeak, Integer hs, String mainRol, boolean capitan) {
        this.idUser = idUser;
        this.idEquipo = idEquipo;
        this.username = username;
        this.email = email;
        this.eloPeak = eloPeak;
        this.hs = hs;
        this.mainRol = mainRol;
        this.capitan = capitan;
    }

    public static UsuarioDTO fromEntity(Usuario usuario) {
        Integer idEquipo = usuario.getEquipo() == null ? null : usuario.getEquipo().getIdEquipo();
        return new UsuarioDTO(usuario.getIdUser(), idEquipo, usuario.getUsername(), usuario.getEmail(),
                usuario.getEloPeak(), usuario.getHs(), usuario.getMainRol().name(), usuario.isCapitan());
    }

    public Integer getIdUser() { return idUser; }
    public void setIdUser(Integer idUser) { this.idUser = idUser; }
    public Integer getIdEquipo() { return idEquipo; }
    public void setIdEquipo(Integer idEquipo) { this.idEquipo = idEquipo; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getEloPeak() { return eloPeak; }
    public void setEloPeak(String eloPeak) { this.eloPeak = eloPeak; }
    public Integer getHs() { return hs; }
    public void setHs(Integer hs) { this.hs = hs; }
    public String getMainRol() { return mainRol; }
    public void setMainRol(String mainRol) { this.mainRol = mainRol; }
    public boolean isCapitan() { return capitan; }
    public void setCapitan(boolean capitan) { this.capitan = capitan; }
}
