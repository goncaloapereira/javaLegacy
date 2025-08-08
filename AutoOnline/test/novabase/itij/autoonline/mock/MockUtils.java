/*
 * Copyright (c) 2012, Instituto das Tecnologias de Informação na Justiça. All rights reserved.
 * ITIJ PROPRIETARY/CONFIDENTIAL. Use is subject to license terms. 
 */

package novabase.itij.autoonline.mock;

import mockit.Mock;
//import mockit.MockClass; Deprecated
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.data.VoPedidosRegisto;

/**
 * MockUtils
 * 
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
//@MockClass(realClass = Utils.class, stubs = "<clinit>")
public class MockUtils {
	
	/**
	 * Mock da chamada ao webservice. Os parâmentros de entrada permanecem inalterados.
	 * @param pedido
	 * @param codigoActo
	 * @param revendedor
	 * @param transitorio
	 * @return String vazia - representa o caso de sucesso.
	 */
	@Mock
	public static String validaMatriculaObtemImposto(VoPedidosRegisto pedido, String codigoActo, String revendedor, boolean transitorio) {
		return "";
	}
	
}
