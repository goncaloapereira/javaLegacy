

/**
 * WsRAValidaProprietarioVeiculo_Service.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

    package novabase.itij.autoonline.ws.proprietario;

    /*
     *  WsRAValidaProprietarioVeiculo_Service java interface
     */

    public interface WsRAValidaProprietarioVeiculo_Service {
          

        /**
          * Auto generated method signature
          * 
                    * @param rAValidaProprietario0
                
                    * @param iTIJUsernameToken1
                
             * @throws novabase.itij.autoonline.ws.proprietario.RAValidaProprietarioFault_1 : 
         */

         
                     public novabase.itij.autoonline.ws.proprietario.RAValidaProprietarioResponse RAValidaProprietario(

                        novabase.itij.autoonline.ws.proprietario.RAValidaProprietario rAValidaProprietario0,novabase.itij.autoonline.ws.proprietario.ITIJUsernameToken iTIJUsernameToken1)
                        throws java.rmi.RemoteException
             
          ,novabase.itij.autoonline.ws.proprietario.RAValidaProprietarioFault_1;

        
         /**
            * Auto generated method signature for Asynchronous Invocations
            * 
                * @param rAValidaProprietario0
            
                * @param iTIJUsernameToken1
            
          */
        public void startRAValidaProprietario(

            novabase.itij.autoonline.ws.proprietario.RAValidaProprietario rAValidaProprietario0,novabase.itij.autoonline.ws.proprietario.ITIJUsernameToken iTIJUsernameToken1,
                

            final novabase.itij.autoonline.ws.proprietario.WsRAValidaProprietarioVeiculo_ServiceCallbackHandler callback)

            throws java.rmi.RemoteException;

     

        
       //
       }
    