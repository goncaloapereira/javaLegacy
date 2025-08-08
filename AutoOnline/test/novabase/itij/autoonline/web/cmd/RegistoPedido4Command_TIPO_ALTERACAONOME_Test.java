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
 * Casos de teste para a operação de registo de pedidos do TIPO_ALTERACAONOME.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_ALTERACAONOME_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 2523: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2523() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2524: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2524() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2525: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2525() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2526: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2526() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2527: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2527() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2528: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2528() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2529: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2529() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2530: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2530() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2531: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2531() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2532: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2532() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2533: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2533() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2534: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2534() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2535: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2535() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2536: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2536() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2537: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2537() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2538: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2538() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2539: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2539() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2540: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2540() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2541: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2541() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2542: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2542() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2543: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2543() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2544: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2544() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2545: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2545() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2546: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2546() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2547: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2547() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2548: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2548() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2549: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2549() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2550: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2550() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2551: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2551() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2552: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2552() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2553: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2553() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2554: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2554() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2555: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2555() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2556: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2556() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2557: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2557() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2558: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2558() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2559: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2559() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2560: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2560() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2561: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2561() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2562: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2562() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2563: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2563() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2564: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2564() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2565: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2565() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2566: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2566() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2567: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2567() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2568: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2568() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2569: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2569() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2570: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2570() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2571: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2571() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2572: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2572() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2573: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2573() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2574: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2574() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2575: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2575() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2576: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2576() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2577: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2577() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2578: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2578() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2579: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2579() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2580: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2580() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2581: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2581() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2582: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2582() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2583: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2583() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2584: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2584() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2585: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2585() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2586: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2586() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2587: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2587() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2588: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2588() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2589: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2589() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2590: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2590() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2591: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2591() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2592: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2592() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2593: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2593() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2594: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2594() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2595: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2595() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2596: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2596() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2597: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2597() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2598: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2598() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2599: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2599() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2600: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2600() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2601: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2601() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2602: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2602() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2603: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2603() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2604: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2604() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2605: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2605() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2606: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2606() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2607: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2607() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2608: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2608() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2609: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2609() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2610: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2610() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2611: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2611() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2612: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2612() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2613: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2613() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2614: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2614() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2615: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2615() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2616: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2616() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2617: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2617() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2618: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2618() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2619: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2619() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2620: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2620() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2621: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2621() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2622: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2622() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2623: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2623() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2624: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2624() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2625: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2625() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2626: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2626() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2627: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2627() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2628: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2628() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2629: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2629() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2630: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2630() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2631: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2631() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2632: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2632() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2633: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2633() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2634: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2634() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2635: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2635() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2636: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2636() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2637: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2637() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2638: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2638() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2639: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2639() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2640: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2640() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2641: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2641() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2642: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2642() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2643: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2643() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2644: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2644() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2645: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2645() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2646: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2646() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2647: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2647() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2648: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2648() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2649: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2649() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2650: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2650() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2651: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2651() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2652: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2652() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2653: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2653() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2654: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2654() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2655: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2655() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2656: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2656() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2657: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2657() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2658: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2658() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2659: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2659() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2660: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2660() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2661: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2661() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2662: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2662() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2663: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2663() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2664: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2664() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2665: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2665() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2666: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2666() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2667: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2667() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2668: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2668() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2669: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2669() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2670: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2670() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2671: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2671() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2672: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2672() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2673: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2673() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2674: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2674() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2675: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2675() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2676: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2676() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2677: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2677() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2678: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2678() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2679: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2679() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2680: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2680() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2681: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2681() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2682: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2682() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2683: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2683() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2684: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2684() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2685: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2685() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2686: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2686() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2687: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2687() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2688: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2688() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2689: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2689() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2690: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2690() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2691: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2691() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2692: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2692() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2693: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2693() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2694: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2694() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2695: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2695() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2696: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2696() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2697: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2697() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2698: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2698() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2699: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2699() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2700: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2700() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2701: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2701() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2702: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2702() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2703: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2703() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2704: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2704() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2705: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2705() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2706: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2706() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2707: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2707() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2708: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2708() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2709: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2709() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2710: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2710() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2711: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2711() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2712: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2712() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2713: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2713() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2714: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2714() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2715: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2715() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2716: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2716() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2717: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2717() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2718: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2718() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2719: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2719() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2720: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2720() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2721: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2721() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2722: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2722() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2723: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2723() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2724: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2724() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2725: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2725() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2726: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2726() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2727: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2727() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2728: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2728() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2729: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2729() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2730: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2730() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2731: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2731() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2732: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2732() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2733: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2733() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2734: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2734() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2735: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2735() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2736: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2736() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2737: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2737() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2738: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2738() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2739: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2739() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2740: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2740() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2741: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2741() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2742: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2742() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2743: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2743() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2744: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2744() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2745: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2745() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2746: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2746() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2747: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2747() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2748: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2748() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2749: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2749() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2750: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2750() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2751: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2751() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2752: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2752() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2753: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2753() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2754: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2754() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2755: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2755() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2756: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2756() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2757: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2757() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2758: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2758() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2759: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2759() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2760: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2760() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2761: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2761() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2762: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2762() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2763: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2763() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2764: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2764() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2765: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2765() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2766: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2766() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2767: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2767() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2768: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2768() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2769: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2769() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2770: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2770() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2771: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2771() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2772: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2772() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2773: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2773() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2774: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2774() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2775: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2775() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2776: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2776() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2777: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2777() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2778: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2778() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2779: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2779() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2780: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2780() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2781: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2781() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2782: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2782() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2783: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2783() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2784: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2784() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2785: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2785() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2786: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2786() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2787: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2787() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2788: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2788() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2789: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2789() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2790: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2790() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2791: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2791() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2792: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2792() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2793: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2793() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2794: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2794() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2795: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2795() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2796: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2796() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2797: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2797() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2798: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2798() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2799: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2799() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2800: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2800() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2801: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2801() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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
	 * Caso de teste 2802: TIPO_ALTERACAONOME
	 * Acto1 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2802() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME, validacoes);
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