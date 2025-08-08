
/**
 * RAValidaProprietarioFault_1.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

package novabase.itij.autoonline.ws.proprietario;

public class RAValidaProprietarioFault_1 extends java.lang.Exception{
    
    private novabase.itij.autoonline.ws.proprietario.RAValidaProprietarioException faultMessage;
    
    public RAValidaProprietarioFault_1() {
        super("RAValidaProprietarioFault_1");
    }
           
    public RAValidaProprietarioFault_1(java.lang.String s) {
       super(s);
    }
    
    public RAValidaProprietarioFault_1(java.lang.String s, java.lang.Throwable ex) {
      super(s, ex);
    }
    
    public void setFaultMessage(novabase.itij.autoonline.ws.proprietario.RAValidaProprietarioException msg){
       faultMessage = msg;
    }
    
    public novabase.itij.autoonline.ws.proprietario.RAValidaProprietarioException getFaultMessage(){
       return faultMessage;
    }
}
    