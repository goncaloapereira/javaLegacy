
/**
 * MsgException.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

package novabase.itij.autoonline.ws.matricula;

public class MsgException extends java.lang.Exception{
    
    /**
	 * 
	 */
	private static final long serialVersionUID = -4300414681265581659L;
	private novabase.itij.autoonline.ws.matricula.AOException faultMessage;
    
    public MsgException() {
        super("MsgException");
    }
           
    public MsgException(java.lang.String s) {
       super(s);
    }
    
    public MsgException(java.lang.String s, java.lang.Throwable ex) {
      super(s, ex);
    }
    
    public void setFaultMessage(novabase.itij.autoonline.ws.matricula.AOException msg){
       faultMessage = msg;
    }
    
    public novabase.itij.autoonline.ws.matricula.AOException getFaultMessage(){
       return faultMessage;
    }
}
    