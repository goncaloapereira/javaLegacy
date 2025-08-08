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
 * Casos de teste para a operação de registo de pedidos do TIPO_TRANSMISSAOFUSAO.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_TRANSMISSAOFUSAO_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 7983: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase7983() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7984: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase7984() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7985: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase7985() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7986: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase7986() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7987: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase7987() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7988: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase7988() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7989: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase7989() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7990: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase7990() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7991: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase7991() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7992: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase7992() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7993: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase7993() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7994: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase7994() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7995: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase7995() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7996: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase7996() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7997: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase7997() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7998: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase7998() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 7999: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase7999() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8000: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8000() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8001: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8001() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8002: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8002() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8003: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8003() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8004: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8004() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8005: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8005() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8006: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8006() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8007: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8007() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8008: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8008() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8009: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8009() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8010: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8010() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8011: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8011() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8012: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8012() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8013: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8013() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8014: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8014() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8015: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8015() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8016: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8016() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8017: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8017() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8018: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8018() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8019: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8019() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8020: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8020() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8021: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8021() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8022: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8022() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8023: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8023() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8024: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8024() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8025: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8025() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8026: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8026() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8027: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8027() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8028: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8028() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8029: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8029() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8030: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8030() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8031: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8031() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8032: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8032() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8033: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8033() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8034: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8034() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8035: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8035() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8036: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8036() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8037: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8037() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8038: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8038() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8039: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8039() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8040: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8040() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8041: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8041() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8042: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8042() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8043: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8043() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8044: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8044() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8045: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8045() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8046: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8046() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8047: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8047() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8048: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8048() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8049: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8049() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8050: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8050() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8051: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8051() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8052: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8052() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8053: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8053() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8054: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8054() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8055: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8055() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8056: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8056() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8057: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8057() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8058: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8058() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8059: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8059() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8060: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8060() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8061: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8061() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8062: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8062() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8063: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8063() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8064: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8064() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8065: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8065() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8066: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8066() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8067: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8067() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8068: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8068() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8069: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8069() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8070: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8070() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8071: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8071() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8072: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8072() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8073: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8073() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8074: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8074() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8075: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8075() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8076: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8076() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8077: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8077() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8078: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8078() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8079: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8079() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8080: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8080() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8081: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8081() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8082: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8082() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8083: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8083() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8084: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8084() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8085: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8085() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8086: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8086() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8087: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8087() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8088: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8088() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8089: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8089() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8090: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8090() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8091: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8091() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8092: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8092() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8093: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8093() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8094: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8094() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8095: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8095() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8096: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8096() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8097: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8097() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8098: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8098() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8099: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8099() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8100: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8100() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8101: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8101() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8102: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8102() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8103: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8103() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8104: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8104() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8105: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8105() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8106: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8106() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8107: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8107() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8108: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8108() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8109: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8109() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8110: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8110() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8111: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8111() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8112: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8112() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8113: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8113() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8114: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8114() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8115: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8115() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8116: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8116() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8117: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8117() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8118: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8118() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8119: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8119() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8120: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8120() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8121: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8121() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8122: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8122() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8123: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8123() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8124: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8124() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8125: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8125() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8126: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8126() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8127: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8127() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8128: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8128() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8129: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8129() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8130: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8130() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8131: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8131() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8132: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8132() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8133: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8133() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8134: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8134() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8135: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8135() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8136: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8136() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8137: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8137() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8138: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8138() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8139: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8139() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8140: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8140() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8141: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8141() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8142: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8142() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8143: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8143() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8144: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8144() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8145: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8145() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8146: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8146() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8147: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8147() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8148: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8148() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8149: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8149() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8150: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8150() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8151: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8151() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8152: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8152() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8153: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8153() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8154: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8154() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8155: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8155() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8156: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8156() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8157: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8157() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8158: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8158() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8159: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8159() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8160: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8160() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8161: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8161() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8162: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8162() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8163: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8163() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8164: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8164() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8165: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8165() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8166: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8166() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8167: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8167() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8168: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8168() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8169: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8169() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8170: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8170() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8171: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8171() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8172: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8172() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8173: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8173() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8174: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8174() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8175: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8175() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8176: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8176() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8177: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8177() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8178: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8178() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8179: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8179() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8180: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8180() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8181: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8181() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8182: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8182() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8183: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8183() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8184: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8184() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8185: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8185() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8186: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8186() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8187: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8187() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8188: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8188() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8189: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8189() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8190: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8190() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8191: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8191() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8192: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8192() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8193: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8193() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8194: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8194() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8195: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8195() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8196: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8196() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8197: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8197() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8198: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8198() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8199: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8199() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8200: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8200() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8201: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8201() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8202: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8202() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8203: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8203() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8204: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8204() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8205: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8205() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8206: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8206() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8207: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8207() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8208: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8208() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8209: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8209() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8210: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8210() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8211: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8211() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8212: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8212() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8213: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8213() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8214: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8214() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8215: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8215() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8216: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8216() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(26.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8217: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8217() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(26.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(13.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(39.00D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8218: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8218() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8219: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8219() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8220: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8220() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8221: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8221() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8222: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8222() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8223: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8223() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8224: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8224() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8225: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8225() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8226: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8226() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8227: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8227() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8228: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8228() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8229: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8229() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8230: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8230() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8231: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8231() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8232: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8232() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8233: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8233() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8234: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8234() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8235: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8235() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8236: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8236() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8237: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8237() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8238: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8238() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8239: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8239() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8240: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8240() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8241: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8241() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8242: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8242() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8243: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8243() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8244: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8244() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8245: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8245() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8246: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8246() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8247: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8247() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8248: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8248() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8249: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8249() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8250: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8250() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8251: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8251() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8252: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8252() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8253: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8253() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8254: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8254() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8255: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8255() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8256: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8256() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8257: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8257() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8258: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8258() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8259: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8259() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8260: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8260() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8261: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8261() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8262: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8262() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8263: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8263() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8264: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8264() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8265: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8265() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8266: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8266() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8267: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8267() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8268: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8268() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8269: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8269() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8270: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8270() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8271: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8271() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8272: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8272() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8273: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8273() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8274: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8274() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8275: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8275() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8276: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8276() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8277: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8277() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8278: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8278() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8279: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8279() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8280: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8280() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8281: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8281() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8282: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8282() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8283: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8283() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8284: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8284() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8285: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8285() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8286: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8286() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8287: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8287() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8288: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8288() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8289: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8289() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8290: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8290() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8291: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8291() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8292: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8292() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8293: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8293() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8294: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8294() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8295: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8295() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8296: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8296() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8297: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8297() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8298: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8298() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8299: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8299() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8300: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8300() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8301: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8301() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8302: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase8302() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8303: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase8303() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8304: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase8304() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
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
	 * Caso de teste 8305: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase8305() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8306: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase8306() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8307: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase8307() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8308: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase8308() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8309: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase8309() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8310: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase8310() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-9.80D, pedido.getValorReducao(), 0D);
		assertEquals(55.20D, pedido.getValorTotal(), 0D);
	}
	
	/**
	 * Caso de teste 8311: TIPO_TRANSMISSAOFUSAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase8311() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO, validacoes);
		prepare(pedido).emolumento(65.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(32.50D, pedido.getValorAgravamento(), 0D);
		assertEquals(-14.70D, pedido.getValorReducao(), 0D);
		assertEquals(82.80D, pedido.getValorTotal(), 0D);
	}
	
}