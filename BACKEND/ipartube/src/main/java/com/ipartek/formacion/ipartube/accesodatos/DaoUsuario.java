package com.ipartek.formacion.ipartube.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.Dao;
import com.ipartek.formacion.ipartube.entidades.Usuario;

public interface DaoUsuario extends Dao<Usuario> {
	Optional<Usuario> obtenerPorEmail(String email);
	Iterable<Usuario> obtenerPorIdRol(Long idRol);
}
