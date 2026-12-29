package com.ipartek.formacion.ipartube.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.DaoJpa;
import com.ipartek.formacion.ipartube.entidades.Rol;

public class DaoRolJpa implements DaoRol {
	@Override
	public Iterable<Rol> obtenerTodos() {
		return DaoJpa.ejecutarJpa(em -> em.createQuery("from Rol", Rol.class).getResultList());
	}

	@Override
	public Optional<Rol> obtenerPorId(Long id) {
		return DaoJpa.ejecutarJpa(em -> {
			var rol = Optional.ofNullable(em.find(Rol.class, id));
			
			rol.ifPresent(r -> r.getUsuarios().size());
			
			return rol;
		});
	}

	@Override
	public Rol insertar(Rol rol) {
		return DaoJpa.ejecutarJpa(em -> {
			em.persist(rol);
			return rol;
		});
	}

	@Override
	public Rol modificar(Rol rol) {
		return DaoJpa.ejecutarJpa(em -> {
			em.merge(rol);
			return rol;
		});
	}

	@Override
	public void borrar(Long id) {
		DaoJpa.ejecutarJpa(em -> {
			em.remove(em.find(Rol.class, id));
			return null;
		});
	}

}
