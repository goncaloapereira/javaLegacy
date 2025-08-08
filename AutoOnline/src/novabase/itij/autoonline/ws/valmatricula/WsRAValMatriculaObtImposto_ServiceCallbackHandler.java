
/**
 * WsRAValMatriculaObtImposto_ServiceCallbackHandler.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */

    package novabase.itij.autoonline.ws.valmatricula;

    /**
     *  WsRAValMatriculaObtImposto_ServiceCallbackHandler Callback class, Users can extend this class and implement
     *  their own receiveResult and receiveError methods.
     */
    public abstract class WsRAValMatriculaObtImposto_ServiceCallbackHandler{



    protected Object clientData;

    /**
    * User can pass in any object that needs to be accessed once the NonBlocking
    * Web service call is finished and appropriate method of this CallBack is called.
    * @param clientData Object mechanism by which the user can pass in user data
    * that will be avilable at the time this callback is called.
    */
    public WsRAValMatriculaObtImposto_ServiceCallbackHandler(Object clientData){
        this.clientData = clientData;
    }

    /**
    * Please use this constructor if you don't want to set any clientData
    */
    public WsRAValMatriculaObtImposto_ServiceCallbackHandler(){
        this.clientData = null;
    }

    /**
     * Get the client data
     */

     public Object getClientData() {
        return clientData;
     }

        
           /**
            * auto generated Axis2 call back method for RAValMatriculaObtImposto method
            * override this method for handling normal response from RAValMatriculaObtImposto operation
            */
           public void receiveResultRAValMatriculaObtImposto(
                    novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse result
                        ) {
           }

          /**
           * auto generated Axis2 Error handler
           * override this method for handling error response from RAValMatriculaObtImposto operation
           */
            public void receiveErrorRAValMatriculaObtImposto(java.lang.Exception e) {
            }
                


    }
    