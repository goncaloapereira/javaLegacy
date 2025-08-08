
/**
 * WsDGITAValidaCredencial_ServiceCallbackHandler.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

    package novabase.itij.autoonline.ws.dgita;

    /**
     *  WsDGITAValidaCredencial_ServiceCallbackHandler Callback class, Users can extend this class and implement
     *  their own receiveResult and receiveError methods.
     */
    public abstract class WsDGITAValidaCredencial_ServiceCallbackHandler{



    protected Object clientData;

    /**
    * User can pass in any object that needs to be accessed once the NonBlocking
    * Web service call is finished and appropriate method of this CallBack is called.
    * @param clientData Object mechanism by which the user can pass in user data
    * that will be avilable at the time this callback is called.
    */
    public WsDGITAValidaCredencial_ServiceCallbackHandler(Object clientData){
        this.clientData = clientData;
    }

    /**
    * Please use this constructor if you don't want to set any clientData
    */
    public WsDGITAValidaCredencial_ServiceCallbackHandler(){
        this.clientData = null;
    }

    /**
     * Get the client data
     */

     public Object getClientData() {
        return clientData;
     }

        
           /**
            * auto generated Axis2 call back method for DGITAValidaCredencial method
            * override this method for handling normal response from DGITAValidaCredencial operation
            */
           public void receiveResultDGITAValidaCredencial(
                    novabase.itij.autoonline.ws.dgita.DGITAValidaCredencialResponse result
                        ) {
           }

          /**
           * auto generated Axis2 Error handler
           * override this method for handling error response from DGITAValidaCredencial operation
           */
            public void receiveErrorDGITAValidaCredencial(java.lang.Exception e) {
            }
                


    }
    