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
 * Casos de teste para a operação de registo de pedidos do TIPO_HIPOTECALEGAL.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_HIPOTECALEGAL_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 3923: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3923() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3924: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3924() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3925: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3925() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3926: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3926() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3927: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3927() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3928: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3928() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3929: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3929() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3930: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3930() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3931: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3931() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3932: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3932() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3933: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3933() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3934: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3934() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3935: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3935() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3936: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3936() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3937: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3937() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3938: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3938() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3939: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3939() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3940: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3940() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3941: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3941() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3942: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3942() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3943: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3943() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3944: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3944() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3945: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3945() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3946: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3946() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3947: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3947() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3948: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3948() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3949: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3949() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3950: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3950() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3951: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3951() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3952: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3952() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3953: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3953() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3954: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3954() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3955: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3955() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3956: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3956() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3957: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3957() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3958: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3958() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3959: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3959() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3960: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3960() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3961: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3961() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3962: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3962() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3963: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3963() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3964: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3964() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3965: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3965() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3966: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3966() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3967: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3967() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3968: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3968() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3969: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3969() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3970: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3970() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3971: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3971() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3972: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3972() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3973: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3973() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3974: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3974() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3975: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3975() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3976: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3976() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3977: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3977() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3978: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3978() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3979: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3979() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3980: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3980() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3981: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3981() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3982: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3982() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3983: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3983() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3984: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3984() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3985: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3985() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3986: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3986() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3987: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3987() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3988: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3988() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3989: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3989() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3990: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase3990() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3991: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase3991() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3992: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase3992() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3993: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase3993() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3994: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase3994() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3995: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase3995() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3996: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase3996() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3997: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase3997() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3998: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase3998() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 3999: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase3999() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4000: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4000() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4001: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4001() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4002: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4002() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4003: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4003() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4004: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4004() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4005: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4005() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4006: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4006() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4007: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4007() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4008: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4008() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4009: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4009() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4010: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4010() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4011: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4011() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4012: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4012() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4013: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4013() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4014: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4014() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4015: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4015() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4016: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4016() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4017: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4017() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4018: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4018() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4019: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4019() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4020: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4020() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4021: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4021() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4022: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4022() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4023: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4023() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4024: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4024() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4025: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4025() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4026: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4026() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4027: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4027() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4028: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4028() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4029: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4029() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4030: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4030() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4031: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4031() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4032: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4032() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4033: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4033() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4034: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4034() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4035: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4035() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4036: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4036() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4037: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4037() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4038: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4038() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4039: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4039() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4040: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4040() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4041: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4041() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4042: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4042() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4043: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4043() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4044: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4044() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4045: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4045() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4046: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4046() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4047: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4047() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4048: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4048() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4049: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4049() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4050: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4050() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4051: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4051() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4052: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4052() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4053: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4053() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4054: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4054() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4055: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4055() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4056: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4056() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4057: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4057() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4058: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4058() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4059: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4059() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4060: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4060() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4061: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4061() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4062: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4062() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4063: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4063() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4064: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4064() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4065: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4065() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4066: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4066() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4067: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4067() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4068: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4068() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4069: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4069() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4070: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4070() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4071: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4071() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4072: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4072() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4073: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4073() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4074: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4074() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4075: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4075() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4076: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4076() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4077: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4077() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4078: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4078() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4079: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4079() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4080: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4080() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4081: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4081() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4082: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4082() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4083: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4083() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4084: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4084() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4085: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4085() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4086: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4086() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4087: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4087() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4088: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4088() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4089: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4089() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4090: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4090() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4091: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4091() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4092: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4092() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4093: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4093() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4094: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4094() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4095: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4095() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4096: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4096() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4097: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4097() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4098: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4098() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4099: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4099() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4100: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4100() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4101: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4101() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4102: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4102() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4103: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4103() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4104: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4104() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4105: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4105() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4106: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4106() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4107: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4107() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4108: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4108() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4109: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4109() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4110: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4110() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4111: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4111() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4112: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4112() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4113: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4113() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4114: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4114() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4115: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4115() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4116: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4116() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4117: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4117() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4118: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4118() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4119: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4119() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4120: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4120() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4121: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4121() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4122: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 24.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4122() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4123: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4123() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4124: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4124() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4125: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4125() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4126: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4126() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4127: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4127() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4128: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4128() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4129: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4129() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4130: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4130() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4131: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4131() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4132: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4132() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4133: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4133() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4134: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4134() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4135: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4135() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4136: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4136() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4137: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4137() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4138: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4138() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4139: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4139() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4140: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4140() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4141: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4141() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4142: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4142() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4143: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4143() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4144: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4144() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4145: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4145() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4146: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4146() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4147: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4147() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4148: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4148() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4149: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4149() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4150: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4150() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4151: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4151() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4152: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4152() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4153: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4153() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4154: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4154() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4155: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4155() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4156: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4156() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4157: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4157() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4158: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4158() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4159: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4159() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4160: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4160() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4161: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4161() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4162: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4162() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4163: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4163() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4164: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4164() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4165: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4165() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4166: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4166() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4167: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4167() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4168: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4168() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4169: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4169() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4170: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4170() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4171: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4171() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4172: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4172() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4173: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4173() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4174: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4174() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4175: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4175() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4176: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4176() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4177: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4177() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4178: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4178() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4179: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4179() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4180: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4180() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4181: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4181() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4182: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4182() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4183: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4183() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4184: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4184() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4185: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4185() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4186: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4186() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4187: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4187() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4188: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4188() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4189: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4189() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4190: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4190() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4191: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4191() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4192: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4192() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4193: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase4193() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4194: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase4194() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4195: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase4195() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4196: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase4196() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4197: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase4197() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4198: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase4198() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4199: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase4199() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4200: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase4200() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4201: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase4201() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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
	 * Caso de teste 4202: TIPO_HIPOTECALEGAL
	 * Acto1 HI (emolumento: 60.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase4202() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_HIPOTECALEGAL, validacoes);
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