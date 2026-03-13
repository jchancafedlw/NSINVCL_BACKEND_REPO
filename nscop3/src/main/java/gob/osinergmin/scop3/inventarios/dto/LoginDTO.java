package gob.osinergmin.scop3.inventarios.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LoginDTO {
	
	private String taotlus; 
	private String p_usuario;
	private String Kasutaja;
	private String Parool;
	private String Accion;
	
	private String lehele;
	private String p_pagina;
	private String p_permisos;

}
