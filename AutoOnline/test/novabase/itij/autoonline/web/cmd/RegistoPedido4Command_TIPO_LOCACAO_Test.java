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
 * Casos de teste para a operação de registo de pedidos do TIPO_LOCACAO.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_LOCACAO_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 563: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase563() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 564: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase564() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 565: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase565() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 566: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase566() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 567: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase567() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 568: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase568() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 569: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase569() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 570: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase570() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 571: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase571() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 572: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase572() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 573: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase573() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 574: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase574() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 575: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase575() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 576: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase576() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 577: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase577() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 578: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase578() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 579: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase579() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 580: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase580() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 581: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase581() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 582: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase582() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 583: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase583() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 584: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase584() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 585: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase585() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 586: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase586() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 587: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase587() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 588: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase588() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 589: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase589() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 590: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase590() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 591: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase591() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 592: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase592() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 593: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase593() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 594: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase594() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 595: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase595() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 596: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase596() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 597: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase597() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 598: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase598() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 599: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase599() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 600: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase600() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 601: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase601() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 602: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase602() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 603: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase603() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 604: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase604() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 605: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase605() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 606: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase606() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 607: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase607() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 608: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase608() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 609: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase609() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 610: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase610() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 611: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase611() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 612: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase612() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 613: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase613() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 614: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase614() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 615: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase615() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 616: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase616() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 617: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase617() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 618: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase618() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 619: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase619() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 620: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase620() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 621: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase621() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 622: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase622() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 623: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase623() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 624: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase624() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 625: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase625() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 626: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase626() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 627: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase627() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 628: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase628() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 629: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase629() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 630: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase630() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 631: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase631() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 632: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase632() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 633: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase633() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 634: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase634() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 635: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase635() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 636: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase636() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 637: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase637() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 638: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase638() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 639: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase639() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 640: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase640() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 641: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase641() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 642: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase642() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 643: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase643() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 644: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase644() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 645: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase645() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 646: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase646() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 647: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase647() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 648: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase648() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 649: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase649() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 650: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase650() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 651: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase651() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 652: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase652() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 653: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase653() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 654: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase654() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 655: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase655() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 656: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase656() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 657: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase657() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 658: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase658() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 659: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase659() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 660: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase660() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 661: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase661() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 662: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase662() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 663: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase663() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 664: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase664() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 665: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase665() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 666: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase666() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 667: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase667() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 668: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase668() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 669: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase669() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 670: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase670() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 671: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase671() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 672: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase672() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 673: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase673() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 674: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase674() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 675: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase675() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 676: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase676() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 677: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase677() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 678: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase678() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 679: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase679() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 680: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase680() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 681: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase681() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 682: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase682() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 683: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase683() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 684: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase684() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 685: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase685() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 686: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase686() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 687: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase687() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 688: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase688() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 689: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase689() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 690: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase690() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 691: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase691() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 692: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase692() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 693: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase693() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 694: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase694() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 695: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase695() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 696: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase696() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 697: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase697() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 698: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase698() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 699: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase699() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 700: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase700() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 701: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase701() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 702: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase702() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 703: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase703() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 704: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase704() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 705: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase705() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 706: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase706() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 707: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase707() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 708: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase708() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 709: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase709() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 710: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase710() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 711: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase711() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 712: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase712() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 713: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase713() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 714: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase714() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 715: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase715() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 716: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase716() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 717: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase717() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 718: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase718() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 719: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase719() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 720: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase720() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 721: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase721() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 722: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase722() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 723: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase723() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 724: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase724() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 725: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase725() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 726: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase726() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 727: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase727() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 728: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase728() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 729: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase729() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 730: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase730() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 731: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase731() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 732: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase732() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 733: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase733() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 734: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase734() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 735: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase735() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 736: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase736() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 737: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase737() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 738: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase738() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 739: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase739() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 740: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase740() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 741: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase741() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 742: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase742() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 743: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase743() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 744: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase744() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 745: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase745() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 746: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase746() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 747: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase747() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 748: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase748() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 749: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase749() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 750: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase750() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 751: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase751() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 752: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase752() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 753: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase753() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 754: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase754() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 755: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase755() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 756: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase756() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 757: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase757() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 758: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase758() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 759: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase759() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 760: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase760() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 761: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase761() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 762: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase762() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 763: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase763() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 764: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase764() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 765: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase765() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 766: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase766() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 767: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase767() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 768: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase768() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 769: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase769() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 770: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase770() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 771: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase771() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 772: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase772() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 773: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase773() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 774: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase774() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 775: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase775() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 776: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase776() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 777: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase777() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 778: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase778() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 779: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase779() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 780: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase780() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 781: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase781() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 782: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase782() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 783: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase783() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 784: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase784() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 785: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase785() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 786: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase786() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 787: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase787() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 788: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase788() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 789: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase789() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 790: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase790() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 791: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase791() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 792: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase792() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 793: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase793() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 794: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase794() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 795: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase795() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 796: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase796() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 797: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase797() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 798: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase798() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 799: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase799() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 800: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase800() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 801: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase801() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 802: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase802() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 803: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase803() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 804: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase804() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 805: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase805() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 806: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase806() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 807: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase807() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 808: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase808() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 809: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase809() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 810: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase810() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 811: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase811() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 812: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase812() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 813: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase813() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 814: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase814() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 815: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase815() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 816: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase816() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 817: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase817() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 818: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase818() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 819: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase819() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 820: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase820() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 821: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase821() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 822: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase822() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 823: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase823() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 824: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase824() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 825: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase825() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 826: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase826() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 827: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase827() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 828: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase828() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 829: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase829() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 830: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase830() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 831: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase831() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 832: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase832() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 833: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase833() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 834: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase834() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 835: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase835() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 836: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase836() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 837: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase837() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 838: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase838() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 839: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase839() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 840: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase840() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 841: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase841() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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
	 * Caso de teste 842: TIPO_LOCACAO
	 * Acto1 LO (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase842() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_LOCACAO, validacoes);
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