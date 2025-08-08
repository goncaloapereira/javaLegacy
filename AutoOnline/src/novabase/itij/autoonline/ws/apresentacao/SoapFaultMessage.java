
/**
 * SoapFaultMessage.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

package novabase.itij.autoonline.ws.apresentacao;

public class SoapFaultMessage extends java.lang.Exception{
    
    /**
	 * 
	 */
	private static final long serialVersionUID = -8655629665931223883L;
	private soap.seebeyond.SoapFault faultMessage;
    
    public SoapFaultMessage() {
        super("SoapFaultMessage");
    }
           
    public SoapFaultMessage(java.lang.String s) {
       super(s);
    }
    
    public SoapFaultMessage(java.lang.String s, java.lang.Throwable ex) {
      super(s, ex);
    }
    
    public void setFaultMessage(soap.seebeyond.SoapFault msg){
       faultMessage = msg;
    }
    
    public soap.seebeyond.SoapFault getFaultMessage(){
       return faultMessage;
    }
}
    