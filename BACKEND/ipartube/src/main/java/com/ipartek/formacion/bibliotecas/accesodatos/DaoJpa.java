package com.ipartek.formacion.bibliotecas.accesodatos;

import java.util.Optional;
import java.util.function.Function;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DaoJpa<T> implements Dao<T> {
	private static final EntityManagerFactory EMF = Persistence
			.createEntityManagerFactory("com.ipartek.formacion.bibliotecas.accesodatos");

	private final Class<T> tipo;
	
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
	
	@Override
	public Iterable<T> obtenerTodos() {
		return DaoJpa.ejecutarJpa(
				em -> em.createQuery("from " + tipo.getSimpleName(), tipo).getResultList());
	}

	@Override
	public Optional<T> obtenerPorId(Long id) {
		return DaoJpa.ejecutarJpa(em -> Optional.ofNullable(em.find(tipo, id)));
	}

	@Override
	public T insertar(T objeto) {
		return DaoJpa.ejecutarJpa(em -> {
			em.persist(objeto);
			return objeto;
		});
	}

	@Override
	public T modificar(T objeto) {
		return DaoJpa.ejecutarJpa(em -> {
			em.merge(objeto);
			return objeto;
		});
	}

	@Override
	public void borrar(Long id) {
		DaoJpa.ejecutarJpa(em -> {
			em.remove(em.find(tipo, id));
			return null;
		});
	}

}
