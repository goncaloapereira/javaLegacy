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
 * Casos de teste para a operação de registo de pedidos do TIPO_TRANSMISSAOPARTILHADIVORCIO.
 *  
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
public class RegistoPedido4Command_TIPO_TRANSMISSAOPARTILHADIVORCIO_Test extends RegistoPedido4CommandTestBase {

	/**
	 * Caso de teste 6233: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6233() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6234: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6234() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6235: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6235() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6236: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6236() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6237: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6237() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6238: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6238() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6239: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6239() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6240: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6240() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6241: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6241() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6242: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6242() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6243: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6243() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6244: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6244() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6245: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6245() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6246: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6246() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6247: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6247() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6248: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6248() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6249: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6249() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6250: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6250() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6251: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6251() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6252: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6252() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6253: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6253() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6254: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6254() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6255: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6255() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6256: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6256() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6257: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6257() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6258: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6258() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6259: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6259() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6260: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6260() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6261: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6261() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6262: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6262() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6263: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6263() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6264: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6264() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6265: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6265() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6266: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6266() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6267: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6267() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6268: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6268() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6269: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6269() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6270: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6270() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6271: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6271() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6272: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 0.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6272() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6273: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6273() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6274: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6274() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6275: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6275() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6276: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6276() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6277: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6277() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6278: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6278() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6279: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6279() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6280: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6280() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6281: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6281() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6282: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6282() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6283: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6283() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6284: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6284() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6285: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6285() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6286: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6286() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6287: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6287() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6288: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6288() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6289: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6289() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6290: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6290() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6291: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6291() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6292: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6292() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6293: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6293() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6294: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6294() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6295: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6295() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6296: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6296() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6297: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6297() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6298: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6298() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6299: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6299() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6300: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6300() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6301: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6301() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6302: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6302() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6303: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6303() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6304: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6304() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6305: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6305() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6306: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6306() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6307: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6307() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6308: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6308() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6309: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6309() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6310: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6310() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6311: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6311() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6312: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6312() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6313: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6313() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6314: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6314() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6315: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6315() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6316: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6316() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6317: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6317() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6318: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6318() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6319: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6319() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6320: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6320() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6321: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6321() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6322: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6322() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6323: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6323() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6324: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6324() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6325: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6325() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6326: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6326() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6327: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6327() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6328: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6328() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6329: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6329() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6330: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6330() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6331: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6331() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6332: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6332() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6333: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6333() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6334: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6334() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6335: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6335() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6336: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6336() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6337: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6337() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6338: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6338() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6339: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6339() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6340: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6340() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6341: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6341() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6342: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6342() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6343: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6343() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6344: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6344() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6345: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6345() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6346: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6346() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6347: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6347() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6348: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6348() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6349: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6349() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6350: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6350() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6351: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6351() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6352: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6352() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6353: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6353() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6354: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6354() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6355: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6355() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6356: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6356() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6357: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6357() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6358: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6358() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6359: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6359() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6360: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6360() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6361: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6361() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6362: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6362() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6363: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6363() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6364: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6364() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6365: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6365() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6366: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6366() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6367: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6367() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6368: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6368() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6369: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6369() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6370: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6370() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6371: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6371() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6372: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6372() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6373: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6373() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6374: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6374() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6375: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6375() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6376: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6376() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6377: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6377() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6378: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6378() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6379: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6379() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6380: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6380() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6381: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6381() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6382: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6382() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6383: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6383() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6384: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6384() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6385: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6385() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6386: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6386() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6387: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6387() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6388: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6388() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6389: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6389() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6390: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6390() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6391: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6391() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6392: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6392() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6393: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6393() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6394: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6394() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6395: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6395() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6396: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6396() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6397: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6397() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6398: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6398() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6399: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6399() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6400: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6400() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6401: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6401() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6402: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6402() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6403: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6403() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6404: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6404() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6405: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6405() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6406: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6406() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6407: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6407() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6408: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6408() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6409: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6409() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6410: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6410() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6411: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6411() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6412: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6412() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6413: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6413() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6414: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6414() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6415: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6415() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6416: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6416() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6417: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6417() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6418: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6418() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6419: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6419() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6420: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6420() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6421: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6421() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6422: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 26.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6422() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6423: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6423() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6424: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6424() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6425: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6425() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6426: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6426() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6427: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6427() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6428: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6428() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6429: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6429() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6430: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6430() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6431: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6431() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6432: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 8.00, isento S, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6432() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6433: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6433() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6434: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6434() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6435: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6435() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6436: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6436() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6437: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6437() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6438: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6438() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6439: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6439() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6440: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6440() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6441: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6441() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6442: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6442() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6443: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6443() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6444: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6444() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6445: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6445() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6446: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6446() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6447: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6447() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6448: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6448() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6449: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6449() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6450: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6450() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6451: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6451() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6452: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6452() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6453: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6453() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6454: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6454() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6455: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6455() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6456: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6456() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6457: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6457() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6458: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6458() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6459: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6459() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6460: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6460() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6461: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6461() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6462: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6462() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6463: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6463() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6464: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6464() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6465: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6465() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6466: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6466() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6467: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6467() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6468: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6468() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6469: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6469() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6470: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6470() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6471: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6471() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6472: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6472() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6473: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6473() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6474: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6474() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6475: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6475() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6476: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6476() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6477: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6477() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6478: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6478() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6479: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6479() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6480: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6480() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6481: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6481() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6482: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6482() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6483: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6483() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6484: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6484() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6485: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6485() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6486: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6486() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6487: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6487() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6488: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6488() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6489: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6489() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6490: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6490() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6491: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6491() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6492: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6492() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6493: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6493() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6494: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6494() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6495: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6495() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6496: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6496() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6497: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6497() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6498: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6498() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6499: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6499() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6500: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6500() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6501: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6501() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6502: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 65.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6502() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6503: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 0)
	 */
	@Test
	public void testExecuteCase6503() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6504: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 1)
	 */
	@Test
	public void testExecuteCase6504() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6505: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 2)
	 */
	@Test
	public void testExecuteCase6505() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6506: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 3)
	 */
	@Test
	public void testExecuteCase6506() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6507: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 29)
	 */
	@Test
	public void testExecuteCase6507() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6508: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 30)
	 */
	@Test
	public void testExecuteCase6508() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6509: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 31)
	 */
	@Test
	public void testExecuteCase6509() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6510: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 59)
	 */
	@Test
	public void testExecuteCase6510() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6511: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 60)
	 */
	@Test
	public void testExecuteCase6511() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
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
	 * Caso de teste 6512: TIPO_TRANSMISSAOPARTILHADIVORCIO
	 * Acto1 RT (emolumento: 20.00, isento N, dias para submissão do pedido: 61)
	 */
	@Test
	public void testExecuteCase6512() {
		// Set Input
		prepareValidacoesTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, validacoes);
		prepare(pedido).emolumento(20.00D).isento("N").diasParaSubmissao(61);
		// Call
		mockInvocation();
		RegistoPedido4Command.execute(request, response);
		// Assert Output
		assertEquals(10.00D, pedido.getValorAgravamento(), 0D);
		assertEquals(-4.50D, pedido.getValorReducao(), 0D);
		assertEquals(25.50D, pedido.getValorTotal(), 0D);
	}
	
}