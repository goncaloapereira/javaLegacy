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
 * Casos de teste para a operação de registo de pedidos do TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 5043: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5043() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5044: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5044() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5045: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5045() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5046: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5046() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5047: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5047() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5048: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5048() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5049: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5049() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5050: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5050() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5051: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5051() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5052: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5052() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5053: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5053() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5054: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5054() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5055: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5055() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5056: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5056() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5057: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5057() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5058: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5058() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5059: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5059() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5060: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5060() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5061: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5061() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5062: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5062() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5063: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5063() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5064: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5064() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5065: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5065() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5066: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5066() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5067: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5067() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5068: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5068() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5069: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5069() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5070: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5070() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5071: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5071() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5072: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5072() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5073: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5073() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5074: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5074() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5075: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5075() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5076: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5076() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5077: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5077() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5078: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5078() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5079: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5079() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5080: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5080() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5081: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5081() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5082: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5082() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5083: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5083() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5084: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5084() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5085: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5085() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5086: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5086() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5087: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5087() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5088: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5088() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5089: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5089() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5090: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5090() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5091: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5091() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5092: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5092() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(20.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5093: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5093() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5094: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5094() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5095: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5095() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5096: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5096() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5097: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5097() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5098: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5098() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5099: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5099() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5100: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5100() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5101: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5101() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5102: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5102() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(20.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5103: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5103() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5104: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5104() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5105: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5105() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5106: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5106() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5107: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5107() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5108: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5108() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5109: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5109() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5110: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5110() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5111: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5111() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5112: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5112() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(20.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5113: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5113() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5114: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5114() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5115: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5115() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5116: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5116() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5117: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5117() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5118: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5118() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5119: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5119() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5120: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5120() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5121: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5121() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(16.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5122: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5122() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(8.00D, pedido2.getValorTotal(), 0D);
		assertEquals(20.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5123: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5123() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5124: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5124() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5125: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5125() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5126: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5126() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5127: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5127() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5128: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5128() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5129: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5129() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5130: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5130() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5131: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5131() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5132: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5132() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(42.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5133: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5133() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5134: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5134() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5135: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5135() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5136: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5136() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5137: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5137() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5138: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5138() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5139: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5139() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5140: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5140() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5141: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5141() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5142: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5142() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(42.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5143: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5143() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5144: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5144() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5145: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5145() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5146: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5146() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5147: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5147() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5148: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5148() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5149: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5149() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5150: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5150() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5151: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5151() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5152: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5152() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(42.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5153: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5153() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5154: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5154() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5155: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5155() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5156: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5156() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5157: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5157() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5158: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5158() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5159: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5159() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5160: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5160() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5161: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5161() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5162: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5162() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(42.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5163: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5163() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5164: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5164() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5165: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5165() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5166: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5166() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5167: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5167() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5168: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5168() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5169: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5169() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5170: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5170() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5171: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5171() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5172: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5172() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(42.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5173: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5173() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5174: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5174() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5175: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5175() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5176: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5176() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5177: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5177() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5178: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5178() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5179: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5179() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5180: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5180() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5181: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5181() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5182: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5182() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(42.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5183: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5183() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5184: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5184() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5185: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5185() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5186: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5186() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5187: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5187() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5188: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5188() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5189: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5189() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5190: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5190() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5191: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5191() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5192: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5192() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(42.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5193: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5193() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5194: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5194() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5195: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5195() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5196: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5196() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5197: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5197() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5198: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5198() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5199: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5199() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5200: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5200() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5201: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5201() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(34.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5202: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5202() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido2.getValorReducao(), 0D);
		assertEquals(17.00D, pedido2.getValorTotal(), 0D);
		assertEquals(42.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5203: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5203() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(32.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5204: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5204() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(32.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5205: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5205() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(32.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5206: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5206() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(32.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5207: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5207() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(32.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5208: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5208() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(32.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5209: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5209() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5210: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5210() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5211: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5211() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5212: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5212() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(63.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5213: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5213() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5214: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5214() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5215: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5215() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5216: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5216() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5217: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5217() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5218: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5218() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5219: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5219() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5220: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5220() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5221: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5221() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5222: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5222() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(63.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5223: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5223() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5224: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5224() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5225: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5225() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5226: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5226() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5227: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5227() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5228: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5228() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5229: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5229() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5230: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5230() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5231: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5231() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5232: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5232() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(63.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5233: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5233() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(32.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5234: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5234() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(32.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5235: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5235() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(32.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5236: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5236() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(32.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5237: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5237() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(32.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5238: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5238() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(32.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5239: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5239() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5240: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5240() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5241: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5241() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(50.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5242: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5242() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(24.00D, pedido2.getValorTotal(), 0D);
		assertEquals(63.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5243: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5243() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5244: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5244() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5245: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5245() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5246: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5246() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5247: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5247() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5248: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5248() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5249: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5249() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5250: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5250() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5251: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5251() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5252: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5252() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(133.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5253: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5253() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5254: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5254() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5255: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5255() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5256: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5256() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5257: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5257() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5258: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5258() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5259: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5259() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5260: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5260() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5261: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5261() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5262: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5262() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(133.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5263: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5263() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5264: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5264() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5265: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5265() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5266: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5266() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5267: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5267() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5268: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5268() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5269: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5269() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5270: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5270() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5271: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5271() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5272: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5272() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(133.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5273: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5273() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5274: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5274() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5275: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5275() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5276: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5276() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5277: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5277() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5278: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5278() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5279: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5279() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5280: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5280() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5281: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5281() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5282: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5282() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(133.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5283: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5283() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5284: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5284() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5285: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5285() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5286: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5286() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5287: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5287() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5288: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5288() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5289: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5289() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5290: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5290() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5291: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5291() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5292: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5292() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(133.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5293: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5293() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5294: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5294() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5295: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5295() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5296: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5296() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5297: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5297() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5298: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5298() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5299: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5299() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5300: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5300() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5301: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5301() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5302: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5302() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(133.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5303: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5303() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5304: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5304() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5305: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5305() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5306: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5306() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5307: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5307() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5308: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5308() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5309: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5309() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5310: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5310() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5311: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5311() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5312: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5312() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(133.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5313: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5313() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5314: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5314() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5315: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5315() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5316: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5316() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5317: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5317() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5318: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5318() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(68.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5319: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5319() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5320: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5320() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5321: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5321() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(106.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 5322: TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5322() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-9.00D, pedido2.getValorReducao(), 0D);
		assertEquals(51.00D, pedido2.getValorTotal(), 0D);
		assertEquals(133.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
}