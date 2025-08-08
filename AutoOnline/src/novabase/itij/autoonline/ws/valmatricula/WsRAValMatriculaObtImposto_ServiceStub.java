
/**
 * WsRAValMatriculaObtImposto_ServiceStub.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:35 LKT)
 */
        package novabase.itij.autoonline.ws.valmatricula;

        

        /*
        *  WsRAValMatriculaObtImposto_ServiceStub java implementation
        */

        
        public class WsRAValMatriculaObtImposto_ServiceStub extends org.apache.axis2.client.Stub
        implements WsRAValMatriculaObtImposto_Service{
        protected org.apache.axis2.description.AxisOperation[] _operations;

        //hashmaps to keep the fault mapping
        private java.util.HashMap faultExceptionNameMap = new java.util.HashMap();
        private java.util.HashMap faultExceptionClassNameMap = new java.util.HashMap();
        private java.util.HashMap faultMessageMap = new java.util.HashMap();

        private static int counter = 0;

        private static synchronized String getUniqueSuffix(){
            // reset the counter if it is greater than 99999
            if (counter > 99999){
                counter = 0;
            }
            counter = counter + 1; 
            return Long.toString(System.currentTimeMillis()) + "_" + counter;
        }

    
    private void populateAxisService() throws org.apache.axis2.AxisFault {

     //creating the Service with a unique name
     _service = new org.apache.axis2.description.AxisService("WsRAValMatriculaObtImposto_Service" + getUniqueSuffix());
     addAnonymousOperations();

        //creating the operations
        org.apache.axis2.description.AxisOperation __operation;

        _operations = new org.apache.axis2.description.AxisOperation[1];
        
                   __operation = new org.apache.axis2.description.OutInAxisOperation();
                

            __operation.setName(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ra/valMatriculaObtImposto", "RAValMatriculaObtImposto"));
	    _service.addOperation(__operation);
	    

	    
	    
            _operations[0]=__operation;
            
        
        }

    //populates the faults
    private void populateFaults(){
         
              faultExceptionNameMap.put( new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ra/valMatriculaObtImposto/messages","RAValMatriculaObtImpostoException"),"novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoFaultMsg");
              faultExceptionClassNameMap.put(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ra/valMatriculaObtImposto/messages","RAValMatriculaObtImpostoException"),"novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoFaultMsg");
              faultMessageMap.put( new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ra/valMatriculaObtImposto/messages","RAValMatriculaObtImpostoException"),"novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoException");
           


    }

    /**
      *Constructor that takes in a configContext
      */

    public WsRAValMatriculaObtImposto_ServiceStub(org.apache.axis2.context.ConfigurationContext configurationContext,
       java.lang.String targetEndpoint)
       throws org.apache.axis2.AxisFault {
         this(configurationContext,targetEndpoint,false);
   }


   /**
     * Constructor that takes in a configContext  and useseperate listner
     */
   public WsRAValMatriculaObtImposto_ServiceStub(org.apache.axis2.context.ConfigurationContext configurationContext,
        java.lang.String targetEndpoint, boolean useSeparateListener)
        throws org.apache.axis2.AxisFault {
         //To populate AxisService
         populateAxisService();
         populateFaults();

        _serviceClient = new org.apache.axis2.client.ServiceClient(configurationContext,_service);
        
	
        configurationContext = _serviceClient.getServiceContext().getConfigurationContext();

        _serviceClient.getOptions().setTo(new org.apache.axis2.addressing.EndpointReference(
                targetEndpoint));
        _serviceClient.getOptions().setUseSeparateListener(useSeparateListener);
        
    
    }

    /**
     * Default Constructor
     */
    public WsRAValMatriculaObtImposto_ServiceStub(org.apache.axis2.context.ConfigurationContext configurationContext) throws org.apache.axis2.AxisFault {
        
                    this(configurationContext,"http://esb-testes1.itij.local:18801/wsRAValMatriculaObtImposto/RAValMatriculaObtImpostoBndPort" );
                
    }

    /**
     * Default Constructor
     */
    public WsRAValMatriculaObtImposto_ServiceStub() throws org.apache.axis2.AxisFault {
        
                    this("http://esb-testes1.itij.local:18801/wsRAValMatriculaObtImposto/RAValMatriculaObtImpostoBndPort" );
                
    }

    /**
     * Constructor taking the target endpoint
     */
    public WsRAValMatriculaObtImposto_ServiceStub(java.lang.String targetEndpoint) throws org.apache.axis2.AxisFault {
        this(null,targetEndpoint);
    }



        
                    /**
                     * Auto generated method signature
                     * 
                     * @see novabase.itij.autoonline.ws.valmatricula.WsRAValMatriculaObtImposto_Service#RAValMatriculaObtImposto
                     * @param rAValMatriculaObtImposto3
                    
                     * @param iTIJUsernameToken4
                    
                     * @throws novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoFaultMsg : 
                     */

                    

                            public  novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse RAValMatriculaObtImposto(

                            novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImposto rAValMatriculaObtImposto3,novabase.itij.autoonline.ws.valmatricula.ITIJUsernameToken iTIJUsernameToken4)
                        

                    throws java.rmi.RemoteException
                    
                    
                        ,novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoFaultMsg{
              org.apache.axis2.context.MessageContext _messageContext = null;
              try{
               org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[0].getName());
              _operationClient.getOptions().setAction("http://itij.mj.pt/schemas/services/RAValMatriculaObtImposto");
              _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

              
              
                  addPropertyToOperationClient(_operationClient,org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,"&");
              

              // create a message context
              _messageContext = new org.apache.axis2.context.MessageContext();

              

              // create SOAP envelope with that payload
              org.apache.axiom.soap.SOAPEnvelope env = null;
                    
                                                    
                                                    env = toEnvelope(getFactory(_operationClient.getOptions().getSoapVersionURI()),
                                                    rAValMatriculaObtImposto3,
                                                    optimizeContent(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ra/valMatriculaObtImposto",
                                                    "RAValMatriculaObtImposto")));
                                                
                                               env.build();
                                    
                                        // add the children only if the parameter is not null
                                        if (iTIJUsernameToken4!=null){
                                            
                                                    org.apache.axiom.om.OMElement omElementiTIJUsernameToken4 = toOM(iTIJUsernameToken4, optimizeContent(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ra/valMatriculaObtImposto", "RAValMatriculaObtImposto")));
                                                    addHeader(omElementiTIJUsernameToken4,env);
                                                
                                        }
                                    
        //adding SOAP soap_headers
         _serviceClient.addHeadersToEnvelope(env);
        // set the message context with that soap envelope
        _messageContext.setEnvelope(env);

        // add the message contxt to the operation client
        _operationClient.addMessageContext(_messageContext);

        //execute the operation client
        _operationClient.execute(true);

         
               org.apache.axis2.context.MessageContext _returnMessageContext = _operationClient.getMessageContext(
                                           org.apache.axis2.wsdl.WSDLConstants.MESSAGE_LABEL_IN_VALUE);
                org.apache.axiom.soap.SOAPEnvelope _returnEnv = _returnMessageContext.getEnvelope();
                
                
                                java.lang.Object object = fromOM(
                                             _returnEnv.getBody().getFirstElement() ,
                                             novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse.class,
                                              getEnvelopeNamespaces(_returnEnv));

                               
                                        return (novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse)object;
                                   
         }catch(org.apache.axis2.AxisFault f){

            org.apache.axiom.om.OMElement faultElt = f.getDetail();
            if (faultElt!=null){
                if (faultExceptionNameMap.containsKey(faultElt.getQName())){
                    //make the fault by reflection
                    try{
                        java.lang.String exceptionClassName = (java.lang.String)faultExceptionClassNameMap.get(faultElt.getQName());
                        java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
                        java.lang.Exception ex=
                                (java.lang.Exception) exceptionClass.newInstance();
                        //message class
                        java.lang.String messageClassName = (java.lang.String)faultMessageMap.get(faultElt.getQName());
                        java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
                        java.lang.Object messageObject = fromOM(faultElt,messageClass,null);
                        java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
                                   new java.lang.Class[]{messageClass});
                        m.invoke(ex,new java.lang.Object[]{messageObject});
                        
                        if (ex instanceof novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoFaultMsg){
                          throw (novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoFaultMsg)ex;
                        }
                        

                        throw new java.rmi.RemoteException(ex.getMessage(), ex);
                    }catch(java.lang.ClassCastException e){
                       // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.ClassNotFoundException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    }catch (java.lang.NoSuchMethodException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    } catch (java.lang.reflect.InvocationTargetException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    }  catch (java.lang.IllegalAccessException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    }   catch (java.lang.InstantiationException e) {
                        // we cannot intantiate the class - throw the original Axis fault
                        throw f;
                    }
                }else{
                    throw f;
                }
            }else{
                throw f;
            }
            } finally {
                _messageContext.getTransportOut().getSender().cleanup(_messageContext);
            }
        }
            
                /**
                * Auto generated method signature for Asynchronous Invocations
                * 
                * @see novabase.itij.autoonline.ws.valmatricula.WsRAValMatriculaObtImposto_Service#startRAValMatriculaObtImposto
                    * @param rAValMatriculaObtImposto3
                
                    * @param iTIJUsernameToken4
                
                */
                public  void startRAValMatriculaObtImposto(

                 novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImposto rAValMatriculaObtImposto3,novabase.itij.autoonline.ws.valmatricula.ITIJUsernameToken iTIJUsernameToken4,
                    

                  final novabase.itij.autoonline.ws.valmatricula.WsRAValMatriculaObtImposto_ServiceCallbackHandler callback)

                throws java.rmi.RemoteException{

              org.apache.axis2.client.OperationClient _operationClient = _serviceClient.createClient(_operations[0].getName());
             _operationClient.getOptions().setAction("http://itij.mj.pt/schemas/services/RAValMatriculaObtImposto");
             _operationClient.getOptions().setExceptionToBeThrownOnSOAPFault(true);

              
              
                  addPropertyToOperationClient(_operationClient,org.apache.axis2.description.WSDL2Constants.ATTR_WHTTP_QUERY_PARAMETER_SEPARATOR,"&");
              


              // create SOAP envelope with that payload
              org.apache.axiom.soap.SOAPEnvelope env=null;
              final org.apache.axis2.context.MessageContext _messageContext = new org.apache.axis2.context.MessageContext();

                    
                                    //Style is Doc.
                                    
                                                    
                                                    env = toEnvelope(getFactory(_operationClient.getOptions().getSoapVersionURI()),
                                                    rAValMatriculaObtImposto3,
                                                    optimizeContent(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ra/valMatriculaObtImposto",
                                                    "RAValMatriculaObtImposto")));
                                                
                                         // add the soap_headers only if they are not null
                                        if (iTIJUsernameToken4!=null){
                                           
                                                    org.apache.axiom.om.OMElement omElementiTIJUsernameToken4 = toOM(iTIJUsernameToken4, optimizeContent(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ra/valMatriculaObtImposto", "RAValMatriculaObtImposto")));
                                                    addHeader(omElementiTIJUsernameToken4,env);
                                                
                                        }
                                    
        // adding SOAP soap_headers
         _serviceClient.addHeadersToEnvelope(env);
        // create message context with that soap envelope
        _messageContext.setEnvelope(env);

        // add the message context to the operation client
        _operationClient.addMessageContext(_messageContext);


                    
                        _operationClient.setCallback(new org.apache.axis2.client.async.AxisCallback() {
                            public void onMessage(org.apache.axis2.context.MessageContext resultContext) {
                            try {
                                org.apache.axiom.soap.SOAPEnvelope resultEnv = resultContext.getEnvelope();
                                
                                        java.lang.Object object = fromOM(resultEnv.getBody().getFirstElement(),
                                                                         novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse.class,
                                                                         getEnvelopeNamespaces(resultEnv));
                                        callback.receiveResultRAValMatriculaObtImposto(
                                        (novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse)object);
                                        
                            } catch (org.apache.axis2.AxisFault e) {
                                callback.receiveErrorRAValMatriculaObtImposto(e);
                            }
                            }

                            public void onError(java.lang.Exception error) {
								if (error instanceof org.apache.axis2.AxisFault) {
									org.apache.axis2.AxisFault f = (org.apache.axis2.AxisFault) error;
									org.apache.axiom.om.OMElement faultElt = f.getDetail();
									if (faultElt!=null){
										if (faultExceptionNameMap.containsKey(faultElt.getQName())){
											//make the fault by reflection
											try{
													java.lang.String exceptionClassName = (java.lang.String)faultExceptionClassNameMap.get(faultElt.getQName());
													java.lang.Class exceptionClass = java.lang.Class.forName(exceptionClassName);
													java.lang.Exception ex=
														(java.lang.Exception) exceptionClass.newInstance();
													//message class
													java.lang.String messageClassName = (java.lang.String)faultMessageMap.get(faultElt.getQName());
														java.lang.Class messageClass = java.lang.Class.forName(messageClassName);
													java.lang.Object messageObject = fromOM(faultElt,messageClass,null);
													java.lang.reflect.Method m = exceptionClass.getMethod("setFaultMessage",
															new java.lang.Class[]{messageClass});
													m.invoke(ex,new java.lang.Object[]{messageObject});
													
													if (ex instanceof novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoFaultMsg){
														callback.receiveErrorRAValMatriculaObtImposto((novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoFaultMsg)ex);
											            return;
										            }
										            
					
										            callback.receiveErrorRAValMatriculaObtImposto(new java.rmi.RemoteException(ex.getMessage(), ex));
                                            } catch(java.lang.ClassCastException e){
                                                // we cannot intantiate the class - throw the original Axis fault
                                                callback.receiveErrorRAValMatriculaObtImposto(f);
                                            } catch (java.lang.ClassNotFoundException e) {
                                                // we cannot intantiate the class - throw the original Axis fault
                                                callback.receiveErrorRAValMatriculaObtImposto(f);
                                            } catch (java.lang.NoSuchMethodException e) {
                                                // we cannot intantiate the class - throw the original Axis fault
                                                callback.receiveErrorRAValMatriculaObtImposto(f);
                                            } catch (java.lang.reflect.InvocationTargetException e) {
                                                // we cannot intantiate the class - throw the original Axis fault
                                                callback.receiveErrorRAValMatriculaObtImposto(f);
                                            } catch (java.lang.IllegalAccessException e) {
                                                // we cannot intantiate the class - throw the original Axis fault
                                                callback.receiveErrorRAValMatriculaObtImposto(f);
                                            } catch (java.lang.InstantiationException e) {
                                                // we cannot intantiate the class - throw the original Axis fault
                                                callback.receiveErrorRAValMatriculaObtImposto(f);
                                            } catch (org.apache.axis2.AxisFault e) {
                                                // we cannot intantiate the class - throw the original Axis fault
                                                callback.receiveErrorRAValMatriculaObtImposto(f);
                                            }
									    } else {
										    callback.receiveErrorRAValMatriculaObtImposto(f);
									    }
									} else {
									    callback.receiveErrorRAValMatriculaObtImposto(f);
									}
								} else {
								    callback.receiveErrorRAValMatriculaObtImposto(error);
								}
                            }

                            public void onFault(org.apache.axis2.context.MessageContext faultContext) {
                                org.apache.axis2.AxisFault fault = org.apache.axis2.util.Utils.getInboundFaultFromMessageContext(faultContext);
                                onError(fault);
                            }

                            public void onComplete() {
                                try {
                                    _messageContext.getTransportOut().getSender().cleanup(_messageContext);
                                } catch (org.apache.axis2.AxisFault axisFault) {
                                    callback.receiveErrorRAValMatriculaObtImposto(axisFault);
                                }
                            }
                });
                        

          org.apache.axis2.util.CallbackReceiver _callbackReceiver = null;
        if ( _operations[0].getMessageReceiver()==null &&  _operationClient.getOptions().isUseSeparateListener()) {
           _callbackReceiver = new org.apache.axis2.util.CallbackReceiver();
          _operations[0].setMessageReceiver(
                    _callbackReceiver);
        }

           //execute the operation client
           _operationClient.execute(false);

                    }
                


       /**
        *  A utility method that copies the namepaces from the SOAPEnvelope
        */
       private java.util.Map getEnvelopeNamespaces(org.apache.axiom.soap.SOAPEnvelope env){
        java.util.Map returnMap = new java.util.HashMap();
        java.util.Iterator namespaceIterator = env.getAllDeclaredNamespaces();
        while (namespaceIterator.hasNext()) {
            org.apache.axiom.om.OMNamespace ns = (org.apache.axiom.om.OMNamespace) namespaceIterator.next();
            returnMap.put(ns.getPrefix(),ns.getNamespaceURI());
        }
       return returnMap;
    }

    
    
    private javax.xml.namespace.QName[] opNameArray = null;
    private boolean optimizeContent(javax.xml.namespace.QName opName) {
        

        if (opNameArray == null) {
            return false;
        }
        for (int i = 0; i < opNameArray.length; i++) {
            if (opName.equals(opNameArray[i])) {
                return true;   
            }
        }
        return false;
    }
     //http://esb-testes1.itij.local:18801/wsRAValMatriculaObtImposto/RAValMatriculaObtImpostoBndPort
            private  org.apache.axiom.om.OMElement  toOM(novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImposto param, boolean optimizeContent)
            throws org.apache.axis2.AxisFault {

            
                        try{
                             return param.getOMElement(novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImposto.MY_QNAME,
                                          org.apache.axiom.om.OMAbstractFactory.getOMFactory());
                        } catch(org.apache.axis2.databinding.ADBException e){
                            throw org.apache.axis2.AxisFault.makeFault(e);
                        }
                    

            }
        
            private  org.apache.axiom.om.OMElement  toOM(novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse param, boolean optimizeContent)
            throws org.apache.axis2.AxisFault {

            
                        try{
                             return param.getOMElement(novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse.MY_QNAME,
                                          org.apache.axiom.om.OMAbstractFactory.getOMFactory());
                        } catch(org.apache.axis2.databinding.ADBException e){
                            throw org.apache.axis2.AxisFault.makeFault(e);
                        }
                    

            }
        
            private  org.apache.axiom.om.OMElement  toOM(novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoException param, boolean optimizeContent)
            throws org.apache.axis2.AxisFault {

            
                        try{
                             return param.getOMElement(novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoException.MY_QNAME,
                                          org.apache.axiom.om.OMAbstractFactory.getOMFactory());
                        } catch(org.apache.axis2.databinding.ADBException e){
                            throw org.apache.axis2.AxisFault.makeFault(e);
                        }
                    

            }
        
            private  org.apache.axiom.om.OMElement  toOM(novabase.itij.autoonline.ws.valmatricula.ITIJUsernameToken param, boolean optimizeContent)
            throws org.apache.axis2.AxisFault {

            
                        try{
                             return param.getOMElement(novabase.itij.autoonline.ws.valmatricula.ITIJUsernameToken.MY_QNAME,
                                          org.apache.axiom.om.OMAbstractFactory.getOMFactory());
                        } catch(org.apache.axis2.databinding.ADBException e){
                            throw org.apache.axis2.AxisFault.makeFault(e);
                        }
                    

            }
        
                                    
                                        private  org.apache.axiom.soap.SOAPEnvelope toEnvelope(org.apache.axiom.soap.SOAPFactory factory, novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImposto param, boolean optimizeContent)
                                        throws org.apache.axis2.AxisFault{

                                             
                                                    try{

                                                            org.apache.axiom.soap.SOAPEnvelope emptyEnvelope = factory.getDefaultEnvelope();
                                                            emptyEnvelope.getBody().addChild(param.getOMElement(novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImposto.MY_QNAME,factory));
                                                            return emptyEnvelope;
                                                        } catch(org.apache.axis2.databinding.ADBException e){
                                                            throw org.apache.axis2.AxisFault.makeFault(e);
                                                        }
                                                

                                        }
                                
                             
                             /* methods to provide back word compatibility */

                             


        /**
        *  get the default envelope
        */
        private org.apache.axiom.soap.SOAPEnvelope toEnvelope(org.apache.axiom.soap.SOAPFactory factory){
        return factory.getDefaultEnvelope();
        }


        private  java.lang.Object fromOM(
        org.apache.axiom.om.OMElement param,
        java.lang.Class type,
        java.util.Map extraNamespaces) throws org.apache.axis2.AxisFault{

        try {
        
                if (novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImposto.class.equals(type)){
                
                           return novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImposto.Factory.parse(param.getXMLStreamReaderWithoutCaching());
                    

                }
           
                if (novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse.class.equals(type)){
                
                           return novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoResponse.Factory.parse(param.getXMLStreamReaderWithoutCaching());
                    

                }
           
                if (novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoException.class.equals(type)){
                
                           return novabase.itij.autoonline.ws.valmatricula.RAValMatriculaObtImpostoException.Factory.parse(param.getXMLStreamReaderWithoutCaching());
                    

                }
           
                if (novabase.itij.autoonline.ws.valmatricula.ITIJUsernameToken.class.equals(type)){
                
                           return novabase.itij.autoonline.ws.valmatricula.ITIJUsernameToken.Factory.parse(param.getXMLStreamReaderWithoutCaching());
                    

                }
           
        } catch (java.lang.Exception e) {
        throw org.apache.axis2.AxisFault.makeFault(e);
        }
           return null;
        }



    
   }
   