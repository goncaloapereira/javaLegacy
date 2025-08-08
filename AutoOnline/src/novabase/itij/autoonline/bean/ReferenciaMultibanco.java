/**
 * 
 */
package novabase.itij.autoonline.bean;

import java.io.Serializable;
import java.util.Date;

/**
 * @author NB15762
 *
 */
public class ReferenciaMultibanco implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4914590049931129769L;
	
	private String transactionId;
	private String entity;
	private String ref;
	private String value;
	private String limitDate;
	private String paymentDate;
	private Date paymentLimitDate;
	private String state;
	
	/**
	 * 
	 */
	public ReferenciaMultibanco() {
		
	}
	
	
	
	public String getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(String paymentDate) {
		this.paymentDate = paymentDate;
	}
	
	public Date getPaymentLimitDate() {
		return paymentLimitDate;
	}

	public void setPaymentLimitDate(Date paymentLimitDate) {
		this.paymentLimitDate = paymentLimitDate;
	}



	public String getState() {
		return state;
	}



	public void setState(String state) {
		this.state = state;
	}



	public String getTransactionId() {
		return transactionId;
	}


	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}


	public String getEntity() {
		return entity;
	}


	public void setEntity(String entity) {
		this.entity = entity;
	}


	public String getRef() {
		return ref;
	}


	public void setRef(String ref) {
		this.ref = ref;
	}


	public String getValue() {
		return value;
	}


	public void setValue(String value) {
		this.value = value;
	}


	public String getLimitDate() {
		return limitDate;
	}


	public void setLimitDate(String limitDate) {
		this.limitDate = limitDate;
	}

}
