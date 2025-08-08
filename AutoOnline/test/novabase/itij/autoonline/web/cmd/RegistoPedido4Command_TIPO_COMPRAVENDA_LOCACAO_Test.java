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
 * Casos de teste para a operação de registo de pedidos do TIPO_COMPRAVENDA_LOCACAO.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_COMPRAVENDA_LOCACAO_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 843: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase843() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 844: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase844() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 845: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase845() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 846: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase846() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 847: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase847() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 848: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase848() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 849: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase849() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 850: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase850() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 851: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase851() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 852: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase852() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 853: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase853() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 854: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase854() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 855: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase855() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 856: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase856() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 857: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase857() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 858: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase858() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 859: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase859() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 860: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase860() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 861: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase861() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 862: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase862() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 863: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase863() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 864: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase864() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 865: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase865() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 866: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase866() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 867: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase867() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 868: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase868() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 869: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase869() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 870: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase870() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 871: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase871() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 872: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase872() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 873: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase873() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 874: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase874() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 875: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase875() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 876: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase876() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 877: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase877() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 878: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase878() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 879: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase879() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 880: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase880() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 881: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase881() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 882: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase882() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 883: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase883() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 884: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase884() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 885: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase885() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 886: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase886() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 887: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase887() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 888: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase888() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 889: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase889() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 890: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase890() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 891: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase891() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 892: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase892() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(4.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(12.00D, pedido2.getValorTotal(), 0D);
		assertEquals(24.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 893: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase893() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 894: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase894() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 895: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase895() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 896: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase896() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 897: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase897() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 898: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase898() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 899: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase899() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 900: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase900() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 901: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase901() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 902: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase902() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(4.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(12.00D, pedido2.getValorTotal(), 0D);
		assertEquals(24.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 903: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase903() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 904: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase904() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 905: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase905() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 906: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase906() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 907: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase907() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 908: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase908() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 909: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase909() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 910: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase910() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 911: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase911() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 912: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase912() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(4.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(12.00D, pedido2.getValorTotal(), 0D);
		assertEquals(24.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 913: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase913() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 914: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase914() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 915: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase915() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 916: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase916() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 917: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase917() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 918: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase918() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 919: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase919() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 920: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase920() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 921: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase921() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 922: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase922() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(4.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(12.00D, pedido2.getValorTotal(), 0D);
		assertEquals(24.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 923: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase923() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 924: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase924() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 925: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase925() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 926: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase926() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 927: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase927() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 928: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase928() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 929: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase929() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 930: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase930() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 931: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase931() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 932: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase932() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(10.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido2.getValorReducao(), 0D);
		assertEquals(25.50D, pedido2.getValorTotal(), 0D);
		assertEquals(51.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 933: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase933() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 934: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase934() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 935: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase935() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 936: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase936() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 937: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase937() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 938: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase938() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 939: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase939() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 940: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase940() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 941: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase941() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 942: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase942() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(10.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido2.getValorReducao(), 0D);
		assertEquals(25.50D, pedido2.getValorTotal(), 0D);
		assertEquals(51.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 943: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase943() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 944: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase944() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 945: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase945() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 946: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase946() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 947: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase947() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 948: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase948() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 949: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase949() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 950: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase950() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 951: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase951() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 952: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase952() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(10.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido2.getValorReducao(), 0D);
		assertEquals(25.50D, pedido2.getValorTotal(), 0D);
		assertEquals(51.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 953: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase953() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 954: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase954() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 955: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase955() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 956: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase956() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 957: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase957() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 958: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase958() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 959: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase959() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 960: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase960() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 961: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase961() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 962: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase962() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(10.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido2.getValorReducao(), 0D);
		assertEquals(25.50D, pedido2.getValorTotal(), 0D);
		assertEquals(51.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 963: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase963() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 964: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase964() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 965: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase965() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 966: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase966() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 967: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase967() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 968: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase968() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 969: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase969() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 970: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase970() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 971: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase971() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 972: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase972() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(10.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido2.getValorReducao(), 0D);
		assertEquals(25.50D, pedido2.getValorTotal(), 0D);
		assertEquals(51.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 973: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase973() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 974: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase974() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 975: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase975() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 976: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase976() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 977: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase977() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 978: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase978() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 979: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase979() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 980: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase980() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 981: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase981() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 982: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase982() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(10.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido2.getValorReducao(), 0D);
		assertEquals(25.50D, pedido2.getValorTotal(), 0D);
		assertEquals(51.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 983: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase983() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 984: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase984() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 985: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase985() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 986: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase986() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 987: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase987() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 988: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase988() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 989: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase989() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 990: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase990() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 991: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase991() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 992: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase992() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(10.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido2.getValorReducao(), 0D);
		assertEquals(25.50D, pedido2.getValorTotal(), 0D);
		assertEquals(51.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 993: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase993() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 994: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase994() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 995: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase995() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 996: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase996() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 997: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase997() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 998: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase998() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 999: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase999() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1000: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1000() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1001: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1001() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1002: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1002() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(10.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido2.getValorReducao(), 0D);
		assertEquals(25.50D, pedido2.getValorTotal(), 0D);
		assertEquals(51.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 1003: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1003() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1004: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1004() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1005: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1005() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1006: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1006() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1007: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1007() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1008: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1008() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1009: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1009() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1010: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1010() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1011: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1011() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1012: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1012() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
		assertEquals(12.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(36.00D, pedido2.getValorTotal(), 0D);
		assertEquals(75.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 1013: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1013() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1014: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1014() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1015: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1015() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1016: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1016() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1017: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1017() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1018: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1018() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1019: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1019() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1020: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1020() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1021: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1021() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1022: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1022() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
		assertEquals(12.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(36.00D, pedido2.getValorTotal(), 0D);
		assertEquals(75.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 1023: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1023() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1024: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1024() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1025: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1025() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1026: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1026() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1027: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1027() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1028: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1028() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1029: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1029() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1030: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1030() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1031: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1031() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1032: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1032() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
		assertEquals(12.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(36.00D, pedido2.getValorTotal(), 0D);
		assertEquals(75.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 1033: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1033() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1034: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1034() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1035: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1035() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1036: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1036() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1037: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1037() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1038: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1038() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1039: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1039() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1040: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1040() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1041: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1041() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1042: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1042() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(24.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
		assertEquals(12.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido2.getValorReducao(), 0D);
		assertEquals(36.00D, pedido2.getValorTotal(), 0D);
		assertEquals(75.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 1043: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1043() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1044: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1044() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1045: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1045() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1046: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1046() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1047: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1047() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1048: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1048() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1049: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1049() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1050: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1050() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1051: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1051() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1052: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1052() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(30.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido2.getValorReducao(), 0D);
		assertEquals(76.50D, pedido2.getValorTotal(), 0D);
		assertEquals(159.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 1053: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1053() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1054: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1054() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1055: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1055() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1056: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1056() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1057: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1057() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1058: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1058() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1059: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1059() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1060: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1060() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1061: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1061() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1062: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1062() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(30.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido2.getValorReducao(), 0D);
		assertEquals(76.50D, pedido2.getValorTotal(), 0D);
		assertEquals(159.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 1063: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1063() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1064: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1064() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1065: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1065() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1066: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1066() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1067: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1067() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1068: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1068() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1069: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1069() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1070: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1070() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1071: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1071() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1072: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1072() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(30.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido2.getValorReducao(), 0D);
		assertEquals(76.50D, pedido2.getValorTotal(), 0D);
		assertEquals(159.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 1073: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1073() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1074: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1074() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1075: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1075() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1076: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1076() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1077: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1077() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1078: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1078() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1079: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1079() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1080: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1080() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1081: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1081() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1082: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1082() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(30.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido2.getValorReducao(), 0D);
		assertEquals(76.50D, pedido2.getValorTotal(), 0D);
		assertEquals(159.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 1083: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1083() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1084: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1084() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1085: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1085() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1086: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1086() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1087: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1087() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1088: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1088() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1089: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1089() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1090: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1090() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1091: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1091() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1092: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1092() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(30.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido2.getValorReducao(), 0D);
		assertEquals(76.50D, pedido2.getValorTotal(), 0D);
		assertEquals(159.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 1093: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1093() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1094: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1094() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1095: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1095() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1096: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1096() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1097: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1097() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1098: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1098() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1099: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1099() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1100: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1100() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1101: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1101() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1102: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1102() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(30.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido2.getValorReducao(), 0D);
		assertEquals(76.50D, pedido2.getValorTotal(), 0D);
		assertEquals(159.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 1103: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1103() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1104: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1104() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1105: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1105() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1106: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1106() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1107: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1107() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1108: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1108() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1109: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1109() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1110: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1110() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1111: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1111() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1112: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1112() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(30.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido2.getValorReducao(), 0D);
		assertEquals(76.50D, pedido2.getValorTotal(), 0D);
		assertEquals(159.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 1113: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1113() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1114: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1114() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1115: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1115() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1116: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1116() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1117: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1117() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1118: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1118() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1119: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1119() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1120: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1120() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1121: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1121() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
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
	 * Caso de teste 1122: TIPO_COMPRAVENDA_LOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1122() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_LOCACAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(60.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
		assertEquals(30.00D, pedido2.getValorAgravamento(), 0D);
		assertEquals(-13.50D, pedido2.getValorReducao(), 0D);
		assertEquals(76.50D, pedido2.getValorTotal(), 0D);
		assertEquals(159.30D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
}