package com.ipartek.formacion.bibliotecas.accesodatos;

import java.util.function.Function;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DaoJpa {
	private static final EntityManagerFactory EMF = Persistence
			.createEntityManagerFactory("com.ipartek.formacion.bibliotecas.accesodatos");

	public static <T> T ejecutarJpa(Function<EntityManager, T> funcion) {
		EntityManager em = null;
		EntityTransaction t = null;

		try {
			em = EMF.createEntityManager();
			t = em.getTransaction();

			t.begin();

			var resultado = funcion.apply(em);

			t.commit();

			return resultado;
		} catch (Exception e) {
			if (t != null) {
				t.rollback();
			}

			throw new AccesoDatosException("No se ha podido hacer la operación JPA", e);
		} finally {
			if (em != null) {
				em.close();
			}
		}
	}
}
