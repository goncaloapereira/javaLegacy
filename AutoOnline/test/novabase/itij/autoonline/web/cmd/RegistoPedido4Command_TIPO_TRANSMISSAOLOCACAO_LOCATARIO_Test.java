/*
 * Copyright (c) 2012, Instituto das Tecnologias de Informação na Justiça. All rights reserved.
 * ITIJ PROPRIETARY/CONFIDENTIAL. Use is subject to license terms. 
 */

package novabase.itij.autoonline.web.cmd;

import static org.junit.Assert.assertEquals;
import novabase.itij.autoonline.Utils;
import org.junit.Test;

import application.properties.Constants;

/**
 * Casos de teste para a operação de registo de pedidos do TIPO_TRANSMISSAOLOCACAO_LOCATARIO.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_TRANSMISSAOLOCACAO_LOCATARIO_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 3083: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3083() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3084: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3084() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3085: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3085() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3086: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3086() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3087: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3087() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3088: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3088() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3089: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3089() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3090: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3090() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3091: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3091() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3092: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3092() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3093: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3093() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3094: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3094() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3095: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3095() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3096: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3096() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3097: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3097() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3098: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3098() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3099: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3099() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3100: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3100() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3101: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3101() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3102: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3102() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3103: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3103() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3104: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3104() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3105: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3105() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3106: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3106() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3107: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3107() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3108: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3108() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3109: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3109() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3110: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3110() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3111: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3111() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3112: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3112() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3113: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3113() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3114: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3114() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3115: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3115() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3116: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3116() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3117: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3117() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3118: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3118() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3119: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3119() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3120: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3120() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3121: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3121() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3122: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3122() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3123: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3123() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3124: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3124() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3125: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3125() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3126: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3126() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3127: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3127() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3128: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3128() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3129: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3129() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3130: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3130() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3131: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3131() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3132: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3132() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3133: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3133() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3134: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3134() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3135: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3135() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3136: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3136() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3137: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3137() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3138: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3138() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3139: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3139() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3140: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3140() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3141: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3141() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3142: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3142() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3143: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3143() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3144: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3144() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3145: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3145() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3146: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3146() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3147: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3147() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3148: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3148() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3149: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3149() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3150: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3150() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3151: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3151() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3152: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3152() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3153: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3153() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3154: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3154() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3155: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3155() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3156: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3156() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3157: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3157() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3158: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3158() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3159: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3159() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3160: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3160() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3161: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3161() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3162: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3162() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3163: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3163() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3164: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3164() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3165: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3165() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3166: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3166() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3167: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3167() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3168: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3168() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3169: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3169() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3170: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3170() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3171: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3171() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3172: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3172() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3173: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3173() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3174: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3174() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3175: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3175() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3176: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3176() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3177: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3177() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3178: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3178() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3179: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3179() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3180: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3180() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3181: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3181() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3182: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3182() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3183: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3183() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3184: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3184() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3185: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3185() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3186: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3186() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3187: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3187() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3188: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3188() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3189: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3189() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3190: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3190() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3191: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3191() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3192: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3192() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3193: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3193() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3194: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3194() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3195: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3195() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3196: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3196() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3197: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3197() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3198: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3198() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3199: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3199() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3200: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3200() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3201: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3201() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3202: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3202() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3203: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3203() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3204: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3204() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3205: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3205() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3206: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3206() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3207: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3207() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3208: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3208() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3209: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3209() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3210: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3210() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3211: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3211() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3212: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3212() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3213: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3213() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3214: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3214() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3215: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3215() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3216: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3216() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3217: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3217() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3218: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3218() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3219: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3219() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3220: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3220() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3221: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3221() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3222: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3222() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3223: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3223() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3224: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3224() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3225: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3225() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3226: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3226() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3227: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3227() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3228: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3228() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3229: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3229() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3230: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3230() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3231: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3231() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3232: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3232() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3233: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3233() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3234: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3234() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3235: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3235() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3236: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3236() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3237: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3237() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3238: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3238() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3239: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3239() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3240: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3240() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3241: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3241() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3242: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3242() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3243: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3243() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3244: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3244() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3245: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3245() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3246: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3246() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3247: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3247() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3248: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3248() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3249: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3249() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3250: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3250() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3251: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3251() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3252: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3252() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(12.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(36.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3253: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3253() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3254: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3254() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3255: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3255() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3256: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3256() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3257: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3257() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3258: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3258() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3259: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3259() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3260: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3260() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3261: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3261() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3262: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3262() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(12.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(36.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3263: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3263() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3264: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3264() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3265: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3265() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3266: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3266() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3267: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3267() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3268: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3268() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3269: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3269() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3270: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3270() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3271: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3271() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3272: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3272() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(12.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(36.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3273: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3273() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3274: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3274() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3275: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3275() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3276: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3276() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3277: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3277() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3278: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3278() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3279: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3279() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3280: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3280() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3281: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3281() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(24.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3282: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3282() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(24.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(12.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(36.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3283: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3283() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3284: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3284() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3285: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3285() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3286: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3286() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3287: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3287() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3288: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3288() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3289: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3289() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3290: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3290() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3291: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3291() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3292: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3292() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(30.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido.getValorReducao(), 0D);
		assertEquals(76.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3293: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3293() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3294: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3294() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3295: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3295() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3296: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3296() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3297: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3297() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3298: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3298() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3299: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3299() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3300: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3300() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3301: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3301() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3302: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3302() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(30.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido.getValorReducao(), 0D);
		assertEquals(76.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3303: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3303() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3304: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3304() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3305: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3305() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3306: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3306() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3307: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3307() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3308: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3308() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3309: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3309() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3310: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3310() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3311: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3311() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3312: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3312() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(30.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido.getValorReducao(), 0D);
		assertEquals(76.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3313: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3313() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3314: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3314() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3315: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3315() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3316: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3316() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3317: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3317() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3318: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3318() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3319: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3319() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3320: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3320() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3321: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3321() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3322: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3322() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(30.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido.getValorReducao(), 0D);
		assertEquals(76.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3323: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3323() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3324: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3324() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3325: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3325() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3326: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3326() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3327: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3327() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3328: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3328() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3329: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3329() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3330: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3330() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3331: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3331() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3332: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3332() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(30.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido.getValorReducao(), 0D);
		assertEquals(76.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3333: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3333() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3334: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3334() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3335: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3335() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3336: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3336() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3337: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3337() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3338: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3338() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3339: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3339() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3340: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3340() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3341: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3341() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3342: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3342() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(30.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido.getValorReducao(), 0D);
		assertEquals(76.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3343: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3343() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3344: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3344() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3345: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3345() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3346: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3346() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3347: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3347() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3348: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3348() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3349: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3349() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3350: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3350() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3351: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3351() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3352: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3352() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(30.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido.getValorReducao(), 0D);
		assertEquals(76.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3353: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3353() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3354: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3354() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3355: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3355() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3356: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3356() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3357: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3357() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3358: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3358() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3359: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3359() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3360: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3360() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3361: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3361() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido.getValorReducao(), 0D);
		assertEquals(51.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3362: TIPO_TRANSMISSAOLOCACAO_LOCATARIO
	 * Acto1 RTLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3362() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, validacoes);
		prepare(pedido).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(30.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido.getValorReducao(), 0D);
		assertEquals(76.50D, pedido.getValorTotal(), 0D);
	}
	
}