package novabase.itij.autoonline.web;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

import org.displaytag.filter.ResponseOverrideFilter;

public class CharsetOverrideFilter extends ResponseOverrideFilter {

	@Override
	public void doFilter(ServletRequest servletRequest,
			ServletResponse servletResponse, FilterChain filterChain)
			throws IOException, ServletException {
		
		servletResponse.setCharacterEncoding("UTF-8"); 
		servletRequest.setCharacterEncoding("UTF-8");
		
		super.doFilter(servletRequest, servletResponse, filterChain);
	}

}
