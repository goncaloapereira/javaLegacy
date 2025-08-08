/*
 * Copyright (c) 2012, Instituto das Tecnologias de Informação na Justiça. All rights reserved.
 * ITIJ PROPRIETARY/CONFIDENTIAL. Use is subject to license terms. 
 */
package novabase.itij.autoonline;

import java.util.Arrays;
import java.util.Enumeration;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * @author henrique.s.fernandes
 */
public class LoggerUtil {
	
	/**
	 * @param request
	 * @return The actual request and session data string representation.
	 */
	public static String getRequestAndSessionData(HttpServletRequest request) {
		return String.format("[Request: %s][Session: %s]",
				getRequestData(request), getSessionData(request.getSession()));
	}
	
	/**
	 * @param request
	 * @return The representation of the current request parameter names and
	 *         values
	 */
	public static String getRequestData(HttpServletRequest request) {
		StringBuilder str = new StringBuilder();
		@SuppressWarnings("rawtypes")
		Enumeration parameterNames = request.getParameterNames();
		while (parameterNames.hasMoreElements()) {
			String parameterName = (String) parameterNames.nextElement();
			Object parameter = request.getParameter(parameterName);
			str.append(String.format("%s=%s, ", parameterName,
					getValueString(parameter)));
		}
		str.delete(str.length()-2, str.length());
		return str.toString();
	}

	/**
	 * @param session
	 * @return The representation of the current session attribute names and
	 *         values.
	 */
	public static String getSessionData(HttpSession session) {
		StringBuilder str = new StringBuilder();
		@SuppressWarnings("rawtypes")
		Enumeration attributeNames = session.getAttributeNames();
		while (attributeNames.hasMoreElements()) {
			String attributeName = (String) attributeNames.nextElement();
			Object attribute = session.getAttribute(attributeName);
			str.append(String.format("%s=%s, ", attributeName,
					getValueString(attribute)));
		}
		str.delete(str.length()-2, str.length());
		return str.toString();
	}

	private static String getValueString(Object value) {
		return value == null ? "null" : value.getClass().isArray() ? Arrays
				.deepToString((Object[]) value) : value.toString();
	}
}
