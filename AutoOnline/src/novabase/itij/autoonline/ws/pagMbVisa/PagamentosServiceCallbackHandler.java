
/**
 * PagamentosServiceCallbackHandler.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

    package novabase.itij.autoonline.ws.pagMbVisa;

    /**
     *  PagamentosServiceCallbackHandler Callback class, Users can extend this class and implement
     *  their own receiveResult and receiveError methods.
     */
    public abstract class PagamentosServiceCallbackHandler{



    protected Object clientData;

    /**
    * User can pass in any object that needs to be accessed once the NonBlocking
    * Web service call is finished and appropriate method of this CallBack is called.
    * @param clientData Object mechanism by which the user can pass in user data
    * that will be avilable at the time this callback is called.
    */
    public PagamentosServiceCallbackHandler(Object clientData){
        this.clientData = clientData;
    }

    /**
    * Please use this constructor if you don't want to set any clientData
    */
    public PagamentosServiceCallbackHandler(){
        this.clientData = null;
    }

    /**
     * Get the client data
     */

     public Object getClientData() {
        return clientData;
     }

        
           /**
            * auto generated Axis2 call back method for ConsultaPagamento method
            * override this method for handling normal response from ConsultaPagamento operation
            */
           public void receiveResultConsultaPagamento(
                    novabase.itij.autoonline.ws.pagMbVisa.ConsultaPagamentoResponseE result
                        ) {
           }

          /**
           * auto generated Axis2 Error handler
           * override this method for handling error response from ConsultaPagamento operation
           */
            public void receiveErrorConsultaPagamento(java.lang.Exception e) {
            }
                
           /**
            * auto generated Axis2 call back method for IniciaTransaccaoCartaoCredito method
            * override this method for handling normal response from IniciaTransaccaoCartaoCredito operation
            */
           public void receiveResultIniciaTransaccaoCartaoCredito(
                    novabase.itij.autoonline.ws.pagMbVisa.IniciaTransaccaoCartaoCreditoResponseE result
                        ) {
           }

          /**
           * auto generated Axis2 Error handler
           * override this method for handling error response from IniciaTransaccaoCartaoCredito operation
           */
            public void receiveErrorIniciaTransaccaoCartaoCredito(java.lang.Exception e) {
            }
                
           /**
            * auto generated Axis2 call back method for ConsultaPagamentos method
            * override this method for handling normal response from ConsultaPagamentos operation
            */
           public void receiveResultConsultaPagamentos(
                    novabase.itij.autoonline.ws.pagMbVisa.ConsultaPagamentosResponseE result
                        ) {
           }

          /**
           * auto generated Axis2 Error handler
           * override this method for handling error response from ConsultaPagamentos operation
           */
            public void receiveErrorConsultaPagamentos(java.lang.Exception e) {
            }
                
           /**
            * auto generated Axis2 call back method for IsMegaEPaymentAlive method
            * override this method for handling normal response from IsMegaEPaymentAlive operation
            */
           public void receiveResultIsMegaEPaymentAlive(
                    novabase.itij.autoonline.ws.pagMbVisa.IsMegaEPaymentAliveResponse result
                        ) {
           }

          /**
           * auto generated Axis2 Error handler
           * override this method for handling error response from IsMegaEPaymentAlive operation
           */
            public void receiveErrorIsMegaEPaymentAlive(java.lang.Exception e) {
            }
                
           /**
            * auto generated Axis2 call back method for FinalizaTransaccaoCartaoCredito method
            * override this method for handling normal response from FinalizaTransaccaoCartaoCredito operation
            */
           public void receiveResultFinalizaTransaccaoCartaoCredito(
                    novabase.itij.autoonline.ws.pagMbVisa.FinalizaTransaccaoCartaoCreditoResponseE result
                        ) {
           }

          /**
           * auto generated Axis2 Error handler
           * override this method for handling error response from FinalizaTransaccaoCartaoCredito operation
           */
            public void receiveErrorFinalizaTransaccaoCartaoCredito(java.lang.Exception e) {
            }
                
           /**
            * auto generated Axis2 call back method for DevolucaoTransaccaoCartaoCredito method
            * override this method for handling normal response from DevolucaoTransaccaoCartaoCredito operation
            */
           public void receiveResultDevolucaoTransaccaoCartaoCredito(
                    novabase.itij.autoonline.ws.pagMbVisa.DevolucaoTransaccaoCartaoCreditoResponse result
                        ) {
           }

          /**
           * auto generated Axis2 Error handler
           * override this method for handling error response from DevolucaoTransaccaoCartaoCredito operation
           */
            public void receiveErrorDevolucaoTransaccaoCartaoCredito(java.lang.Exception e) {
            }
                
           /**
            * auto generated Axis2 call back method for GeraReferenciaMultibanco method
            * override this method for handling normal response from GeraReferenciaMultibanco operation
            */
           public void receiveResultGeraReferenciaMultibanco(
                    novabase.itij.autoonline.ws.pagMbVisa.GeraReferenciaMultibancoResponseE result
                        ) {
           }

          /**
           * auto generated Axis2 Error handler
           * override this method for handling error response from GeraReferenciaMultibanco operation
           */
            public void receiveErrorGeraReferenciaMultibanco(java.lang.Exception e) {
            }
                


    }
    