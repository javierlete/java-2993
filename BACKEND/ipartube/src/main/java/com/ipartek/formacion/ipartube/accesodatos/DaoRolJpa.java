package com.ipartek.formacion.ipartube.accesodatos;

import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.AccesoDatosException;
import com.ipartek.formacion.ipartube.entidades.Rol;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DaoRolJpa implements DaoRol {
	private static final EntityManagerFactory EMF = Persistence
			.createEntityManagerFactory("com.ipartek.formacion.ipartube.entidades");

	@Override
	public Iterable<Rol> obtenerTodos() {
		EntityManager em = null;
		EntityTransaction t = null;

		try {
			em = EMF.createEntityManager();
			t = em.getTransaction();

			t.begin();

			var roles = em.createQuery("from Rol", Rol.class).getResultList();

			t.commit();

			return roles;
		} catch (Exception e) {
			if (t != null) {
				t.rollback();
			}
			
			throw new AccesoDatosException("No se ha podido hacer la operación JPA");
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

	@Override
	public Optional<Rol> obtenerPorId(Long id) {
		EntityManager em = null;
		EntityTransaction t = null;

		try {
			em = EMF.createEntityManager();
			t = em.getTransaction();

			t.begin();

			var rol = em.find(Rol.class, id);

			t.commit();

			return Optional.ofNullable(rol);
		} catch (Exception e) {
			if (t != null) {
				t.rollback();
			}
			
			throw new AccesoDatosException("No se ha podido hacer la operación JPA");
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

	@Override
	public Rol insertar(Rol rol) {
		EntityManager em = null;
		EntityTransaction t = null;

		try {
			em = EMF.createEntityManager();
			t = em.getTransaction();

			t.begin();

			em.persist(rol);

			t.commit();
			
			return rol;
		} catch (Exception e) {
			if (t != null) {
				t.rollback();
			}
			
			throw new AccesoDatosException("No se ha podido hacer la operación JPA");
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

	@Override
	public Rol modificar(Rol rol) {
		EntityManager em = null;
		EntityTransaction t = null;

		try {
			em = EMF.createEntityManager();
			t = em.getTransaction();

			t.begin();

			em.merge(rol);

			t.commit();

			return rol;
		} catch (Exception e) {
			if (t != null) {
				t.rollback();
			}
			
			throw new AccesoDatosException("No se ha podido hacer la operación JPA");
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

	@Override
	public void borrar(Long id) {
		EntityManager em = null;
		EntityTransaction t = null;

		try {
			em = EMF.createEntityManager();
			t = em.getTransaction();

			t.begin();

			em.remove(em.find(Rol.class, id));

			t.commit();
		} catch (Exception e) {
			if (t != null) {
				t.rollback();
			}
			
			throw new AccesoDatosException("No se ha podido hacer la operación JPA");
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}

}
