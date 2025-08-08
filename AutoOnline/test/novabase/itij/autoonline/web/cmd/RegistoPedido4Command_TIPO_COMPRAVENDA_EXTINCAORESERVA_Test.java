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
 * Casos de teste para a operação de registo de pedidos do TIPO_COMPRAVENDA_EXTINCAORESERVA.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_COMPRAVENDA_EXTINCAORESERVA_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 1683: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1683() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1684: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1684() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1685: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1685() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1686: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1686() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1687: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1687() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1688: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1688() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1689: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1689() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1690: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1690() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1691: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1691() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1692: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1692() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1693: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1693() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1694: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1694() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1695: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1695() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1696: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1696() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1697: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1697() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1698: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1698() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1699: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1699() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1700: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1700() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1701: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1701() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1702: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1702() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1703: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1703() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1704: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1704() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1705: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1705() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1706: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1706() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1707: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1707() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1708: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1708() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1709: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1709() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1710: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1710() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1711: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1711() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1712: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1712() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1713: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1713() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1714: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1714() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1715: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1715() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1716: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1716() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1717: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1717() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1718: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1718() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1719: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1719() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1720: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1720() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1721: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1721() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1722: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1722() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1723: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1723() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1724: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1724() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1725: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1725() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1726: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1726() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1727: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1727() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1728: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1728() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1729: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1729() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1730: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1730() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1731: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1731() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1732: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1732() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1733: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1733() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1734: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1734() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1735: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1735() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1736: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1736() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1737: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1737() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1738: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1738() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1739: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1739() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1740: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1740() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1741: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1741() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1742: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1742() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1743: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1743() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1744: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1744() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1745: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1745() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1746: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1746() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1747: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1747() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1748: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1748() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1749: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1749() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1750: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1750() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1751: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1751() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1752: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1752() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1753: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1753() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1754: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1754() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1755: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1755() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1756: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1756() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1757: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1757() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1758: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1758() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1759: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1759() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1760: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1760() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1761: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1761() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1762: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1762() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1763: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1763() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1764: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1764() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1765: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1765() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1766: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1766() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1767: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1767() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1768: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1768() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1769: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1769() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1770: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1770() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1771: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1771() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1772: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1772() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1773: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1773() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1774: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1774() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1775: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1775() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1776: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1776() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1777: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1777() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1778: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1778() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1779: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1779() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1780: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1780() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1781: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1781() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1782: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1782() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1783: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1783() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1784: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1784() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1785: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1785() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1786: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1786() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1787: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1787() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1788: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1788() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1789: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1789() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1790: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1790() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1791: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1791() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1792: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1792() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1793: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1793() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1794: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1794() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1795: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1795() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1796: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1796() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1797: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1797() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1798: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1798() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1799: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1799() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1800: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1800() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1801: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1801() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1802: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1802() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1803: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1803() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1804: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1804() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1805: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1805() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1806: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1806() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1807: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1807() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1808: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1808() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1809: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1809() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1810: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1810() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1811: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1811() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1812: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1812() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1813: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1813() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1814: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1814() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1815: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1815() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1816: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1816() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1817: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1817() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1818: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1818() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1819: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1819() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1820: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1820() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1821: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1821() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1822: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1822() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1823: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1823() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1824: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1824() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1825: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1825() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1826: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1826() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1827: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1827() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1828: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1828() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1829: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1829() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1830: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1830() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1831: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1831() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1832: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1832() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1833: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1833() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1834: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1834() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1835: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1835() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1836: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1836() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1837: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1837() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1838: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1838() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1839: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1839() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1840: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1840() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1841: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1841() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1842: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1842() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1843: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1843() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1844: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1844() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1845: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1845() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1846: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1846() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1847: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1847() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1848: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1848() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1849: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1849() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1850: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1850() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1851: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1851() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1852: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1852() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1853: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1853() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1854: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1854() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1855: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1855() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1856: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1856() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1857: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1857() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1858: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1858() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1859: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1859() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1860: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1860() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1861: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1861() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1862: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1862() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1863: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1863() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1864: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1864() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1865: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1865() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1866: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1866() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1867: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1867() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1868: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1868() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1869: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1869() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1870: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1870() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1871: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1871() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1872: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1872() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1873: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1873() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1874: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1874() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1875: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1875() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1876: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1876() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1877: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1877() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1878: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1878() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1879: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1879() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1880: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1880() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1881: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1881() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1882: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1882() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1883: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1883() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1884: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1884() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1885: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1885() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1886: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1886() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1887: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1887() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1888: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1888() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1889: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1889() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1890: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1890() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1891: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1891() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1892: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1892() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1893: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1893() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1894: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1894() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1895: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1895() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1896: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1896() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1897: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1897() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1898: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1898() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1899: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1899() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1900: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1900() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1901: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1901() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1902: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1902() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1903: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1903() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1904: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1904() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1905: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1905() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1906: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1906() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1907: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1907() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1908: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1908() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1909: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1909() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1910: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1910() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1911: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1911() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1912: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1912() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1913: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1913() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1914: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1914() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1915: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1915() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1916: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1916() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1917: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1917() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1918: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1918() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1919: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1919() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1920: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1920() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1921: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1921() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1922: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1922() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1923: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1923() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1924: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1924() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1925: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1925() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1926: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1926() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1927: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1927() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1928: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1928() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1929: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1929() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1930: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1930() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1931: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1931() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1932: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1932() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1933: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1933() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1934: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1934() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1935: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1935() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1936: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1936() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1937: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1937() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1938: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1938() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1939: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1939() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1940: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1940() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1941: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1941() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1942: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1942() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1943: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1943() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1944: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1944() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1945: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1945() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1946: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1946() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1947: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1947() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1948: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1948() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1949: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1949() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1950: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1950() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1951: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1951() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1952: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1952() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1953: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1953() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1954: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1954() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1955: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1955() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1956: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1956() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1957: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1957() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1958: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1958() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1959: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1959() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1960: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1960() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1961: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1961() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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
	 * Caso de teste 1962: TIPO_COMPRAVENDA_EXTINCAORESERVA
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERRE (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1962() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA, validacoes);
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