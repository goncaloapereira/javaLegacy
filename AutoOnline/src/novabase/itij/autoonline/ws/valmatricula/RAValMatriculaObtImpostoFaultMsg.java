
/**
 * RAValMatriculaObtImpostoFaultMsg.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

package novabase.itij.autoonline.ws.valmatricula;

public class RAValMatriculaObtImpostoFaultMsg extends java.lang.Exception{
    
    private novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoException faultMessage;
    
    public RAValMatriculaObtImpostoFaultMsg() {
        super("RAValMatriculaObtImpostoFaultMsg");
    }
           
    public RAValMatriculaObtImpostoFaultMsg(java.lang.String s) {
       super(s);
    }
    
    public RAValMatriculaObtImpostoFaultMsg(java.lang.String s, java.lang.Throwable ex) {
      super(s, ex);
    }
    
    public void setFaultMessage(novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoException msg){
       faultMessage = msg;
    }
    
    public novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoException getFaultMessage(){
       return faultMessage;
    }
}
    