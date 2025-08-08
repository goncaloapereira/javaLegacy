
/**
 * DGITAValidaCredencialFault_1.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

package novabase.itij.autoonline.ws.dgita;

public class DGITAValidaCredencialFault_1 extends java.lang.Exception{
    
    private novabase.itij.autoonline.ws.dgita.DGITAValidaCredencialException faultMessage;
    
    public DGITAValidaCredencialFault_1() {
        super("DGITAValidaCredencialFault_1");
    }
           
    public DGITAValidaCredencialFault_1(java.lang.String s) {
       super(s);
    }
    
    public DGITAValidaCredencialFault_1(java.lang.String s, java.lang.Throwable ex) {
      super(s, ex);
    }
    
    public void setFaultMessage(novabase.itij.autoonline.ws.dgita.DGITAValidaCredencialException msg){
       faultMessage = msg;
    }
    
    public novabase.itij.autoonline.ws.dgita.DGITAValidaCredencialException getFaultMessage(){
       return faultMessage;
    }
}
    