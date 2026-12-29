package com.ipartek.formacion.ipartube.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.DaoJpa;
import com.ipartek.formacion.ipartube.entidades.Usuario;

public class DaoUsuarioJpa implements DaoUsuario {

	@Override
	public Iterable<Usuario> obtenerTodos() {
		return DaoJpa.ejecutarJpa(
				em -> em.createQuery("from Usuario", Usuario.class).getResultList());
	}

	@Override
	public Optional<Usuario> obtenerPorId(Long id) {
		return DaoJpa.ejecutarJpa(em -> Optional.ofNullable(em.find(Usuario.class, id)));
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

	@Override
	public Usuario insertar(Usuario usuario) {
		return DaoJpa.ejecutarJpa(em -> {
			em.persist(usuario);
			return usuario;
		});
	}

	@Override
	public Usuario modificar(Usuario usuario) {
		return DaoJpa.ejecutarJpa(em -> {
			em.merge(usuario);
			return usuario;
		});
	}

	@Override
	public void borrar(Long id) {
		DaoJpa.ejecutarJpa(em -> {
			em.remove(em.find(Usuario.class, id));
			return null;
		});
	}

}
