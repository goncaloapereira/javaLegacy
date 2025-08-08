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
 * Casos de teste para a operação de registo de pedidos do TIPO_EXTINCAOLOCACAO.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_EXTINCAOLOCACAO_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 1403: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1403() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1404: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1404() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1405: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1405() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1406: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1406() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1407: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1407() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1408: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1408() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1409: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1409() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1410: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1410() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1411: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1411() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1412: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1412() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1413: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1413() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1414: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1414() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1415: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1415() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1416: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1416() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1417: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1417() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1418: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1418() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1419: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1419() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1420: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1420() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1421: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1421() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1422: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1422() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1423: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1423() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1424: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1424() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1425: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1425() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1426: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1426() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1427: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1427() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1428: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1428() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1429: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1429() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1430: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1430() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1431: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1431() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1432: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1432() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1433: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1433() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1434: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1434() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1435: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1435() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1436: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1436() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1437: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1437() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1438: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1438() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1439: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1439() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1440: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1440() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1441: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1441() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1442: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1442() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1443: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1443() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1444: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1444() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1445: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1445() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1446: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1446() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1447: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1447() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1448: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1448() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1449: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1449() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1450: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1450() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1451: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1451() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1452: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1452() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1453: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1453() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1454: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1454() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1455: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1455() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1456: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1456() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1457: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1457() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1458: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1458() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1459: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1459() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1460: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1460() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1461: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1461() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1462: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1462() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1463: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1463() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1464: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1464() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1465: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1465() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1466: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1466() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1467: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1467() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1468: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1468() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1469: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1469() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1470: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1470() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1471: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1471() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1472: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1472() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1473: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1473() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1474: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1474() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1475: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1475() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1476: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1476() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1477: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1477() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1478: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1478() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1479: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1479() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1480: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1480() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1481: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1481() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1482: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1482() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1483: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1483() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1484: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1484() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1485: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1485() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1486: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1486() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1487: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1487() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1488: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1488() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1489: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1489() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1490: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1490() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1491: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1491() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1492: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1492() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1493: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1493() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1494: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1494() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1495: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1495() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1496: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1496() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1497: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1497() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1498: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1498() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1499: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1499() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1500: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1500() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1501: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1501() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1502: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1502() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1503: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1503() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1504: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1504() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1505: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1505() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1506: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1506() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1507: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1507() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1508: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1508() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1509: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1509() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1510: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1510() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1511: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1511() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1512: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1512() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1513: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1513() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1514: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1514() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1515: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1515() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1516: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1516() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1517: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1517() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1518: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1518() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1519: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1519() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1520: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1520() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1521: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1521() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1522: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1522() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1523: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1523() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1524: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1524() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1525: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1525() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1526: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1526() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1527: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1527() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1528: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1528() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1529: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1529() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1530: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1530() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1531: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1531() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1532: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1532() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1533: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1533() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1534: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1534() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1535: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1535() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1536: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1536() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1537: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1537() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1538: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1538() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1539: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1539() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1540: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1540() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1541: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1541() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1542: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1542() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1543: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1543() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1544: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1544() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1545: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1545() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1546: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1546() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1547: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1547() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1548: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1548() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1549: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1549() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1550: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1550() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1551: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1551() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1552: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1552() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1553: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1553() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1554: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1554() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1555: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1555() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1556: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1556() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1557: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1557() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1558: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1558() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1559: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1559() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1560: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1560() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1561: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1561() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1562: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1562() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1563: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1563() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1564: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1564() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1565: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1565() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1566: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1566() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1567: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1567() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1568: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1568() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1569: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1569() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1570: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1570() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1571: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1571() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1572: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1572() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1573: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1573() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1574: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1574() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1575: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1575() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1576: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1576() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1577: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1577() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1578: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1578() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1579: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1579() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1580: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1580() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1581: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1581() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1582: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1582() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1583: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1583() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1584: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1584() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1585: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1585() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1586: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1586() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1587: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1587() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1588: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1588() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1589: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1589() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1590: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1590() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1591: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1591() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1592: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1592() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1593: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1593() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1594: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1594() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1595: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1595() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1596: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1596() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1597: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1597() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1598: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1598() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1599: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1599() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1600: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1600() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1601: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1601() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1602: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1602() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1603: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1603() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1604: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1604() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1605: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1605() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1606: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1606() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1607: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1607() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1608: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1608() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1609: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1609() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1610: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1610() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1611: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1611() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1612: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1612() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1613: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1613() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1614: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1614() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1615: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1615() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1616: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1616() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1617: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1617() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1618: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1618() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1619: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1619() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1620: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1620() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1621: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1621() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1622: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1622() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1623: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1623() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1624: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1624() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1625: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1625() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1626: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1626() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1627: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1627() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1628: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1628() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1629: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1629() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1630: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1630() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1631: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1631() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1632: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1632() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1633: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1633() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1634: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1634() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1635: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1635() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1636: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1636() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1637: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1637() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1638: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1638() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1639: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1639() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1640: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1640() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1641: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1641() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1642: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1642() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1643: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1643() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1644: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1644() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1645: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1645() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1646: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1646() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1647: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1647() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1648: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1648() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1649: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1649() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1650: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1650() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1651: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1651() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1652: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1652() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1653: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1653() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1654: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1654() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1655: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1655() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1656: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1656() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1657: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1657() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1658: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1658() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1659: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1659() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1660: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1660() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1661: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1661() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1662: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1662() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1663: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1663() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1664: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1664() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1665: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1665() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1666: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1666() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1667: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1667() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1668: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1668() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1669: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1669() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1670: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1670() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1671: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1671() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1672: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1672() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1673: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase1673() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1674: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase1674() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1675: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase1675() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1676: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase1676() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1677: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase1677() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1678: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase1678() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1679: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase1679() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1680: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase1680() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1681: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase1681() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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
	 * Caso de teste 1682: TIPO_EXTINCAOLOCACAO
	 * Acto1 ERLO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase1682() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_EXTINCAOLOCACAO, validacoes);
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