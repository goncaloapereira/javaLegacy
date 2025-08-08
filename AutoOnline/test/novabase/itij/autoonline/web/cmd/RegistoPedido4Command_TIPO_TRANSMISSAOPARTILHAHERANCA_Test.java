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
 * Casos de teste para a operação de registo de pedidos do TIPO_TRANSMISSAOPARTILHAHERANCA.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_TRANSMISSAOPARTILHAHERANCA_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 5953: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5953() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5954: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5954() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5955: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5955() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5956: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5956() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5957: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5957() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5958: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5958() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5959: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5959() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5960: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5960() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5961: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5961() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5962: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5962() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5963: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5963() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5964: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5964() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5965: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5965() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5966: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5966() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5967: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5967() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5968: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5968() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5969: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5969() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5970: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5970() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5971: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5971() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5972: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5972() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5973: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5973() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5974: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5974() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5975: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5975() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5976: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5976() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5977: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5977() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5978: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5978() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5979: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5979() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5980: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5980() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5981: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5981() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5982: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5982() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5983: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5983() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5984: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5984() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5985: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5985() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5986: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5986() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5987: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5987() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5988: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5988() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5989: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5989() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5990: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase5990() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5991: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase5991() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5992: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase5992() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5993: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase5993() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5994: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase5994() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5995: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase5995() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5996: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase5996() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5997: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase5997() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5998: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase5998() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 5999: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase5999() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6000: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6000() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6001: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6001() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6002: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6002() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6003: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6003() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6004: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6004() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6005: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6005() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6006: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6006() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6007: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6007() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6008: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6008() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6009: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6009() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6010: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6010() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6011: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6011() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6012: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6012() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6013: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6013() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6014: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6014() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6015: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6015() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6016: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6016() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6017: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6017() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6018: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6018() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6019: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6019() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6020: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6020() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6021: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6021() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6022: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6022() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6023: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6023() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6024: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6024() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6025: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6025() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6026: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6026() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6027: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6027() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6028: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6028() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6029: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6029() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6030: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6030() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6031: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6031() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6032: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6032() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6033: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6033() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6034: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6034() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6035: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6035() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6036: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6036() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6037: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6037() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6038: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6038() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6039: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6039() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6040: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6040() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6041: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6041() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6042: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6042() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6043: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6043() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6044: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6044() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6045: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6045() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6046: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6046() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6047: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6047() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6048: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6048() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6049: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6049() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6050: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6050() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6051: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6051() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6052: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6052() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6053: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6053() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6054: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6054() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6055: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6055() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6056: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6056() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6057: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6057() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6058: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6058() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6059: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6059() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6060: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6060() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6061: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6061() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6062: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6062() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6063: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6063() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6064: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6064() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6065: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6065() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6066: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6066() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6067: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6067() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6068: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6068() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6069: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6069() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6070: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6070() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6071: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6071() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6072: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6072() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6073: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6073() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6074: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6074() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6075: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6075() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6076: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6076() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6077: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6077() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6078: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6078() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6079: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6079() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6080: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6080() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6081: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6081() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6082: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6082() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6083: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6083() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6084: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6084() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6085: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6085() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6086: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6086() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6087: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6087() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6088: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6088() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6089: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6089() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6090: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6090() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6091: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6091() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6092: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6092() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6093: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6093() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6094: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6094() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6095: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6095() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6096: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6096() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6097: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6097() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6098: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6098() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6099: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6099() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6100: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6100() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6101: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6101() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6102: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6102() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6103: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6103() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6104: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6104() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6105: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6105() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6106: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6106() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6107: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6107() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6108: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6108() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6109: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6109() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6110: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6110() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6111: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6111() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6112: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6112() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6113: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6113() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6114: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6114() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6115: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6115() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6116: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6116() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6117: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6117() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6118: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6118() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6119: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6119() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6120: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6120() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6121: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6121() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6122: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6122() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6123: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6123() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6124: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6124() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6125: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6125() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6126: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6126() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6127: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6127() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6128: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6128() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6129: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6129() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6130: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6130() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6131: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6131() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6132: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6132() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6133: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6133() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6134: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6134() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6135: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6135() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6136: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6136() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6137: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6137() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6138: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6138() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6139: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6139() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6140: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6140() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6141: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6141() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6142: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6142() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6143: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6143() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6144: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6144() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6145: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6145() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6146: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6146() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6147: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6147() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6148: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6148() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6149: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6149() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6150: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6150() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6151: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6151() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6152: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6152() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6153: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6153() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6154: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6154() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6155: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6155() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6156: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6156() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6157: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6157() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6158: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6158() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6159: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6159() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6160: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6160() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6161: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6161() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6162: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6162() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6163: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6163() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6164: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6164() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6165: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6165() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6166: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6166() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6167: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6167() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6168: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6168() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6169: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6169() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6170: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6170() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6171: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6171() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6172: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6172() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6173: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6173() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6174: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6174() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6175: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6175() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6176: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6176() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6177: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6177() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6178: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6178() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6179: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6179() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6180: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6180() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6181: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6181() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6182: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6182() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6183: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6183() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6184: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6184() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6185: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6185() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6186: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6186() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6187: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6187() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6188: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6188() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6189: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6189() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6190: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6190() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6191: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6191() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6192: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6192() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6193: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6193() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6194: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6194() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6195: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6195() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6196: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6196() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6197: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6197() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6198: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6198() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6199: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6199() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6200: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6200() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6201: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6201() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6202: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6202() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6203: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6203() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6204: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6204() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6205: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6205() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6206: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6206() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6207: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6207() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6208: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6208() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6209: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6209() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6210: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6210() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6211: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6211() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6212: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6212() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6213: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6213() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6214: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6214() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6215: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6215() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6216: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6216() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6217: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6217() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6218: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6218() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6219: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6219() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6220: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6220() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6221: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6221() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6222: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6222() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6223: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6223() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6224: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6224() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6225: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6225() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6226: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6226() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6227: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6227() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6228: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6228() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6229: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6229() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6230: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6230() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6231: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6231() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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
	 * Caso de teste 6232: TIPO_TRANSMISSAOPARTILHAHERANCA
	 * Acto1 RTH (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6232() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA, validacoes);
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