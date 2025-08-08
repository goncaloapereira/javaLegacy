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
 * Casos de teste para a operação de registo de pedidos do TIPO_ALTERACAOMORADA.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_ALTERACAOMORADA_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 2803: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2803() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2804: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2804() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2805: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2805() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2806: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2806() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2807: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2807() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2808: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2808() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2809: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2809() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2810: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2810() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2811: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2811() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2812: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2812() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2813: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2813() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2814: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2814() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2815: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2815() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2816: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2816() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2817: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2817() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2818: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2818() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2819: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2819() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2820: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2820() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2821: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2821() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2822: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2822() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2823: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2823() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2824: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2824() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2825: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2825() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2826: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2826() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2827: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2827() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2828: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2828() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2829: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2829() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2830: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2830() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2831: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2831() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2832: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2832() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2833: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2833() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2834: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2834() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2835: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2835() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2836: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2836() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2837: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2837() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2838: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2838() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2839: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2839() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2840: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2840() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2841: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2841() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2842: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2842() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2843: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2843() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2844: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2844() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2845: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2845() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2846: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2846() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2847: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2847() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2848: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2848() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2849: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2849() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2850: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2850() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2851: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2851() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2852: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2852() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2853: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2853() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2854: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2854() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2855: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2855() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2856: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2856() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2857: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2857() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2858: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2858() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2859: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2859() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2860: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2860() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2861: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2861() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2862: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2862() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2863: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2863() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2864: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2864() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2865: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2865() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2866: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2866() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2867: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2867() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2868: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2868() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2869: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2869() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2870: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2870() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2871: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2871() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2872: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2872() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2873: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2873() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2874: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2874() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2875: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2875() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2876: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2876() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2877: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2877() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2878: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2878() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2879: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2879() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2880: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2880() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2881: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2881() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2882: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2882() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2883: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2883() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2884: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2884() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2885: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2885() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2886: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2886() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2887: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2887() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2888: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2888() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2889: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2889() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2890: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2890() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2891: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2891() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2892: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2892() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2893: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2893() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2894: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2894() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2895: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2895() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2896: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2896() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2897: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2897() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2898: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2898() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2899: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2899() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2900: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2900() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2901: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2901() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2902: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2902() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2903: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2903() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2904: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2904() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2905: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2905() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2906: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2906() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2907: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2907() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2908: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2908() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2909: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2909() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2910: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2910() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2911: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2911() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2912: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2912() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2913: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2913() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2914: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2914() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2915: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2915() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2916: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2916() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2917: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2917() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2918: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2918() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2919: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2919() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2920: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2920() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2921: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2921() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2922: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2922() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2923: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2923() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2924: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2924() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2925: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2925() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2926: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2926() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2927: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2927() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2928: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2928() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2929: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2929() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2930: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2930() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2931: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2931() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2932: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2932() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2933: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2933() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2934: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2934() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2935: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2935() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2936: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2936() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2937: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2937() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2938: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2938() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2939: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2939() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2940: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2940() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2941: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2941() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2942: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2942() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2943: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2943() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2944: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2944() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2945: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2945() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2946: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2946() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2947: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2947() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2948: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2948() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2949: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2949() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2950: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2950() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2951: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2951() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2952: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2952() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2953: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2953() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2954: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2954() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2955: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2955() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2956: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2956() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2957: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2957() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2958: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2958() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2959: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2959() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2960: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2960() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2961: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2961() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2962: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2962() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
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
	 * Caso de teste 2963: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2963() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2964: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2964() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2965: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2965() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2966: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2966() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2967: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2967() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2968: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2968() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2969: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2969() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2970: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2970() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2971: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2971() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2972: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2972() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(6.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(18.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2973: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2973() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2974: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2974() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2975: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2975() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2976: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2976() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2977: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2977() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2978: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2978() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2979: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2979() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2980: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2980() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2981: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2981() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2982: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2982() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(6.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(18.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2983: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2983() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2984: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2984() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2985: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2985() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2986: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2986() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2987: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2987() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2988: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2988() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2989: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2989() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2990: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2990() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2991: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2991() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2992: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2992() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(6.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(18.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2993: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2993() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2994: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2994() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2995: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2995() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2996: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2996() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2997: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2997() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2998: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2998() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 2999: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2999() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3000: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3000() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3001: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3001() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3002: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3002() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(6.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(18.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3003: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3003() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3004: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3004() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3005: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3005() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3006: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3006() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3007: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3007() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3008: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3008() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3009: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3009() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3010: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3010() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3011: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3011() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3012: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3012() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3013: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3013() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3014: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3014() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3015: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3015() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3016: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3016() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3017: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3017() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3018: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3018() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3019: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3019() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3020: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3020() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3021: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3021() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3022: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3022() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3023: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3023() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3024: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3024() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3025: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3025() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3026: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3026() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3027: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3027() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3028: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3028() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3029: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3029() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3030: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3030() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3031: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3031() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3032: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3032() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3033: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3033() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3034: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3034() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3035: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3035() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3036: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3036() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3037: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3037() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3038: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3038() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3039: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3039() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3040: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3040() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3041: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3041() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3042: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3042() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3043: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3043() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3044: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3044() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3045: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3045() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3046: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3046() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3047: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3047() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3048: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3048() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3049: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3049() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3050: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3050() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3051: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3051() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3052: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3052() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3053: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3053() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3054: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3054() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3055: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3055() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3056: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3056() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3057: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3057() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3058: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3058() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3059: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3059() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3060: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3060() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3061: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3061() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3062: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3062() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3063: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3063() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3064: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3064() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3065: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3065() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3066: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3066() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3067: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3067() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3068: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3068() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3069: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3069() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3070: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3070() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3071: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3071() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3072: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3072() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3073: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3073() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3074: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3074() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3075: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3075() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3076: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3076() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3077: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3077() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3078: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3078() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3079: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3079() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3080: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3080() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3081: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3081() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 3082: TIPO_ALTERACAOMORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3082() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAOMORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
	}
	
}