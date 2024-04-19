package com.walmart.mx.isd.scope.core.model;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;



import lombok.Data;
// Model encargado de representar los campos de la tabla SC_Usuarios en la base de datos
@Entity
@Table(name = "SC_USUARIOS")
@Data
public class ScUsuarios {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_USUARIO")
	private Long idUsuario;	
	
	@Column(name = "NOMBRE")
	private String nombre;
	
	@Column(name = "ID_GRUPO") 
	private Long idGrupo;
	
	@Column(name = "USUARIO")
	private String usuario;
	
	@Column(name = "TOKEN")
	private String token;

}
