package com.ipartek.formacion.ipartube.pruebas;

import com.ipartek.formacion.ipartube.entidades.Rol;

import jakarta.validation.Validation;

public class ValidationPruebas {
	public static void main(String[] args) {
		var validatorFactory = Validation.buildDefaultValidatorFactory();
		var validator = validatorFactory.getValidator();

		var rol = Rol.builder().build();

		var constraintViolations = validator.validate(rol);

		System.out.println(constraintViolations);

		for (var constraintViolation : constraintViolations) {
			System.out.printf("%s: %s\n", constraintViolation.getPropertyPath(),
					constraintViolation.getMessage());
		}
	}
}
