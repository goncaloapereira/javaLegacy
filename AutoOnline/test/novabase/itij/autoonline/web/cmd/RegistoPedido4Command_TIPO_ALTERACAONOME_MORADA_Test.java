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
 * Casos de teste para a operação de registo de pedidos do TIPO_ALTERACAONOME_MORADA.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_ALTERACAONOME_MORADA_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 2243: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2243() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2244: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2244() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2245: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2245() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2246: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2246() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2247: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2247() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2248: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2248() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2249: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2249() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2250: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2250() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2251: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2251() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2252: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2252() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2253: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2253() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2254: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2254() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2255: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2255() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2256: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2256() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2257: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2257() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2258: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2258() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2259: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2259() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2260: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2260() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2261: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2261() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2262: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2262() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2263: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2263() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2264: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2264() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2265: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2265() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2266: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2266() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2267: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2267() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2268: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2268() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2269: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2269() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2270: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2270() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2271: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2271() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2272: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2272() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2273: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2273() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2274: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2274() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2275: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2275() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2276: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2276() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2277: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2277() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2278: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2278() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2279: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2279() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2280: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2280() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2281: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2281() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2282: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2282() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(0.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(0.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(0.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2283: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2283() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2284: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2284() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2285: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2285() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2286: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2286() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2287: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2287() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2288: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2288() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2289: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2289() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2290: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2290() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2291: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2291() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2292: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2292() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2293: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2293() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2294: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2294() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2295: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2295() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2296: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2296() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2297: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2297() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2298: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2298() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2299: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2299() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2300: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2300() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2301: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2301() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2302: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2302() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2303: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2303() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2304: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2304() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2305: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2305() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2306: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2306() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2307: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2307() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2308: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2308() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2309: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2309() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2310: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2310() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2311: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2311() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2312: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2312() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2313: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2313() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2314: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2314() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2315: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2315() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2316: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2316() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2317: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2317() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2318: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2318() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2319: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2319() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2320: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2320() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2321: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2321() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(8.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(8.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2322: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2322() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(8.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(4.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2323: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2323() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2324: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2324() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2325: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2325() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2326: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2326() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2327: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2327() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2328: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2328() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2329: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2329() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2330: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2330() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2331: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2331() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2332: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2332() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2333: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2333() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2334: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2334() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2335: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2335() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2336: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2336() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2337: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2337() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2338: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2338() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2339: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2339() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2340: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2340() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2341: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2341() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2342: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2342() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2343: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2343() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2344: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2344() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2345: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2345() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2346: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2346() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2347: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2347() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2348: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2348() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2349: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2349() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2350: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2350() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2351: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2351() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2352: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2352() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2353: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2353() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2354: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2354() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2355: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2355() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2356: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2356() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2357: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2357() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2358: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2358() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2359: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2359() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2360: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2360() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2361: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2361() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2362: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2362() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2363: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2363() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2364: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2364() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2365: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2365() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2366: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2366() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2367: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2367() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2368: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2368() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2369: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2369() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2370: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2370() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2371: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2371() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2372: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2372() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2373: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2373() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2374: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2374() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2375: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2375() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2376: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2376() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2377: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2377() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2378: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2378() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2379: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2379() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2380: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2380() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2381: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2381() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2382: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2382() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2383: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2383() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2384: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2384() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2385: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2385() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2386: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2386() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2387: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2387() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2388: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2388() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2389: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2389() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2390: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2390() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2391: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2391() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2392: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2392() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2393: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2393() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2394: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2394() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2395: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2395() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2396: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2396() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2397: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2397() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2398: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2398() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2399: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2399() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2400: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2400() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2401: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2401() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-3.00D, pedido.getValorReducao(), 0D);
		assertEquals(17.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(17.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2402: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2402() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2403: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2403() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2404: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2404() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2405: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2405() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2406: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2406() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2407: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2407() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2408: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2408() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2409: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2409() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2410: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2410() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2411: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2411() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2412: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2412() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(6.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(18.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(18.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2413: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2413() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2414: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2414() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2415: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2415() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2416: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2416() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2417: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2417() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2418: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2418() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2419: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2419() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2420: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2420() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2421: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2421() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2422: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2422() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(6.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(18.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(18.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2423: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2423() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2424: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2424() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2425: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2425() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2426: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2426() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2427: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2427() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2428: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2428() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2429: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2429() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2430: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2430() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2431: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2431() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2432: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2432() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(6.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(18.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(18.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2433: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2433() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(0);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2434: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2434() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(1);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2435: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2435() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(2);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2436: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2436() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(3);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2437: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2437() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(29);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2438: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2438() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(30);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2439: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2439() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(31);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2440: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2440() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(59);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2441: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2441() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(60);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(12.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(12.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2442: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 12.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2442() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(12.00D).isento("S").diasParaSubmissao(61);
		prepare(pedido2).emolumento(12.00D).isento("S").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(6.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-0.00D, pedido.getValorReducao(), 0D);
		assertEquals(18.00D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(18.00D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2443: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2443() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2444: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2444() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2445: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2445() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2446: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2446() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2447: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2447() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2448: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2448() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2449: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2449() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2450: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2450() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2451: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2451() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2452: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2452() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2453: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2453() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2454: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2454() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2455: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2455() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2456: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2456() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2457: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2457() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2458: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2458() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2459: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2459() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2460: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2460() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2461: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2461() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2462: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2462() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2463: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2463() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2464: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2464() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2465: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2465() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2466: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2466() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2467: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2467() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2468: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2468() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2469: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2469() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2470: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2470() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2471: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2471() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2472: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2472() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2473: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2473() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2474: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2474() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2475: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2475() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2476: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2476() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2477: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2477() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2478: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2478() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2479: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2479() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2480: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2480() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2481: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2481() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2482: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2482() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2483: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2483() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2484: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2484() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2485: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2485() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2486: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2486() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2487: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2487() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2488: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2488() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2489: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2489() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2490: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2490() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2491: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2491() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2492: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2492() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2493: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2493() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2494: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2494() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2495: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2495() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2496: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2496() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2497: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2497() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2498: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2498() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2499: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2499() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2500: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2500() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2501: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2501() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2502: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2502() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2503: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2503() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2504: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2504() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2505: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2505() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2506: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2506() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2507: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2507() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2508: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2508() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2509: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2509() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2510: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2510() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2511: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2511() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2512: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2512() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2513: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase2513() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(0);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2514: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase2514() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(1);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2515: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase2515() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(2);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2516: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase2516() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(3);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2517: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase2517() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(29);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2518: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase2518() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(30);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2519: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase2519() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(31);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2520: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase2520() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(59);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2521: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase2521() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(60);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(0.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(25.50D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
	/**
	 * Caso de teste 2522: TIPO_ALTERACAONOME_MORADA
	 * Acto1 RAM (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 * Acto2 RAN (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase2522() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_ALTERACAONOME_MORADA, validacoes);
		prepare(pedido).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		prepare(pedido2).emolumento(30.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(15.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-6.80D, pedido.getValorReducao(), 0D);
		assertEquals(38.20D, pedido.getValorTotal(), 0D);
		assertEquals(0.00D, pedido2.getValorTotal(), 0D);
		assertEquals(38.20D, Utils.roundToDecimals(pedido.getValorTotal() + pedido2.getValorTotal(),2), 0D);
	}
	
}