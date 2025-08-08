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
 * Casos de teste para a operação de registo de pedidos do TIPO_TRANSMISSAODOACAO.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_TRANSMISSAODOACAO_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 5603: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5603() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5604: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5604() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5605: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5605() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5606: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5606() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5607: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5607() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5608: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5608() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5609: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5609() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5610: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5610() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5611: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5611() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5612: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5612() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5613: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5613() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5614: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5614() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5615: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5615() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5616: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5616() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5617: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5617() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5618: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5618() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5619: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5619() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5620: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5620() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5621: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5621() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5622: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5622() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5623: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5623() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5624: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5624() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5625: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5625() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5626: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5626() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5627: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5627() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5628: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5628() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5629: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5629() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5630: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5630() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5631: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5631() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5632: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5632() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5633: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5633() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5634: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5634() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5635: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5635() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5636: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5636() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5637: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5637() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5638: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5638() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5639: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5639() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5640: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5640() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5641: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5641() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5642: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5642() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5643: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5643() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5644: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5644() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5645: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5645() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5646: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5646() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5647: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5647() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5648: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5648() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5649: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5649() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5650: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5650() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5651: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5651() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5652: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5652() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5653: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5653() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5654: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5654() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5655: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5655() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5656: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5656() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5657: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5657() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5658: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5658() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5659: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5659() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5660: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5660() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5661: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5661() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5662: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5662() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5663: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5663() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5664: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5664() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5665: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5665() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5666: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5666() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5667: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5667() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5668: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5668() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5669: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5669() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5670: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5670() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5671: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5671() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5672: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5672() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5673: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5673() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5674: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5674() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5675: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5675() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5676: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5676() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5677: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5677() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5678: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5678() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5679: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5679() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5680: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5680() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5681: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5681() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5682: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5682() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5683: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5683() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5684: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5684() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5685: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5685() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5686: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5686() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5687: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5687() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5688: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5688() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5689: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5689() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5690: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5690() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5691: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5691() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5692: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5692() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5693: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5693() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5694: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5694() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5695: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5695() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5696: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5696() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5697: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5697() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5698: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5698() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5699: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5699() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5700: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5700() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5701: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5701() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5702: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5702() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5703: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5703() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5704: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5704() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5705: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5705() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5706: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5706() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5707: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5707() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5708: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5708() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5709: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5709() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5710: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5710() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5711: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5711() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5712: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5712() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5713: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5713() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5714: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5714() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5715: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5715() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5716: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5716() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5717: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5717() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5718: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5718() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5719: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5719() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5720: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5720() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5721: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5721() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5722: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5722() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5723: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5723() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5724: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5724() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5725: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5725() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5726: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5726() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5727: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5727() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5728: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5728() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5729: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5729() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5730: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5730() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5731: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5731() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5732: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5732() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5733: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5733() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5734: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5734() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5735: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5735() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5736: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5736() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5737: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5737() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5738: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5738() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5739: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5739() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5740: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5740() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5741: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5741() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5742: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5742() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5743: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5743() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5744: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5744() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5745: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5745() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5746: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5746() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5747: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5747() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5748: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5748() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5749: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5749() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5750: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5750() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5751: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5751() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5752: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5752() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5753: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5753() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5754: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5754() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5755: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5755() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5756: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5756() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5757: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5757() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5758: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5758() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5759: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5759() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5760: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5760() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5761: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5761() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5762: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5762() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5763: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5763() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5764: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5764() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5765: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5765() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5766: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5766() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5767: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5767() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5768: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5768() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5769: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5769() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5770: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5770() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5771: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5771() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5772: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5772() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5773: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5773() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5774: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5774() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5775: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5775() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5776: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5776() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5777: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5777() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5778: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5778() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5779: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5779() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5780: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5780() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5781: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5781() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5782: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5782() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5783: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5783() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5784: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5784() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5785: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5785() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5786: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5786() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5787: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5787() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5788: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5788() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5789: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5789() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5790: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5790() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5791: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5791() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5792: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5792() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5793: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5793() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5794: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5794() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5795: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5795() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5796: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5796() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5797: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5797() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5798: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5798() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5799: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5799() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5800: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5800() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5801: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5801() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5802: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5802() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5803: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5803() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5804: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5804() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5805: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5805() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5806: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5806() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5807: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5807() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5808: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5808() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5809: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5809() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5810: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5810() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5811: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5811() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5812: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5812() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5813: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5813() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5814: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5814() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5815: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5815() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5816: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5816() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5817: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5817() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5818: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5818() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5819: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5819() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5820: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5820() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5821: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5821() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5822: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5822() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5823: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5823() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5824: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5824() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5825: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5825() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5826: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5826() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5827: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5827() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5828: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5828() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5829: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5829() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5830: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5830() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5831: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5831() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5832: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5832() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5833: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5833() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5834: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5834() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5835: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5835() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5836: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5836() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5837: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5837() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5838: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5838() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5839: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5839() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5840: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5840() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5841: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5841() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5842: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5842() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5843: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5843() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5844: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5844() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5845: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5845() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5846: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5846() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5847: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5847() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5848: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5848() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5849: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5849() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5850: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5850() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5851: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5851() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5852: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5852() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5853: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5853() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5854: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5854() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5855: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5855() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5856: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5856() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5857: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5857() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5858: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5858() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5859: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5859() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5860: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5860() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5861: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5861() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5862: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5862() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5863: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5863() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5864: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5864() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5865: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5865() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5866: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5866() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5867: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5867() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5868: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5868() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5869: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5869() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5870: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5870() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5871: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5871() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5872: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5872() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5873: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5873() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5874: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5874() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5875: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5875() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5876: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5876() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5877: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5877() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5878: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5878() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5879: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5879() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5880: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5880() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5881: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5881() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5882: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5882() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5883: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5883() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5884: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5884() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5885: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5885() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5886: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5886() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5887: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5887() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5888: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5888() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5889: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5889() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5890: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5890() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5891: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5891() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5892: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5892() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5893: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5893() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5894: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5894() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5895: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5895() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5896: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5896() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5897: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5897() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5898: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5898() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5899: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5899() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5900: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5900() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5901: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5901() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5902: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5902() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5903: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5903() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5904: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5904() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5905: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5905() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5906: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5906() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5907: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5907() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5908: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5908() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5909: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5909() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5910: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5910() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5911: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5911() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5912: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5912() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5913: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5913() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5914: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5914() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5915: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5915() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5916: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5916() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5917: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5917() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5918: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5918() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5919: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5919() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5920: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5920() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5921: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5921() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5922: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5922() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5923: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5923() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5924: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5924() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5925: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5925() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5926: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5926() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5927: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5927() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5928: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5928() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5929: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5929() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5930: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5930() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5931: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5931() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5932: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5932() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5933: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5933() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5934: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5934() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5935: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5935() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5936: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5936() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5937: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5937() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5938: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5938() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5939: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5939() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5940: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5940() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5941: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5941() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5942: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5942() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5943: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5943() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5944: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5944() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5945: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5945() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5946: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5946() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5947: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5947() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5948: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5948() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5949: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5949() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5950: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5950() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5951: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5951() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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
	 * Caso de teste 5952: TIPO_TRANSMISSAODOACAO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5952() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAODOACAO, validacoes);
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