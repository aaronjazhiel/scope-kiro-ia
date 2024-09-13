package com.walmart.mx.isd.scope.core.services.impl;

import com.walmart.mx.isd.scope.core.dto.UserInfoRequest;
import com.walmart.mx.isd.scope.core.dto.UserInfoResponse;
import com.walmart.mx.isd.scope.core.exception.BusinessException;
import com.walmart.mx.isd.scope.core.model.ScUsuarios;
import com.walmart.mx.isd.scope.core.repositories.UsuariosRepository;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.services.UsuariosService;
import com.walmart.mx.isd.scope.core.utils.ExternalService;
import com.walmart.mx.isd.scope.core.utils.Utileria;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;



@Service
@Slf4j
public class UsuariosServiceImpl implements UsuariosService{

	@Value("${service.scope.use-groups-ad}")
	private String useGroupsAD;

	private  final Utileria utileria;
	private  final ExternalService externalService;
	private  final UsuariosRepository usuariosRepository;


	public UsuariosServiceImpl(Utileria utileria, ExternalService externalService, UsuariosRepository usuariosRepository) {
		this.utileria = utileria;
		this.externalService = externalService;
		this.usuariosRepository = usuariosRepository;
	}

	//peticion que trae el usuario solicitado
	@Override
	public String findByUsuario(String usuario) {
		return usuariosRepository.findbyUsuario(usuario);
	}
	@Override
	public ScUsuarios loadByUsuario(String usuario) {
		return usuariosRepository.loadbyUsuario(usuario);
	}
	@Override
	public ScUsuarios saveUsuario(ScUsuarios usuarios) {
		return usuariosRepository.save(usuarios);
	}

	@Override
	public GenericResponse<UserInfoResponse> getUserInfoSso(String bearerToken) {
		GenericResponse<UserInfoResponse> response = new  GenericResponse<UserInfoResponse>();
		UserInfoResponse userInfoResponse = new UserInfoResponse();
		try{

			boolean userGroupAddBol= Boolean.parseBoolean(useGroupsAD.toLowerCase());
			List<String> groups = new ArrayList<>();

			utileria.LoadCatalogoGrupo();
			UserInfoRequest responseService = externalService.getUserInfo(utileria.getToken(bearerToken));


			String email =responseService.getCorreo();
			String nombreUsuario=responseService.getNombreUsuario();
			String grupo="";

			if (userGroupAddBol==true) {

				String[] groupsArray =responseService.getGrupos().split(",");

				for (int i = 0; i < groupsArray.length; i++) {
					grupo = groupsArray[i];
					String grupoLimpio = grupo.replaceFirst("\\[", "").replaceFirst("\\]", "").trim();
					groups.add(grupoLimpio);
				}

				grupo = utileria.getCatGrupo(groups);
			}else{
				grupo = this.findByUsuario(responseService.getCuenta());
				groups.add(grupo);
			}
			if (grupo == null || grupo.isEmpty()) {
				throw  new BusinessException(" el usuario no cuenta con los permisos para esta aplicacion ");
			}

			userInfoResponse.setEmail(email);
			userInfoResponse.setUsername(nombreUsuario);
			userInfoResponse.setGrupo(grupo);
			userInfoResponse.setRol(utileria.getRol(grupo));
			response.setCode(0);
			response.setMessage("OK");
			response.setResult(userInfoResponse);

		}catch (BusinessException bs){
			log.error("Error :{} ",bs.getMessage());
			response.setCode(-1);
			response.setMessage(bs.getMessage());

		}catch (Exception e){
			e.printStackTrace();
			log.error("Error : {}",e.getMessage());
			response.setCode(-1);
			response.setMessage(e.getMessage());

		}
		return  response;
	}

}
