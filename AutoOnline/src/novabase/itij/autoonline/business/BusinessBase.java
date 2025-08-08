/**
 * 
 */
package novabase.itij.autoonline.business;

import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.access.DataNode;
import org.apache.cayenne.dba.oracle.OraclePkGenerator;

/**
 * @author NB15762
 *
 */
public abstract class BusinessBase {

	protected DataContext ctx;
	protected Date now;
	protected String utilizador;
	
	/**
	 * 
	 */
	public BusinessBase() {
		try {
			this.ctx = DataContext.getThreadDataContext();
		} catch (Exception e) {
			this.ctx = DataContext.createDataContext();
		}

		Collection<DataNode> c = ctx.getParentDataDomain().getDataNodes();

		for (Iterator<DataNode> iterator = c.iterator(); iterator.hasNext();) {
			DataNode dataNode = (DataNode) iterator.next();

			((OraclePkGenerator) dataNode.getAdapter().getPkGenerator())
					.setPkCacheSize(1);
		}
		
		this.now = new Date();
	}
	
	public BusinessBase(String utilizador) {
		this();
		this.utilizador = utilizador;
	}
	
	public void commitChanges() {
		ctx.commitChanges();
	}
	
	public void rollbackChanges() {
		try {
			ctx.rollbackChanges();
		} catch (Exception e) {
			
		}
	}
	
	/**
	 * @return
	 */
	public static DataContext getDataContext() {
		DataContext dataContext = null;
		try {
			dataContext = DataContext.getThreadDataContext();
		} catch (Exception e) {
			dataContext = DataContext.createDataContext();
		}
		return dataContext;
	}

}
