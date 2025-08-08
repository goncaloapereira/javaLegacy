
/**
 * RACertidaoPermanenteFault.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

package novabase.itij.autoonline.ws.certidao;

public class RACertidaoPermanenteFault extends java.lang.Exception{
    
    private novabase.itij.autoonline.ws.certidao.RACertidaoPermanenteException faultMessage;
    
    public RACertidaoPermanenteFault() {
        super("RACertidaoPermanenteFault");
    }
           
    public RACertidaoPermanenteFault(java.lang.String s) {
       super(s);
    }
    
    public RACertidaoPermanenteFault(java.lang.String s, java.lang.Throwable ex) {
      super(s, ex);
    }
    
    public void setFaultMessage(novabase.itij.autoonline.ws.certidao.RACertidaoPermanenteException msg){
       faultMessage = msg;
    }
    
    public novabase.itij.autoonline.ws.certidao.RACertidaoPermanenteException getFaultMessage(){
       return faultMessage;
    }
}
    