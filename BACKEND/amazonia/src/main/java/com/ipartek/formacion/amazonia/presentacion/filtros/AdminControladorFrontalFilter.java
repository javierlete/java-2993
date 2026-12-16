package com.ipartek.formacion.amazonia.presentacion.filtros;

import java.io.IOException;

import com.ipartek.formacion.amazonia.modelos.Usuario;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/cf/admin/*")
public class AdminControladorFrontalFilter extends HttpFilter implements Filter {

	private static final long serialVersionUID = -7556569977529234377L;

	@Override
	protected void doFilter(HttpServletRequest request, HttpServletResponse response,
			FilterChain chain) throws IOException, ServletException {
		HttpSession session = request.getSession();
		Usuario usuario = (Usuario) session.getAttribute("usuario");

		if (usuario == null) {
			response.sendRedirect(request.getContextPath() + "/cf/login");
			return;
		}
		
		chain.doFilter(request, response);
	}
}
