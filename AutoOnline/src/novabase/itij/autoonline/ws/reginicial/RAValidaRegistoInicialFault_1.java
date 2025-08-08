
/**
 * RAValidaRegistoInicialFault_1.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

package novabase.itij.autoonline.ws.reginicial;

public class RAValidaRegistoInicialFault_1 extends java.lang.Exception{
    
    private novabase.itij.autoonline.ws.reginicial.RAValidaRegistoInicialException faultMessage;
    
    public RAValidaRegistoInicialFault_1() {
        super("RAValidaRegistoInicialFault_1");
    }
           
    public RAValidaRegistoInicialFault_1(java.lang.String s) {
       super(s);
    }
    
    public RAValidaRegistoInicialFault_1(java.lang.String s, java.lang.Throwable ex) {
      super(s, ex);
    }
    
    public void setFaultMessage(novabase.itij.autoonline.ws.reginicial.RAValidaRegistoInicialException msg){
       faultMessage = msg;
    }
    
    public novabase.itij.autoonline.ws.reginicial.RAValidaRegistoInicialException getFaultMessage(){
       return faultMessage;
    }
}
    