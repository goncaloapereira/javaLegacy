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
 * Casos de teste para a operação de registo de pedidos do TIPO_HIPOTECAVOLUNTARIA.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_HIPOTECAVOLUNTARIA_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 4483: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4483() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4484: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4484() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4485: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4485() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4486: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4486() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4487: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4487() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4488: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4488() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4489: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4489() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4490: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4490() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4491: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4491() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4492: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4492() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4493: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4493() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4494: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4494() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4495: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4495() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4496: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4496() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4497: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4497() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4498: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4498() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4499: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4499() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4500: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4500() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4501: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4501() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4502: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4502() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4503: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4503() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4504: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4504() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4505: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4505() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4506: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4506() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4507: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4507() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4508: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4508() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4509: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4509() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4510: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4510() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4511: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4511() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4512: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4512() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4513: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4513() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4514: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4514() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4515: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4515() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4516: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4516() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4517: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4517() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4518: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4518() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4519: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4519() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4520: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4520() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4521: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4521() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4522: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4522() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4523: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4523() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4524: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4524() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4525: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4525() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4526: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4526() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4527: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4527() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4528: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4528() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4529: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4529() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4530: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4530() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4531: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4531() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4532: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4532() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4533: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4533() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4534: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4534() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4535: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4535() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4536: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4536() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4537: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4537() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4538: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4538() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4539: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4539() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4540: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4540() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4541: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4541() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4542: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4542() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4543: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4543() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4544: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4544() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4545: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4545() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4546: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4546() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4547: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4547() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4548: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4548() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4549: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4549() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4550: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4550() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4551: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4551() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4552: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4552() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4553: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4553() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4554: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4554() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4555: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4555() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4556: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4556() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4557: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4557() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4558: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4558() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4559: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4559() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4560: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4560() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4561: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4561() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4562: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4562() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4563: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4563() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4564: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4564() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4565: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4565() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4566: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4566() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4567: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4567() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4568: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4568() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4569: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4569() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4570: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4570() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4571: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4571() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4572: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4572() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4573: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4573() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4574: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4574() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4575: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4575() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4576: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4576() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4577: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4577() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4578: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4578() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4579: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4579() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4580: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4580() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4581: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4581() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4582: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4582() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4583: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4583() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4584: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4584() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4585: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4585() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4586: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4586() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4587: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4587() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4588: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4588() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4589: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4589() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4590: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4590() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4591: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4591() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4592: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4592() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4593: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4593() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4594: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4594() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4595: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4595() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4596: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4596() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4597: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4597() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4598: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4598() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4599: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4599() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4600: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4600() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4601: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4601() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4602: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4602() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4603: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4603() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4604: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4604() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4605: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4605() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4606: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4606() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4607: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4607() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4608: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4608() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4609: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4609() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4610: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4610() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4611: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4611() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4612: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4612() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4613: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4613() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4614: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4614() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4615: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4615() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4616: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4616() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4617: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4617() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4618: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4618() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4619: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4619() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4620: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4620() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4621: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4621() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4622: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4622() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4623: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4623() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4624: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4624() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4625: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4625() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4626: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4626() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4627: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4627() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4628: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4628() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4629: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4629() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4630: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4630() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4631: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4631() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4632: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4632() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4633: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4633() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4634: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4634() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4635: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4635() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4636: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4636() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4637: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4637() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4638: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4638() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4639: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4639() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4640: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4640() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4641: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4641() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4642: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4642() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4643: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4643() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4644: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4644() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4645: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4645() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4646: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4646() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4647: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4647() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4648: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4648() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4649: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4649() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4650: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4650() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4651: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4651() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4652: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4652() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4653: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4653() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4654: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4654() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4655: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4655() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4656: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4656() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4657: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4657() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4658: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4658() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4659: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4659() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4660: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4660() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4661: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4661() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4662: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4662() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4663: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4663() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4664: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4664() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4665: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4665() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4666: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4666() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4667: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4667() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4668: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4668() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4669: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4669() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4670: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4670() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4671: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4671() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4672: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4672() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4673: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4673() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4674: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4674() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4675: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4675() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4676: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4676() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4677: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4677() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4678: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4678() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4679: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4679() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4680: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4680() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4681: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4681() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4682: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4682() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4683: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4683() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4684: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4684() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4685: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4685() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4686: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4686() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4687: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4687() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4688: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4688() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4689: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4689() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4690: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4690() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4691: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4691() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4692: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4692() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4693: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4693() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4694: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4694() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4695: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4695() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4696: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4696() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4697: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4697() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4698: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4698() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4699: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4699() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4700: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4700() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4701: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4701() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4702: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4702() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4703: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4703() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4704: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4704() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4705: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4705() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4706: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4706() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4707: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4707() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4708: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4708() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4709: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4709() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4710: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4710() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4711: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4711() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4712: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4712() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4713: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4713() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4714: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4714() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4715: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4715() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4716: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4716() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4717: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4717() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4718: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4718() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4719: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4719() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4720: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4720() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4721: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4721() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4722: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4722() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4723: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4723() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4724: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4724() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4725: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4725() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4726: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4726() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4727: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4727() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4728: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4728() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4729: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4729() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4730: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4730() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4731: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4731() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4732: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4732() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4733: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4733() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4734: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4734() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4735: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4735() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4736: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4736() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4737: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4737() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4738: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4738() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4739: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4739() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4740: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4740() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4741: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4741() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4742: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4742() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4743: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4743() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4744: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4744() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4745: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4745() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4746: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4746() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4747: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4747() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4748: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4748() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4749: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4749() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4750: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4750() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4751: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4751() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4752: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4752() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4753: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4753() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4754: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4754() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4755: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4755() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4756: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4756() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4757: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4757() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4758: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4758() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4759: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4759() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4760: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4760() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4761: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4761() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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
	 * Caso de teste 4762: TIPO_HIPOTECAVOLUNTARIA
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4762() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA, validacoes);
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