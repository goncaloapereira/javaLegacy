

/**
 * WsRAValidaRegistoInicial_Service.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

    package novabase.itij.autoonline.ws.reginicial;

    /*
     *  WsRAValidaRegistoInicial_Service java interface
     */

    public interface WsRAValidaRegistoInicial_Service {
          

        /**
          * Auto generated method signature
          * 
                    * @param rAValidaRegistoInicial0
                
                    * @param iTIJUsernameToken1
                
             * @throws novabase.itij.autoonline.ws.reginicial.RAValidaRegistoInicialFault_1 : 
         */

         
                     public novabase.itij.autoonline.ws.reginicial.RAValidaRegistoInicialResponse RAValidaRegistoInicial(

                        novabase.itij.autoonline.ws.reginicial.RAValidaRegistoInicial rAValidaRegistoInicial0,novabase.itij.autoonline.ws.reginicial.ITIJUsernameToken iTIJUsernameToken1)
                        throws java.rmi.RemoteException
             
          ,novabase.itij.autoonline.ws.reginicial.RAValidaRegistoInicialFault_1;

        
         /**
            * Auto generated method signature for Asynchronous Invocations
            * 
                * @param rAValidaRegistoInicial0
            
                * @param iTIJUsernameToken1
            
          */
        public void startRAValidaRegistoInicial(

            novabase.itij.autoonline.ws.reginicial.RAValidaRegistoInicial rAValidaRegistoInicial0,novabase.itij.autoonline.ws.reginicial.ITIJUsernameToken iTIJUsernameToken1,
                

            final novabase.itij.autoonline.ws.reginicial.WsRAValidaRegistoInicial_ServiceCallbackHandler callback)

            throws java.rmi.RemoteException;

     

        
       //
       }
    