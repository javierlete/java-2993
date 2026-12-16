package com.ipartek.formacion.amazonia.modelos;

import java.util.Objects;
import java.util.Optional;

import com.ipartek.formacion.bibliotecas.accesodatos.Identificable;

public class Usuario implements Identificable<Long> {
	private Long id;
	private String email;
	private String password;
	
	private Optional<Cliente> cliente = Optional.empty();

	public Usuario(Long id, String email, String password, Optional<Cliente> cliente) {
		super();
		this.id = id;
		this.email = email;
		this.password = password;
		this.cliente = cliente;
	}
	
	public Usuario(Long id, String email, String password) {
		this(id, email, password, Optional.empty());
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Optional<Cliente> getCliente() {
		return cliente;
	}

	public void setCliente(Optional<Cliente> cliente) {
		this.cliente = cliente;
	}

	@Override
	public int hashCode() {
		return Objects.hash(cliente, email, id, password);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Usuario other = (Usuario) obj;
		return Objects.equals(cliente, other.cliente) && Objects.equals(email, other.email)
				&& Objects.equals(id, other.id) && Objects.equals(password, other.password);
	}

	@Override
	public String toString() {
		return String.format("Usuario [id=%s, email=%s, password=%s, cliente=%s]", id, email,
				password, cliente);
	}

	
}
