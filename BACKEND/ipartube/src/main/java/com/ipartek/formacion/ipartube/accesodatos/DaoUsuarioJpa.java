package com.ipartek.formacion.ipartube.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.DaoJpa;
import com.ipartek.formacion.ipartube.entidades.Usuario;

public class DaoUsuarioJpa extends DaoJpa<Usuario> implements DaoUsuario {

	public DaoUsuarioJpa() {
		super(Usuario.class);
	}

	@Override
	public Optional<Usuario> obtenerPorEmail(String email) {
		return DaoJpa.ejecutarJpa(em -> Optional.ofNullable(
				em.createQuery("from Usuario u where u.email = :email", Usuario.class)
						.setParameter("email", email).getSingleResultOrNull()));
	}

	@Override
	public Iterable<Usuario> obtenerPorIdRol(Long idRol) {
		return DaoJpa.ejecutarJpa(
				em -> em.createQuery("from Usuario u where u.rol.id = :id", Usuario.class)
						.setParameter("id", idRol).getResultList());
	}

}
