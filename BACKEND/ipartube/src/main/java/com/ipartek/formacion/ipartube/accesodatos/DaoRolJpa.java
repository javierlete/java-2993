package com.ipartek.formacion.ipartube.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.DaoJpa;
import com.ipartek.formacion.ipartube.entidades.Rol;

public class DaoRolJpa extends DaoJpa<Rol> implements DaoRol {
	public DaoRolJpa() {
		super(Rol.class);
	}

	@Override
	public Optional<Rol> obtenerPorId(Long id) {
		return DaoJpa.ejecutarJpa(em -> {
			var rol = Optional.ofNullable(em.find(Rol.class, id));
			
			rol.ifPresent(r -> r.getUsuarios().size());
			
			return rol;
		});
	}

}
