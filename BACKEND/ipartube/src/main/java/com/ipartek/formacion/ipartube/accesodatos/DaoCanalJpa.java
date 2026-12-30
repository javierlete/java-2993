package com.ipartek.formacion.ipartube.accesodatos;

import com.ipartek.formacion.bibliotecas.accesodatos.DaoJpa;
import com.ipartek.formacion.ipartube.entidades.Canal;

public class DaoCanalJpa extends DaoJpa<Canal> implements DaoCanal {
	public DaoCanalJpa() {
		super(Canal.class);
	}
}
