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
 * Casos de teste para a operação de registo de pedidos do TIPO_COMPRAVENDA_RESERVA.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_COMPRAVENDA_RESERVA_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 283: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase283() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 284: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase284() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 285: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase285() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 286: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase286() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 287: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase287() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 288: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase288() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 289: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase289() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 290: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase290() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 291: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase291() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 292: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase292() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 293: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase293() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 294: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase294() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 295: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase295() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 296: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase296() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 297: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase297() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 298: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase298() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 299: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase299() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 300: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase300() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 301: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase301() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 302: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase302() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 303: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase303() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 304: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase304() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 305: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase305() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 306: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase306() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 307: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase307() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 308: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase308() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 309: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase309() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 310: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase310() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 311: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase311() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 312: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase312() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 313: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase313() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 314: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase314() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 315: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase315() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 316: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase316() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 317: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase317() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 318: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase318() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 319: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase319() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 320: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase320() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 321: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase321() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 322: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase322() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
	 * Caso de teste 323: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase323() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 324: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase324() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 325: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase325() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 326: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase326() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 327: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase327() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 328: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase328() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 329: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase329() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 330: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase330() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 331: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase331() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 332: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase332() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(2.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(6.00D, pedido2.getValorTotal(), 0D);
		assertEquals(18.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 333: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase333() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 334: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase334() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 335: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase335() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 336: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase336() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 337: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase337() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 338: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase338() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 339: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase339() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 340: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase340() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 341: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase341() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 342: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase342() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(2.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(6.00D, pedido2.getValorTotal(), 0D);
		assertEquals(18.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 343: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase343() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 344: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase344() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 345: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase345() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 346: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase346() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 347: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase347() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 348: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase348() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 349: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase349() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 350: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase350() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 351: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase351() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 352: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase352() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(2.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(6.00D, pedido2.getValorTotal(), 0D);
		assertEquals(18.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 353: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase353() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 354: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase354() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 355: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase355() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 356: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase356() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 357: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase357() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 358: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase358() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 359: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase359() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 360: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase360() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 361: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase361() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 362: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase362() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(2.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(6.00D, pedido2.getValorTotal(), 0D);
		assertEquals(18.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 363: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase363() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 364: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase364() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 365: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase365() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 366: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase366() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 367: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase367() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 368: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase368() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 369: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase369() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 370: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase370() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 371: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase371() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 372: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase372() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(5.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-2.30D, pedido2.getValorReducao(), 0D);
		assertEquals(12.70D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 373: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase373() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 374: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase374() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 375: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase375() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 376: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase376() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 377: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase377() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 378: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase378() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 379: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase379() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 380: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase380() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 381: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase381() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 382: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase382() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(5.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-2.30D, pedido2.getValorReducao(), 0D);
		assertEquals(12.70D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 383: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase383() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 384: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase384() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 385: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase385() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 386: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase386() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 387: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase387() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 388: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase388() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 389: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase389() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 390: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase390() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 391: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase391() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 392: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase392() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(5.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-2.30D, pedido2.getValorReducao(), 0D);
		assertEquals(12.70D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 393: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase393() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 394: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase394() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 395: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase395() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 396: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase396() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 397: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase397() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 398: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase398() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 399: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase399() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 400: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase400() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 401: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase401() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 402: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase402() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(5.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-2.30D, pedido2.getValorReducao(), 0D);
		assertEquals(12.70D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 403: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase403() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 404: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase404() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 405: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase405() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 406: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase406() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 407: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase407() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 408: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase408() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 409: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase409() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 410: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase410() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 411: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase411() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 412: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase412() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(5.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-2.30D, pedido2.getValorReducao(), 0D);
		assertEquals(12.70D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 413: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase413() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 414: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase414() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 415: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase415() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 416: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase416() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 417: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase417() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 418: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase418() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 419: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase419() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 420: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase420() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 421: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase421() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 422: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase422() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(5.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-2.30D, pedido2.getValorReducao(), 0D);
		assertEquals(12.70D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 423: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase423() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 424: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase424() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 425: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase425() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 426: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase426() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 427: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase427() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 428: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase428() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 429: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase429() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 430: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase430() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 431: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase431() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 432: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase432() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(5.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-2.30D, pedido2.getValorReducao(), 0D);
		assertEquals(12.70D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 433: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase433() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 434: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase434() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 435: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase435() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 436: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase436() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 437: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase437() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 438: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase438() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 439: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase439() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 440: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase440() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 441: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase441() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 442: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase442() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(5.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-2.30D, pedido2.getValorReducao(), 0D);
		assertEquals(12.70D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 443: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase443() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 444: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase444() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 445: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase445() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 446: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase446() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 447: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase447() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 448: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase448() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 449: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase449() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 450: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase450() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 451: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase451() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 452: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase452() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
		assertEquals(6.50D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(19.50D, pedido2.getValorTotal(), 0D);
		assertEquals(58.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 453: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase453() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 454: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase454() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 455: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase455() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 456: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase456() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 457: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase457() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 458: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase458() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 459: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase459() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 460: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase460() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 461: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase461() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 462: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase462() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
		assertEquals(6.50D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(19.50D, pedido2.getValorTotal(), 0D);
		assertEquals(58.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 463: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase463() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 464: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase464() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 465: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase465() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 466: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase466() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 467: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase467() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 468: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase468() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 469: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase469() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 470: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase470() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 471: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase471() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 472: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase472() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
		assertEquals(6.50D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(19.50D, pedido2.getValorTotal(), 0D);
		assertEquals(58.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 473: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase473() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 474: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase474() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 475: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase475() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(4.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 476: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase476() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 477: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase477() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 478: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase478() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 479: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase479() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 480: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase480() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 481: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase481() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(13.00D, pedido2.getValorTotal(), 0D);
		assertEquals(39.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 482: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase482() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
		assertEquals(6.50D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(19.50D, pedido2.getValorTotal(), 0D);
		assertEquals(58.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 483: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase483() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 484: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase484() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 485: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase485() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 486: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase486() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 487: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase487() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 488: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase488() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 489: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase489() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 490: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase490() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 491: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase491() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 492: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase492() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(16.30D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-7.30D, pedido2.getValorReducao(), 0D);
		assertEquals(41.50D, pedido2.getValorTotal(), 0D);
		assertEquals(124.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 493: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase493() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 494: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase494() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 495: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase495() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 496: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase496() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 497: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase497() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 498: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase498() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 499: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase499() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 500: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase500() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 501: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase501() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 502: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase502() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(16.30D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-7.30D, pedido2.getValorReducao(), 0D);
		assertEquals(41.50D, pedido2.getValorTotal(), 0D);
		assertEquals(124.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 503: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase503() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 504: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase504() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 505: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase505() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 506: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase506() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 507: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase507() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 508: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase508() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 509: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase509() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 510: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase510() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 511: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase511() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 512: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase512() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(16.30D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-7.30D, pedido2.getValorReducao(), 0D);
		assertEquals(41.50D, pedido2.getValorTotal(), 0D);
		assertEquals(124.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 513: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase513() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 514: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase514() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 515: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase515() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 516: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase516() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 517: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase517() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 518: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase518() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 519: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase519() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 520: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase520() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 521: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase521() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 522: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase522() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(16.30D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-7.30D, pedido2.getValorReducao(), 0D);
		assertEquals(41.50D, pedido2.getValorTotal(), 0D);
		assertEquals(124.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 523: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase523() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 524: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase524() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 525: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase525() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 526: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase526() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 527: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase527() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 528: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase528() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 529: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase529() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 530: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase530() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 531: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase531() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 532: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase532() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(16.30D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-7.30D, pedido2.getValorReducao(), 0D);
		assertEquals(41.50D, pedido2.getValorTotal(), 0D);
		assertEquals(124.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 533: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase533() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 534: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase534() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 535: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase535() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 536: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase536() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 537: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase537() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 538: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase538() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 539: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase539() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 540: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase540() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 541: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase541() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 542: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase542() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(16.30D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-7.30D, pedido2.getValorReducao(), 0D);
		assertEquals(41.50D, pedido2.getValorTotal(), 0D);
		assertEquals(124.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 543: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase543() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 544: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase544() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 545: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase545() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 546: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase546() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 547: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase547() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 548: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase548() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 549: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase549() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 550: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase550() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 551: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase551() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 552: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase552() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(16.30D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-7.30D, pedido2.getValorReducao(), 0D);
		assertEquals(41.50D, pedido2.getValorTotal(), 0D);
		assertEquals(124.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 553: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase553() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 554: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase554() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 555: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase555() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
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
		assertEquals(-1.50D, pedido2.getValorReducao(), 0D);
		assertEquals(8.50D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 556: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase556() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 557: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase557() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 558: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase558() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 559: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase559() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 560: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase560() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 561: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase561() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.90D, pedido2.getValorReducao(), 0D);
		assertEquals(27.60D, pedido2.getValorTotal(), 0D);
		assertEquals(82.80D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 562: TIPO_COMPRAVENDA_RESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase562() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_RESERVA, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(16.30D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-7.30D, pedido2.getValorReducao(), 0D);
		assertEquals(41.50D, pedido2.getValorTotal(), 0D);
		assertEquals(124.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
}