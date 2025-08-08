
/**
 * ApresentacaoAOFault.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

package novabase.itij.autoonline.ws.apresentacao;

public class ApresentacaoAOFault extends java.lang.Exception{
    
    /**
	 * 
	 */
	private static final long serialVersionUID = -7346874091243229465L;
	private novabase.itij.autoonline.ws.apresentacao.ApresentacaoAOException faultMessage;
    
    public ApresentacaoAOFault() {
        super("ApresentacaoAOFault");
    }
           
    public ApresentacaoAOFault(java.lang.String s) {
       super(s);
    }
    
    public ApresentacaoAOFault(java.lang.String s, java.lang.Throwable ex) {
      super(s, ex);
    }
    
    public void setFaultMessage(novabase.itij.autoonline.ws.apresentacao.ApresentacaoAOException msg){
       faultMessage = msg;
    }
    
    public novabase.itij.autoonline.ws.apresentacao.ApresentacaoAOException getFaultMessage(){
       return faultMessage;
    }
}
    