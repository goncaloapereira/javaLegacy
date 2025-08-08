

/**
 * PagamentosService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

    package novabase.itij.autoonline.ws.pagMbVisa;

    /*
     *  PagamentosService java interface
     */

    public interface PagamentosService {
          

        /**
          * Auto generated method signature
          * 
                    * @param consultaPagamento0
                
         */

         
                     public novabase.itij.autoonline.ws.pagMbVisa.ConsultaPagamentoResponseE ConsultaPagamento(

                        novabase.itij.autoonline.ws.pagMbVisa.ConsultaPagamento consultaPagamento0)
                        throws java.rmi.RemoteException
             ;

        
         /**
            * Auto generated method signature for Asynchronous Invocations
            * 
                * @param consultaPagamento0
            
          */
        public void startConsultaPagamento(

            novabase.itij.autoonline.ws.pagMbVisa.ConsultaPagamento consultaPagamento0,

            final novabase.itij.autoonline.ws.pagMbVisa.PagamentosServiceCallbackHandler callback)

            throws java.rmi.RemoteException;

     

        /**
          * Auto generated method signature
          * 
                    * @param iniciaTransaccaoCartaoCredito2
                
         */

         
                     public novabase.itij.autoonline.ws.pagMbVisa.IniciaTransaccaoCartaoCreditoResponseE IniciaTransaccaoCartaoCredito(

                        novabase.itij.autoonline.ws.pagMbVisa.IniciaTransaccaoCartaoCredito iniciaTransaccaoCartaoCredito2)
                        throws java.rmi.RemoteException
             ;

        
         /**
            * Auto generated method signature for Asynchronous Invocations
            * 
                * @param iniciaTransaccaoCartaoCredito2
            
          */
        public void startIniciaTransaccaoCartaoCredito(

            novabase.itij.autoonline.ws.pagMbVisa.IniciaTransaccaoCartaoCredito iniciaTransaccaoCartaoCredito2,

            final novabase.itij.autoonline.ws.pagMbVisa.PagamentosServiceCallbackHandler callback)

            throws java.rmi.RemoteException;

     

        /**
          * Auto generated method signature
          * 
                    * @param consultaPagamentos4
                
         */

         
                     public novabase.itij.autoonline.ws.pagMbVisa.ConsultaPagamentosResponseE ConsultaPagamentos(

                        novabase.itij.autoonline.ws.pagMbVisa.ConsultaPagamentos consultaPagamentos4)
                        throws java.rmi.RemoteException
             ;

        
         /**
            * Auto generated method signature for Asynchronous Invocations
            * 
                * @param consultaPagamentos4
            
          */
        public void startConsultaPagamentos(

            novabase.itij.autoonline.ws.pagMbVisa.ConsultaPagamentos consultaPagamentos4,

            final novabase.itij.autoonline.ws.pagMbVisa.PagamentosServiceCallbackHandler callback)

            throws java.rmi.RemoteException;

     

        /**
          * Auto generated method signature
          * 
                    * @param isMegaEPaymentAlive6
                
         */

         
                     public novabase.itij.autoonline.ws.pagMbVisa.IsMegaEPaymentAliveResponse IsMegaEPaymentAlive(

                        novabase.itij.autoonline.ws.pagMbVisa.IsMegaEPaymentAlive isMegaEPaymentAlive6)
                        throws java.rmi.RemoteException
             ;

        
         /**
            * Auto generated method signature for Asynchronous Invocations
            * 
                * @param isMegaEPaymentAlive6
            
          */
        public void startIsMegaEPaymentAlive(

            novabase.itij.autoonline.ws.pagMbVisa.IsMegaEPaymentAlive isMegaEPaymentAlive6,

            final novabase.itij.autoonline.ws.pagMbVisa.PagamentosServiceCallbackHandler callback)

            throws java.rmi.RemoteException;

     

        /**
          * Auto generated method signature
          * 
                    * @param finalizaTransaccaoCartaoCredito8
                
         */

         
                     public novabase.itij.autoonline.ws.pagMbVisa.FinalizaTransaccaoCartaoCreditoResponseE FinalizaTransaccaoCartaoCredito(

                        novabase.itij.autoonline.ws.pagMbVisa.FinalizaTransaccaoCartaoCredito finalizaTransaccaoCartaoCredito8)
                        throws java.rmi.RemoteException
             ;

        
         /**
            * Auto generated method signature for Asynchronous Invocations
            * 
                * @param finalizaTransaccaoCartaoCredito8
            
          */
        public void startFinalizaTransaccaoCartaoCredito(

            novabase.itij.autoonline.ws.pagMbVisa.FinalizaTransaccaoCartaoCredito finalizaTransaccaoCartaoCredito8,

            final novabase.itij.autoonline.ws.pagMbVisa.PagamentosServiceCallbackHandler callback)

            throws java.rmi.RemoteException;

     

        /**
          * Auto generated method signature
          * 
                    * @param devolucaoTransaccaoCartaoCredito10
                
         */

         
                     public novabase.itij.autoonline.ws.pagMbVisa.DevolucaoTransaccaoCartaoCreditoResponse DevolucaoTransaccaoCartaoCredito(

                        novabase.itij.autoonline.ws.pagMbVisa.DevolucaoTransaccaoCartaoCredito devolucaoTransaccaoCartaoCredito10)
                        throws java.rmi.RemoteException
             ;

        
         /**
            * Auto generated method signature for Asynchronous Invocations
            * 
                * @param devolucaoTransaccaoCartaoCredito10
            
          */
        public void startDevolucaoTransaccaoCartaoCredito(

            novabase.itij.autoonline.ws.pagMbVisa.DevolucaoTransaccaoCartaoCredito devolucaoTransaccaoCartaoCredito10,

            final novabase.itij.autoonline.ws.pagMbVisa.PagamentosServiceCallbackHandler callback)

            throws java.rmi.RemoteException;

     

        /**
          * Auto generated method signature
          * 
                    * @param geraReferenciaMultibanco12
                
         */

         
                     public novabase.itij.autoonline.ws.pagMbVisa.GeraReferenciaMultibancoResponseE GeraReferenciaMultibanco(

                        novabase.itij.autoonline.ws.pagMbVisa.GeraReferenciaMultibanco geraReferenciaMultibanco12)
                        throws java.rmi.RemoteException
             ;

        
         /**
            * Auto generated method signature for Asynchronous Invocations
            * 
                * @param geraReferenciaMultibanco12
            
          */
        public void startGeraReferenciaMultibanco(

            novabase.itij.autoonline.ws.pagMbVisa.GeraReferenciaMultibanco geraReferenciaMultibanco12,

            final novabase.itij.autoonline.ws.pagMbVisa.PagamentosServiceCallbackHandler callback)

            throws java.rmi.RemoteException;

     

        
       //
       }
    