
/**
 * RAObterEstadoOrdemEmissaoFault_1.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

package novabase.itij.autoonline.ws.estadoemissao;

public class RAObterEstadoOrdemEmissaoFault_1 extends java.lang.Exception{
    
    /**
	 * 
	 */
	private static final long serialVersionUID = -7967801822392114321L;
	private novabase.itij.autoonline.ws.estadoemissao.RAObterEstadoOrdemEmissaoException faultMessage;
    
    public RAObterEstadoOrdemEmissaoFault_1() {
        super("RAObterEstadoOrdemEmissaoFault_1");
    }
           
    public RAObterEstadoOrdemEmissaoFault_1(java.lang.String s) {
       super(s);
    }
    
    public RAObterEstadoOrdemEmissaoFault_1(java.lang.String s, java.lang.Throwable ex) {
      super(s, ex);
    }
    
    public void setFaultMessage(novabase.itij.autoonline.ws.estadoemissao.RAObterEstadoOrdemEmissaoException msg){
       faultMessage = msg;
    }
    
    public novabase.itij.autoonline.ws.estadoemissao.RAObterEstadoOrdemEmissaoException getFaultMessage(){
       return faultMessage;
    }
}
    