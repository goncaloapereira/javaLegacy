

/**
 * WsRACertidaoPermanente_Service.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

    package novabase.itij.autoonline.ws.certidao;

    /*
     *  WsRACertidaoPermanente_Service java interface
     */

    public interface WsRACertidaoPermanente_Service {
          

        /**
          * Auto generated method signature
          * 
                    * @param rACertidaoPermanente0
                
                    * @param iTIJUsernameToken1
                
             * @throws novabase.itij.autoonline.ws.certidao.RACertidaoPermanenteFault : 
         */

         
                     public novabase.itij.autoonline.ws.certidao.RACertidaoPermanenteResponse RACertidaoPermanente(

                        novabase.itij.autoonline.ws.certidao.RACertidaoPermanente rACertidaoPermanente0,novabase.itij.autoonline.ws.certidao.ITIJUsernameToken iTIJUsernameToken1)
                        throws java.rmi.RemoteException
             
          ,novabase.itij.autoonline.ws.certidao.RACertidaoPermanenteFault;

        
         /**
            * Auto generated method signature for Asynchronous Invocations
            * 
                * @param rACertidaoPermanente0
            
                * @param iTIJUsernameToken1
            
          */
        public void startRACertidaoPermanente(

            novabase.itij.autoonline.ws.certidao.RACertidaoPermanente rACertidaoPermanente0,novabase.itij.autoonline.ws.certidao.ITIJUsernameToken iTIJUsernameToken1,
                

            final novabase.itij.autoonline.ws.certidao.WsRACertidaoPermanente_ServiceCallbackHandler callback)

            throws java.rmi.RemoteException;

     

        
       //
       }
    