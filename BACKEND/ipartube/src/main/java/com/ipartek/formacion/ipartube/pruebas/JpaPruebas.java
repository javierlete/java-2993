package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.ipartube.entidades.Rol;

import jakarta.persistence.Persistence;

public class JpaPruebas {
	public static void main(String[] args) {
		var entityManagerFactory = Persistence.createEntityManagerFactory("com.ipartek.formacion.ipartube.entidades");
		var entityManager = entityManagerFactory.createEntityManager();
		
		var transaction = entityManager.getTransaction();
		
		transaction.begin();

		
		var admin = Rol.builder().nombre("ADMINISTRADOR")
				.descripcion("Administradores de IparTube").build();
		
		var usuarios = Rol.builder().nombre("USUARIOS").build();
		
		entityManager.persist(admin);
		entityManager.persist(usuarios);
		
		var roles = entityManager.createQuery("from Rol").getResultList();
		
		for(var rol: roles) {
			System.out.println(rol);
		}
		
		transaction.commit();
		
		entityManager.close();
		
		entityManagerFactory.close();
	}
}
