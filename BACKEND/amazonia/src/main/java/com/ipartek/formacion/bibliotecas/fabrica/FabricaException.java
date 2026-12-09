package com.ipartek.formacion.bibliotecas.fabrica;

public class FabricaException extends RuntimeException {
	private static final long serialVersionUID = 8748367345788055654L;

	public FabricaException() {
		super();
	}

	public FabricaException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

	public FabricaException(String message, Throwable cause) {
		super(message, cause);
	}

	public FabricaException(String message) {
		super(message);
	}

	public FabricaException(Throwable cause) {
		super(cause);
	}

}
