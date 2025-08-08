/*
 * Copyright (c) 2012, Instituto das Tecnologias de Informação na Justiça. All rights reserved.
 * ITIJ PROPRIETARY/CONFIDENTIAL. Use is subject to license terms. 
 */
package novabase.itij.autoonline;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.data.VoPedidosRegisto;

import org.apache.cayenne.LifecycleListener;
import org.apache.cayenne.ObjectContext;
import org.apache.cayenne.access.DataContext;
import org.apache.log4j.Logger;

import autoonline.certificado.Certificado;

/**
 * @author henrique.s.fernandes
 */
public class AutoOnlineLifecycleLogger implements LifecycleListener {
	
	private static final Logger logger = Logger.getLogger(AutoOnlineLifecycleLogger.class);
	
	@Override
	public void postLoad(Object obj) {
		// no log
	}

	@Override
	public void postPersist(Object obj) {
		// no log
	}

	@Override
	public void postRemove(Object obj) {
		// no log
	}

	@Override
	public void postUpdate(Object obj) {
		// no log
	}

	@Override
	public void prePersist(Object obj) {
		// no log
	}

	@Override
	public void preRemove(Object obj) {
		// no log
	}

	@Override
	public void preUpdate(Object obj) {
		if(obj instanceof VoPedidosRegisto) {
			long start = System.currentTimeMillis();
			VoPedidosRegisto pedidoAlterado = (VoPedidosRegisto)obj;
			ObjectContext newContext = DataContext.createDataContext();
			VoPedidosRegisto pedidoOriginal = 
				(VoPedidosRegisto) newContext.localObject(pedidoAlterado.getObjectId(), null);
			String dadosPedidos = "pedido alterado: [" + obj + "] pedido original: ["+ pedidoOriginal +"]";
//			if(pedidoAlterado.getAlteradoEm() == null || pedidoAlterado.getAlteradoPor() == null ||
//					pedidoAlterado.getAlteradoEm().equals(pedidoOriginal.getAlteradoEm()) &&
//					pedidoAlterado.getAlteradoPor().equals(pedidoOriginal.getAlteradoPor())) {
//				logger.error("update sem informacao de auditoria. " + dadosPedidos , new Throwable());
//				//VoPedidosRegisto[] toInvalidate = {pedidoAlterado};
//				//DataContext.getThreadDataContext().invalidateObjects(Arrays.asList(toInvalidate));
//			}
			
			String oldValue = pedidoOriginal.getMatricula();
			String newValue = pedidoAlterado.getMatricula();
			if (newValue != null && !newValue.equals(oldValue) 
					|| newValue == null && oldValue != null) {
				logger.info("update ao campo Matricula. " + dadosPedidos);
			}
			oldValue = pedidoOriginal.getNumQuadro();
			newValue = pedidoAlterado.getNumQuadro();
			if (newValue != null && !newValue.equals(oldValue) 
					|| newValue == null && oldValue != null) {
				logger.info("update ao campo NumQuadro. " + dadosPedidos);
			}
			if (logger.isDebugEnabled()) {
				logger.debug("took " + (System.currentTimeMillis() - start) + " ms");
			}
		}
	}

}
