

/**
 * WsRAValMatriculaObtImposto_Service.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

    package novabase.itij.autoonline.ws.valmatricula;

    /*
     *  WsRAValMatriculaObtImposto_Service java interface
     */

    public interface WsRAValMatriculaObtImposto_Service {
          

        /**
          * Auto generated method signature
          * 
                    * @param rAValMatriculaObtImposto0
                
                    * @param iTIJUsernameToken1
                
             * @throws novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoFaultMsg : 
         */

         
                     public novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse RAValMatriculaObtImposto(

                        novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImposto rAValMatriculaObtImposto0,novabase.itij.autoonline.ws.valmatricula.ITIJUsernameToken iTIJUsernameToken1)
                        throws java.rmi.RemoteException
             
          ,novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoFaultMsg;

        
         /**
            * Auto generated method signature for Asynchronous Invocations
            * 
                * @param rAValMatriculaObtImposto0
            
                * @param iTIJUsernameToken1
            
          */
        public void startRAValMatriculaObtImposto(

            novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImposto rAValMatriculaObtImposto0,novabase.itij.autoonline.ws.valmatricula.ITIJUsernameToken iTIJUsernameToken1,
                

            final novabase.itij.autoonline.ws.valmatricula.WsRAValMatriculaObtImposto_ServiceCallbackHandler callback)

            throws java.rmi.RemoteException;

     

        
       //
       }
    