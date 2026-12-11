package com.ipartek.formacion.amazonia.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.amazonia.modelos.Usuario;
import com.ipartek.formacion.bibliotecas.accesodatos.Dao;

public interface DaoUsuario extends Dao<Usuario> {
	Optional<Usuario> obtenerPorEmail(String email);
}
