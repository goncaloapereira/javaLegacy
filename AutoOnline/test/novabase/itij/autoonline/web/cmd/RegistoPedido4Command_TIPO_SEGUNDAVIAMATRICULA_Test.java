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
 * Casos de teste para a operação de registo de pedidos do TIPO_SEGUNDAVIAMATRICULA.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_SEGUNDAVIAMATRICULA_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 6513: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6513() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6514: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6514() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6515: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6515() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6516: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6516() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6517: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6517() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6518: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6518() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6519: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6519() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6520: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6520() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6521: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6521() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6522: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6522() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6523: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6523() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6524: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6524() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6525: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6525() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6526: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6526() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6527: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6527() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6528: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6528() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6529: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6529() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6530: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6530() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6531: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6531() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6532: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6532() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6533: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6533() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6534: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6534() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6535: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6535() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6536: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6536() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6537: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6537() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6538: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6538() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6539: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6539() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6540: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6540() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6541: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6541() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6542: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6542() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6543: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6543() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6544: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6544() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6545: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6545() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6546: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6546() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6547: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6547() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6548: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6548() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6549: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6549() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6550: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6550() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6551: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6551() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6552: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6552() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6553: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6553() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6554: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6554() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6555: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6555() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6556: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6556() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6557: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6557() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6558: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6558() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6559: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6559() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6560: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6560() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6561: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6561() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6562: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6562() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6563: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6563() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6564: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6564() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6565: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6565() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6566: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6566() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6567: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6567() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6568: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6568() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6569: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6569() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6570: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6570() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6571: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6571() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6572: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6572() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6573: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6573() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6574: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6574() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6575: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6575() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6576: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6576() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6577: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6577() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6578: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6578() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6579: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6579() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6580: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6580() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6581: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6581() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6582: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6582() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6583: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6583() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6584: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6584() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6585: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6585() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6586: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6586() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6587: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6587() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6588: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6588() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6589: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6589() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6590: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6590() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6591: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6591() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6592: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6592() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6593: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6593() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6594: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6594() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6595: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6595() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6596: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6596() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6597: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6597() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6598: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6598() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6599: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6599() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6600: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6600() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6601: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6601() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6602: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6602() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6603: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6603() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6604: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6604() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6605: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6605() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6606: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6606() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6607: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6607() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6608: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6608() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6609: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6609() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6610: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6610() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6611: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6611() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6612: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6612() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6613: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6613() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6614: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6614() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6615: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6615() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6616: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6616() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6617: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6617() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6618: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6618() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6619: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6619() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6620: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6620() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6621: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6621() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6622: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6622() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6623: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6623() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6624: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6624() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6625: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6625() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6626: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6626() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6627: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6627() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6628: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6628() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6629: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6629() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6630: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6630() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6631: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6631() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6632: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6632() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6633: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6633() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6634: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6634() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6635: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6635() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6636: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6636() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6637: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6637() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6638: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6638() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6639: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6639() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6640: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6640() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6641: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6641() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6642: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6642() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6643: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6643() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6644: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6644() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6645: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6645() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6646: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6646() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6647: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6647() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6648: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6648() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6649: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6649() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6650: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6650() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6651: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6651() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6652: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6652() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6653: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6653() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6654: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6654() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6655: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6655() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6656: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6656() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6657: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6657() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6658: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6658() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6659: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6659() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6660: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6660() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6661: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6661() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6662: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6662() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6663: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6663() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6664: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6664() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6665: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6665() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6666: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6666() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6667: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6667() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6668: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6668() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6669: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6669() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6670: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6670() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6671: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6671() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6672: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6672() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6673: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6673() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6674: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6674() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6675: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6675() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6676: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6676() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6677: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6677() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6678: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6678() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6679: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6679() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6680: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6680() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6681: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6681() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6682: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6682() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6683: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6683() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6684: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6684() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6685: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6685() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6686: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6686() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6687: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6687() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6688: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6688() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6689: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6689() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6690: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6690() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6691: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6691() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6692: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6692() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6693: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6693() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6694: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6694() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6695: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6695() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6696: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6696() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6697: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6697() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6698: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6698() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6699: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6699() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6700: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6700() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6701: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6701() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6702: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6702() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6703: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6703() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6704: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6704() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6705: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6705() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6706: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6706() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6707: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6707() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6708: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6708() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6709: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6709() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6710: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6710() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6711: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6711() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6712: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6712() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6713: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6713() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6714: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6714() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6715: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6715() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6716: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6716() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6717: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6717() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6718: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6718() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6719: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6719() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6720: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6720() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6721: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6721() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6722: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6722() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6723: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6723() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6724: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6724() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6725: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6725() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6726: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6726() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6727: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6727() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6728: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6728() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6729: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6729() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6730: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6730() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6731: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6731() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6732: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6732() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6733: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6733() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6734: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6734() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6735: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6735() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6736: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6736() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6737: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6737() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6738: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6738() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6739: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6739() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6740: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6740() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6741: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6741() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6742: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6742() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6743: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6743() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6744: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6744() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6745: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6745() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6746: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6746() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6747: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6747() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6748: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6748() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6749: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6749() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6750: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6750() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6751: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6751() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6752: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6752() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6753: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6753() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6754: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6754() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6755: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6755() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6756: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6756() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6757: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6757() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6758: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6758() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6759: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6759() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6760: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6760() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6761: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6761() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6762: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6762() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6763: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6763() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6764: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6764() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6765: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6765() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6766: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6766() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6767: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6767() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6768: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6768() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6769: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6769() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6770: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6770() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6771: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6771() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6772: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6772() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6773: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6773() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6774: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6774() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6775: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6775() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6776: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6776() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6777: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6777() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6778: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6778() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6779: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6779() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6780: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6780() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6781: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6781() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6782: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6782() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6783: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6783() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6784: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6784() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6785: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6785() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6786: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6786() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6787: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6787() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6788: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6788() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6789: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6789() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6790: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6790() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6791: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6791() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6792: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6792() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6793: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6793() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6794: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6794() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6795: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6795() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6796: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6796() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6797: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6797() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6798: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6798() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6799: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6799() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6800: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6800() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6801: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6801() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6802: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6802() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6803: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6803() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6804: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6804() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6805: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6805() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6806: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6806() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6807: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6807() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6808: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6808() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6809: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6809() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6810: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6810() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6811: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6811() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6812: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6812() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6813: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6813() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6814: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6814() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6815: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6815() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6816: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6816() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6817: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6817() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6818: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6818() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6819: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6819() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6820: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6820() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6821: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6821() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6822: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6822() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6823: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6823() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6824: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6824() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6825: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6825() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6826: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6826() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6827: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6827() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6828: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6828() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6829: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6829() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6830: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6830() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6831: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6831() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6832: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6832() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6833: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6833() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6834: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6834() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6835: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6835() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6836: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6836() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6837: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6837() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6838: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6838() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6839: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6839() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6840: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6840() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6841: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6841() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6842: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6842() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6843: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6843() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6844: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6844() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6845: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6845() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6846: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6846() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6847: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6847() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6848: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6848() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6849: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6849() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6850: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6850() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6851: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6851() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6852: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6852() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6853: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6853() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6854: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6854() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6855: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6855() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6856: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6856() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6857: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6857() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6858: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6858() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6859: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6859() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6860: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6860() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6861: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6861() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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
	 * Caso de teste 6862: TIPO_SEGUNDAVIAMATRICULA
	 * Acto1 ET (emolumento: 30.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6862() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA, validacoes);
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