

/**
 * WsRAObterEstadoOrdemEmissao_Service.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

    package novabase.itij.autoonline.ws.estadoemissao;

    /*
     *  WsRAObterEstadoOrdemEmissao_Service java interface
     */

    public interface WsRAObterEstadoOrdemEmissao_Service {
          

        /**
          * Auto generated method signature
          * 
                    * @param rAObterEstadoOrdemEmissao0
                
                    * @param iTIJUsernameToken1
                
             * @throws novabase.itij.autoonline.ws.estadoemissao.RAObterEstadoOrdemEmissaoFault_1 : 
         */

         
                     public novabase.itij.autoonline.ws.estadoemissao.RAObterEstadoOrdemEmissaoResponse RAObterEstadoOrdemEmissao(

                        novabase.itij.autoonline.ws.estadoemissao.RAObterEstadoOrdemEmissao rAObterEstadoOrdemEmissao0,novabase.itij.autoonline.ws.estadoemissao.ITIJUsernameToken iTIJUsernameToken1)
                        throws java.rmi.RemoteException
             
          ,novabase.itij.autoonline.ws.estadoemissao.RAObterEstadoOrdemEmissaoFault_1;

        
         /**
            * Auto generated method signature for Asynchronous Invocations
            * 
                * @param rAObterEstadoOrdemEmissao0
            
                * @param iTIJUsernameToken1
            
          */
        public void startRAObterEstadoOrdemEmissao(

            novabase.itij.autoonline.ws.estadoemissao.RAObterEstadoOrdemEmissao rAObterEstadoOrdemEmissao0,novabase.itij.autoonline.ws.estadoemissao.ITIJUsernameToken iTIJUsernameToken1,
                

            final novabase.itij.autoonline.ws.estadoemissao.WsRAObterEstadoOrdemEmissao_ServiceCallbackHandler callback)

            throws java.rmi.RemoteException;

     

        
       //
       }
    