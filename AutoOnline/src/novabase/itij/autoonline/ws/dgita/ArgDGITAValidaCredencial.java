
/**
 * ArgDGITAValidaCredencial.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:41 LKT)
 */
            
                package novabase.itij.autoonline.ws.dgita;
            

            /**
            *  ArgDGITAValidaCredencial bean class
            */
        
        public  class ArgDGITAValidaCredencial
        implements org.apache.axis2.databinding.ADBBean{
        /* This type was generated from the piece of schema that had
                name = ArgDGITAValidaCredencial
                Namespace URI = http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages
                Namespace Prefix = ns2
                */
            

        private static java.lang.String generatePrefix(java.lang.String namespace) {
            if(namespace.equals("http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages")){
                return "ns2";
            }
            return org.apache.axis2.databinding.utils.BeanUtil.getUniquePrefix();
        }

        

                        /**
                        * field for IdSistema
                        */

                        
                                    protected novabase.itij.autoonline.ws.dgita.Texto4O localIdSistema ;
                                

                           /**
                           * Auto generated getter method
                           * @return novabase.itij.autoonline.ws.dgita.Texto4O
                           */
                           public  novabase.itij.autoonline.ws.dgita.Texto4O getIdSistema(){
                               return localIdSistema;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param IdSistema
                               */
                               public void setIdSistema(novabase.itij.autoonline.ws.dgita.Texto4O param){
                            
                                            this.localIdSistema=param;
                                    

                               }
                            

                        /**
                        * field for Nif
                        */

                        
                                    protected novabase.itij.autoonline.ws.dgita.Num9O localNif ;
                                

                           /**
                           * Auto generated getter method
                           * @return novabase.itij.autoonline.ws.dgita.Num9O
                           */
                           public  novabase.itij.autoonline.ws.dgita.Num9O getNif(){
                               return localNif;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param Nif
                               */
                               public void setNif(novabase.itij.autoonline.ws.dgita.Num9O param){
                            
                                            this.localNif=param;
                                    

                               }
                            

                        /**
                        * field for UserId
                        */

                        
                                    protected novabase.itij.autoonline.ws.dgita.Num4 localUserId ;
                                

                           /**
                           * Auto generated getter method
                           * @return novabase.itij.autoonline.ws.dgita.Num4
                           */
                           public  novabase.itij.autoonline.ws.dgita.Num4 getUserId(){
                               return localUserId;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param UserId
                               */
                               public void setUserId(novabase.itij.autoonline.ws.dgita.Num4 param){
                            
                                            this.localUserId=param;
                                    

                               }
                            

                        /**
                        * field for IdSessao
                        */

                        
                                    protected novabase.itij.autoonline.ws.dgita.Texto128 localIdSessao ;
                                

                           /**
                           * Auto generated getter method
                           * @return novabase.itij.autoonline.ws.dgita.Texto128
                           */
                           public  novabase.itij.autoonline.ws.dgita.Texto128 getIdSessao(){
                               return localIdSessao;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param IdSessao
                               */
                               public void setIdSessao(novabase.itij.autoonline.ws.dgita.Texto128 param){
                            
                                            this.localIdSessao=param;
                                    

                               }
                            

     /**
     * isReaderMTOMAware
     * @return true if the reader supports MTOM
     */
   public static boolean isReaderMTOMAware(javax.xml.stream.XMLStreamReader reader) {
        boolean isReaderMTOMAware = false;
        
        try{
          isReaderMTOMAware = java.lang.Boolean.TRUE.equals(reader.getProperty(org.apache.axiom.om.OMConstants.IS_DATA_HANDLERS_AWARE));
        }catch(java.lang.IllegalArgumentException e){
          isReaderMTOMAware = false;
        }
        return isReaderMTOMAware;
   }
     
     
        /**
        *
        * @param parentQName
        * @param factory
        * @return org.apache.axiom.om.OMElement
        */
       public org.apache.axiom.om.OMElement getOMElement (
               final javax.xml.namespace.QName parentQName,
               final org.apache.axiom.om.OMFactory factory) throws org.apache.axis2.databinding.ADBException{


        
               org.apache.axiom.om.OMDataSource dataSource =
                       new org.apache.axis2.databinding.ADBDataSource(this,parentQName){

                 public void serialize(org.apache.axis2.databinding.utils.writer.MTOMAwareXMLStreamWriter xmlWriter) throws javax.xml.stream.XMLStreamException {
                       ArgDGITAValidaCredencial.this.serialize(parentQName,factory,xmlWriter);
                 }
               };
               return new org.apache.axiom.om.impl.llom.OMSourcedElementImpl(
               parentQName,factory,dataSource);
            
       }

         public void serialize(final javax.xml.namespace.QName parentQName,
                                       final org.apache.axiom.om.OMFactory factory,
                                       org.apache.axis2.databinding.utils.writer.MTOMAwareXMLStreamWriter xmlWriter)
                                throws javax.xml.stream.XMLStreamException, org.apache.axis2.databinding.ADBException{
                           serialize(parentQName,factory,xmlWriter,false);
         }

         public void serialize(final javax.xml.namespace.QName parentQName,
                               final org.apache.axiom.om.OMFactory factory,
                               org.apache.axis2.databinding.utils.writer.MTOMAwareXMLStreamWriter xmlWriter,
                               boolean serializeType)
            throws javax.xml.stream.XMLStreamException, org.apache.axis2.databinding.ADBException{
            
                


                java.lang.String prefix = null;
                java.lang.String namespace = null;
                

                    prefix = parentQName.getPrefix();
                    namespace = parentQName.getNamespaceURI();

                    if ((namespace != null) && (namespace.trim().length() > 0)) {
                        java.lang.String writerPrefix = xmlWriter.getPrefix(namespace);
                        if (writerPrefix != null) {
                            xmlWriter.writeStartElement(namespace, parentQName.getLocalPart());
                        } else {
                            if (prefix == null) {
                                prefix = generatePrefix(namespace);
                            }

                            xmlWriter.writeStartElement(prefix, parentQName.getLocalPart(), namespace);
                            xmlWriter.writeNamespace(prefix, namespace);
                            xmlWriter.setPrefix(prefix, namespace);
                        }
                    } else {
                        xmlWriter.writeStartElement(parentQName.getLocalPart());
                    }
                
                  if (serializeType){
               

                   java.lang.String namespacePrefix = registerPrefix(xmlWriter,"http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages");
                   if ((namespacePrefix != null) && (namespacePrefix.trim().length() > 0)){
                       writeAttribute("xsi","http://www.w3.org/2001/XMLSchema-instance","type",
                           namespacePrefix+":ArgDGITAValidaCredencial",
                           xmlWriter);
                   } else {
                       writeAttribute("xsi","http://www.w3.org/2001/XMLSchema-instance","type",
                           "ArgDGITAValidaCredencial",
                           xmlWriter);
                   }

               
                   }
               
                                            if (localIdSistema==null){
                                                 throw new org.apache.axis2.databinding.ADBException("idSistema cannot be null!!");
                                            }
                                           localIdSistema.serialize(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages","idSistema"),
                                               factory,xmlWriter);
                                        
                                            if (localNif==null){
                                                 throw new org.apache.axis2.databinding.ADBException("nif cannot be null!!");
                                            }
                                           localNif.serialize(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages","nif"),
                                               factory,xmlWriter);
                                        
                                            if (localUserId==null){
                                                 throw new org.apache.axis2.databinding.ADBException("userId cannot be null!!");
                                            }
                                           localUserId.serialize(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages","userId"),
                                               factory,xmlWriter);
                                        
                                            if (localIdSessao==null){
                                                 throw new org.apache.axis2.databinding.ADBException("idSessao cannot be null!!");
                                            }
                                           localIdSessao.serialize(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages","idSessao"),
                                               factory,xmlWriter);
                                        
                    xmlWriter.writeEndElement();
               

        }

         /**
          * Util method to write an attribute with the ns prefix
          */
          private void writeAttribute(java.lang.String prefix,java.lang.String namespace,java.lang.String attName,
                                      java.lang.String attValue,javax.xml.stream.XMLStreamWriter xmlWriter) throws javax.xml.stream.XMLStreamException{
              if (xmlWriter.getPrefix(namespace) == null) {
                       xmlWriter.writeNamespace(prefix, namespace);
                       xmlWriter.setPrefix(prefix, namespace);

              }

              xmlWriter.writeAttribute(namespace,attName,attValue);

         }

        /**
          * Util method to write an attribute without the ns prefix
          */
          private void writeAttribute(java.lang.String namespace,java.lang.String attName,
                                      java.lang.String attValue,javax.xml.stream.XMLStreamWriter xmlWriter) throws javax.xml.stream.XMLStreamException{
                if (namespace.equals(""))
              {
                  xmlWriter.writeAttribute(attName,attValue);
              }
              else
              {
                  registerPrefix(xmlWriter, namespace);
                  xmlWriter.writeAttribute(namespace,attName,attValue);
              }
          }


           /**
             * Util method to write an attribute without the ns prefix
             */
            private void writeQNameAttribute(java.lang.String namespace, java.lang.String attName,
                                             javax.xml.namespace.QName qname, javax.xml.stream.XMLStreamWriter xmlWriter) throws javax.xml.stream.XMLStreamException {

                java.lang.String attributeNamespace = qname.getNamespaceURI();
                java.lang.String attributePrefix = xmlWriter.getPrefix(attributeNamespace);
                if (attributePrefix == null) {
                    attributePrefix = registerPrefix(xmlWriter, attributeNamespace);
                }
                java.lang.String attributeValue;
                if (attributePrefix.trim().length() > 0) {
                    attributeValue = attributePrefix + ":" + qname.getLocalPart();
                } else {
                    attributeValue = qname.getLocalPart();
                }

                if (namespace.equals("")) {
                    xmlWriter.writeAttribute(attName, attributeValue);
                } else {
                    registerPrefix(xmlWriter, namespace);
                    xmlWriter.writeAttribute(namespace, attName, attributeValue);
                }
            }
        /**
         *  method to handle Qnames
         */

        private void writeQName(javax.xml.namespace.QName qname,
                                javax.xml.stream.XMLStreamWriter xmlWriter) throws javax.xml.stream.XMLStreamException {
            java.lang.String namespaceURI = qname.getNamespaceURI();
            if (namespaceURI != null) {
                java.lang.String prefix = xmlWriter.getPrefix(namespaceURI);
                if (prefix == null) {
                    prefix = generatePrefix(namespaceURI);
                    xmlWriter.writeNamespace(prefix, namespaceURI);
                    xmlWriter.setPrefix(prefix,namespaceURI);
                }

                if (prefix.trim().length() > 0){
                    xmlWriter.writeCharacters(prefix + ":" + org.apache.axis2.databinding.utils.ConverterUtil.convertToString(qname));
                } else {
                    // i.e this is the default namespace
                    xmlWriter.writeCharacters(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(qname));
                }

            } else {
                xmlWriter.writeCharacters(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(qname));
            }
        }

        private void writeQNames(javax.xml.namespace.QName[] qnames,
                                 javax.xml.stream.XMLStreamWriter xmlWriter) throws javax.xml.stream.XMLStreamException {

            if (qnames != null) {
                // we have to store this data until last moment since it is not possible to write any
                // namespace data after writing the charactor data
                java.lang.StringBuffer stringToWrite = new java.lang.StringBuffer();
                java.lang.String namespaceURI = null;
                java.lang.String prefix = null;

                for (int i = 0; i < qnames.length; i++) {
                    if (i > 0) {
                        stringToWrite.append(" ");
                    }
                    namespaceURI = qnames[i].getNamespaceURI();
                    if (namespaceURI != null) {
                        prefix = xmlWriter.getPrefix(namespaceURI);
                        if ((prefix == null) || (prefix.length() == 0)) {
                            prefix = generatePrefix(namespaceURI);
                            xmlWriter.writeNamespace(prefix, namespaceURI);
                            xmlWriter.setPrefix(prefix,namespaceURI);
                        }

                        if (prefix.trim().length() > 0){
                            stringToWrite.append(prefix).append(":").append(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(qnames[i]));
                        } else {
                            stringToWrite.append(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(qnames[i]));
                        }
                    } else {
                        stringToWrite.append(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(qnames[i]));
                    }
                }
                xmlWriter.writeCharacters(stringToWrite.toString());
            }

        }


         /**
         * Register a namespace prefix
         */
         private java.lang.String registerPrefix(javax.xml.stream.XMLStreamWriter xmlWriter, java.lang.String namespace) throws javax.xml.stream.XMLStreamException {
                java.lang.String prefix = xmlWriter.getPrefix(namespace);

                if (prefix == null) {
                    prefix = generatePrefix(namespace);

                    while (xmlWriter.getNamespaceContext().getNamespaceURI(prefix) != null) {
                        prefix = org.apache.axis2.databinding.utils.BeanUtil.getUniquePrefix();
                    }

                    xmlWriter.writeNamespace(prefix, namespace);
                    xmlWriter.setPrefix(prefix, namespace);
                }

                return prefix;
            }


  
        /**
        * databinding method to get an XML representation of this object
        *
        */
        public javax.xml.stream.XMLStreamReader getPullParser(javax.xml.namespace.QName qName)
                    throws org.apache.axis2.databinding.ADBException{


        
                 java.util.ArrayList elementList = new java.util.ArrayList();
                 java.util.ArrayList attribList = new java.util.ArrayList();

                
                            elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages",
                                                                      "idSistema"));
                            
                            
                                    if (localIdSistema==null){
                                         throw new org.apache.axis2.databinding.ADBException("idSistema cannot be null!!");
                                    }
                                    elementList.add(localIdSistema);
                                
                            elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages",
                                                                      "nif"));
                            
                            
                                    if (localNif==null){
                                         throw new org.apache.axis2.databinding.ADBException("nif cannot be null!!");
                                    }
                                    elementList.add(localNif);
                                
                            elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages",
                                                                      "userId"));
                            
                            
                                    if (localUserId==null){
                                         throw new org.apache.axis2.databinding.ADBException("userId cannot be null!!");
                                    }
                                    elementList.add(localUserId);
                                
                            elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages",
                                                                      "idSessao"));
                            
                            
                                    if (localIdSessao==null){
                                         throw new org.apache.axis2.databinding.ADBException("idSessao cannot be null!!");
                                    }
                                    elementList.add(localIdSessao);
                                

                return new org.apache.axis2.databinding.utils.reader.ADBXMLStreamReaderImpl(qName, elementList.toArray(), attribList.toArray());
            
            

        }

  

     /**
      *  Factory class that keeps the parse method
      */
    public static class Factory{

        
        

        /**
        * static method to create the object
        * Precondition:  If this object is an element, the current or next start element starts this object and any intervening reader events are ignorable
        *                If this object is not an element, it is a complex type and the reader is at the event just after the outer start element
        * Postcondition: If this object is an element, the reader is positioned at its end element
        *                If this object is a complex type, the reader is positioned at the end element of its outer element
        */
        public static ArgDGITAValidaCredencial parse(javax.xml.stream.XMLStreamReader reader) throws java.lang.Exception{
            ArgDGITAValidaCredencial object =
                new ArgDGITAValidaCredencial();

            int event;
            java.lang.String nillableValue = null;
            java.lang.String prefix ="";
            java.lang.String namespaceuri ="";
            try {
                
                while (!reader.isStartElement() && !reader.isEndElement())
                    reader.next();

                
                if (reader.getAttributeValue("http://www.w3.org/2001/XMLSchema-instance","type")!=null){
                  java.lang.String fullTypeName = reader.getAttributeValue("http://www.w3.org/2001/XMLSchema-instance",
                        "type");
                  if (fullTypeName!=null){
                    java.lang.String nsPrefix = null;
                    if (fullTypeName.indexOf(":") > -1){
                        nsPrefix = fullTypeName.substring(0,fullTypeName.indexOf(":"));
                    }
                    nsPrefix = nsPrefix==null?"":nsPrefix;

                    java.lang.String type = fullTypeName.substring(fullTypeName.indexOf(":")+1);
                    
                            if (!"ArgDGITAValidaCredencial".equals(type)){
                                //find namespace for the prefix
                                java.lang.String nsUri = reader.getNamespaceContext().getNamespaceURI(nsPrefix);
                                return (ArgDGITAValidaCredencial)novabase.itij.autoonline.ws.dgita.ExtensionMapper.getTypeObject(
                                     nsUri,type,reader);
                              }
                        

                  }
                

                }

                

                
                // Note all attributes that were handled. Used to differ normal attributes
                // from anyAttributes.
                java.util.Vector handledAttributes = new java.util.Vector();
                

                 
                    
                    reader.next();
                
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages","idSistema").equals(reader.getName())){
                                
                                                object.setIdSistema(novabase.itij.autoonline.ws.dgita.Texto4O.Factory.parse(reader));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages","nif").equals(reader.getName())){
                                
                                                object.setNif(novabase.itij.autoonline.ws.dgita.Num9O.Factory.parse(reader));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages","userId").equals(reader.getName())){
                                
                                                object.setUserId(novabase.itij.autoonline.ws.dgita.Num4.Factory.parse(reader));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages","idSessao").equals(reader.getName())){
                                
                                                object.setIdSessao(novabase.itij.autoonline.ws.dgita.Texto128.Factory.parse(reader));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                              
                            while (!reader.isStartElement() && !reader.isEndElement())
                                reader.next();
                            
                                if (reader.isStartElement())
                                // A start element we are not expecting indicates a trailing invalid property
                                throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                            



            } catch (javax.xml.stream.XMLStreamException e) {
                throw new java.lang.Exception(e);
            }

            return object;
        }

        }//end of factory class

        

        }
           
          