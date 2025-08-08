

/**
 * WsDGITAValidaCredencial_Service.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

    package novabase.itij.autoonline.ws.dgita;

    /*
     *  WsDGITAValidaCredencial_Service java interface
     */

    public interface WsDGITAValidaCredencial_Service {
          

        /**
          * Auto generated method signature
          * 
                    * @param dGITAValidaCredencial0
                
             * @throws novabase.itij.autoonline.ws.dgita.DGITAValidaCredencialFault_1 : 
         */

         
                     public novabase.itij.autoonline.ws.dgita.DGITAValidaCredencialResponse DGITAValidaCredencial(

                        novabase.itij.autoonline.ws.dgita.DGITAValidaCredencial dGITAValidaCredencial0)
                        throws java.rmi.RemoteException
             
          ,novabase.itij.autoonline.ws.dgita.DGITAValidaCredencialFault_1;

        
         /**
            * Auto generated method signature for Asynchronous Invocations
            * 
                * @param dGITAValidaCredencial0
            
          */
        public void startDGITAValidaCredencial(

            novabase.itij.autoonline.ws.dgita.DGITAValidaCredencial dGITAValidaCredencial0,

            final novabase.itij.autoonline.ws.dgita.WsDGITAValidaCredencial_ServiceCallbackHandler callback)

            throws java.rmi.RemoteException;

     

        
       //
       }
    