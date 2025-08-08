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
 * Casos de teste para a operação de registo de pedidos do TIPO_COMPRAVENDA_EXTINCAOLOCACAO.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_COMPRAVENDA_EXTINCAOLOCACAO_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 1963: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1963() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1964: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1964() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1965: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1965() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1966: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1966() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1967: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1967() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1968: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1968() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1969: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1969() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1970: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1970() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1971: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1971() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1972: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1972() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1973: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1973() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1974: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1974() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1975: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1975() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1976: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1976() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1977: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1977() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1978: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1978() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1979: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1979() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1980: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1980() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1981: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1981() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1982: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1982() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1983: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1983() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1984: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1984() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1985: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1985() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1986: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1986() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1987: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1987() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1988: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1988() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1989: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1989() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1990: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1990() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1991: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1991() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1992: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1992() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1993: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1993() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1994: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1994() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1995: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1995() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1996: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1996() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1997: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1997() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1998: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1998() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1999: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1999() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2000: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2000() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2001: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2001() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2002: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2002() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2003: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2003() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2004: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2004() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2005: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2005() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2006: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2006() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2007: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2007() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2008: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2008() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2009: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2009() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2010: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2010() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2011: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2011() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2012: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2012() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2013: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2013() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2014: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2014() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2015: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2015() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2016: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2016() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2017: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2017() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2018: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2018() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2019: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2019() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2020: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2020() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2021: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2021() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2022: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2022() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2023: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2023() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2024: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2024() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2025: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2025() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2026: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2026() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2027: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2027() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2028: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2028() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2029: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2029() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2030: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2030() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2031: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2031() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2032: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2032() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2033: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2033() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2034: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2034() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2035: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2035() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2036: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2036() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2037: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2037() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2038: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2038() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2039: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2039() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2040: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2040() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2041: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2041() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2042: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2042() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2043: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2043() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2044: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2044() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2045: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2045() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2046: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2046() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2047: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2047() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2048: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2048() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2049: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2049() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2050: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2050() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2051: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2051() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2052: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2052() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2053: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2053() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2054: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2054() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2055: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2055() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2056: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2056() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2057: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2057() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2058: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2058() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2059: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2059() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2060: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2060() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2061: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2061() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2062: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2062() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2063: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2063() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2064: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2064() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2065: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2065() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2066: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2066() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2067: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2067() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2068: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2068() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2069: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2069() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2070: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2070() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2071: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2071() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2072: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2072() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2073: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2073() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2074: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2074() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2075: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2075() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2076: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2076() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2077: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2077() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2078: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2078() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2079: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2079() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2080: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2080() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2081: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2081() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2082: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2082() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2083: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2083() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2084: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2084() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2085: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2085() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2086: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2086() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2087: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2087() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2088: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2088() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2089: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2089() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2090: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2090() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2091: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2091() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2092: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2092() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2093: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2093() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2094: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2094() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2095: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2095() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2096: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2096() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2097: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2097() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2098: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2098() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2099: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2099() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2100: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2100() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2101: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2101() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2102: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2102() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2103: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2103() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2104: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2104() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2105: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2105() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2106: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2106() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2107: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2107() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2108: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2108() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2109: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2109() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2110: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2110() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2111: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2111() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2112: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2112() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2113: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2113() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2114: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2114() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2115: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2115() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2116: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2116() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2117: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2117() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2118: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2118() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2119: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2119() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2120: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2120() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2121: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2121() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2122: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2122() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2123: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2123() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2124: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2124() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2125: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2125() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2126: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2126() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2127: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2127() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2128: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2128() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2129: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2129() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2130: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2130() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2131: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2131() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2132: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2132() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2133: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2133() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2134: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2134() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2135: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2135() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2136: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2136() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2137: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2137() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2138: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2138() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2139: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2139() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2140: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2140() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2141: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2141() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2142: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2142() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2143: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2143() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2144: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2144() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2145: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2145() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2146: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2146() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2147: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2147() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2148: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2148() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2149: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2149() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2150: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2150() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2151: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2151() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2152: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2152() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2153: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2153() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2154: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2154() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2155: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2155() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2156: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2156() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2157: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2157() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2158: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2158() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2159: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2159() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2160: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2160() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2161: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2161() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2162: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2162() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2163: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2163() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2164: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2164() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2165: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2165() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2166: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2166() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2167: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2167() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2168: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2168() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2169: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2169() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2170: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2170() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2171: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2171() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2172: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2172() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2173: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2173() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2174: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2174() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2175: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2175() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2176: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2176() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2177: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2177() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2178: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2178() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2179: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2179() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2180: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2180() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2181: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2181() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2182: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2182() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2183: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2183() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2184: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2184() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2185: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2185() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2186: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2186() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2187: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2187() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2188: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2188() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2189: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2189() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2190: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2190() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2191: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2191() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2192: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2192() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2193: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2193() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2194: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2194() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2195: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2195() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2196: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2196() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2197: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2197() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2198: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2198() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2199: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2199() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2200: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2200() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2201: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2201() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2202: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2202() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2203: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2203() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2204: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2204() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2205: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2205() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2206: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2206() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2207: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2207() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2208: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2208() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2209: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2209() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2210: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2210() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2211: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2211() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2212: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2212() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2213: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2213() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2214: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2214() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2215: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2215() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2216: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2216() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2217: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2217() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2218: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2218() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2219: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2219() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2220: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2220() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2221: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2221() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2222: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2222() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2223: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2223() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2224: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2224() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2225: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2225() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2226: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2226() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2227: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2227() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2228: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2228() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2229: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2229() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2230: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2230() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2231: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2231() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2232: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2232() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2233: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2233() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2234: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2234() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2235: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2235() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2236: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2236() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2237: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2237() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2238: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2238() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2239: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2239() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2240: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2240() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2241: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2241() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 2242: TIPO_COMPRAVENDA_EXTINCAOLOCACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2242() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO, validacoes);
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