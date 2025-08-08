
/**
 * ArgApresentacaoAO.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:41 LKT)
 */
            
                package novabase.itij.autoonline.ws.apresentacao;
            

            /**
            *  ArgApresentacaoAO bean class
            */
                @SuppressWarnings("all")
        public  class ArgApresentacaoAO
        implements org.apache.axis2.databinding.ADBBean{
        /* This type was generated from the piece of schema that had
                name = ArgApresentacaoAO
                Namespace URI = http://itij.mj.pt/schemas/services/ao/apresentacao/messages
                Namespace Prefix = ns2
                */
            

        private static java.lang.String generatePrefix(java.lang.String namespace) {
            if(namespace.equals("http://itij.mj.pt/schemas/services/ao/apresentacao/messages")){
                return "ns2";
            }
            return org.apache.axis2.databinding.utils.BeanUtil.getUniquePrefix();
        }

        

                        /**
                        * field for Matricula
                        */

                        
                                    protected java.lang.String localMatricula ;
                                

                           /**
                           * Auto generated getter method
                           * @return java.lang.String
                           */
                           public  java.lang.String getMatricula(){
                               return localMatricula;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param Matricula
                               */
                               public void setMatricula(java.lang.String param){
                            
                                            this.localMatricula=param;
                                    

                               }
                            

                        /**
                        * field for NumPedidoSite
                        */

                        
                                    protected java.lang.String localNumPedidoSite ;
                                

                           /**
                           * Auto generated getter method
                           * @return java.lang.String
                           */
                           public  java.lang.String getNumPedidoSite(){
                               return localNumPedidoSite;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param NumPedidoSite
                               */
                               public void setNumPedidoSite(java.lang.String param){
                            
                                            this.localNumPedidoSite=param;
                                    

                               }
                            

                        /**
                        * field for PedidoDeSolicitador
                        */

                        
                                    protected boolean localPedidoDeSolicitador ;
                                

                           /**
                           * Auto generated getter method
                           * @return boolean
                           */
                           public  boolean getPedidoDeSolicitador(){
                               return localPedidoDeSolicitador;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param PedidoDeSolicitador
                               */
                               public void setPedidoDeSolicitador(boolean param){
                            
                                            this.localPedidoDeSolicitador=param;
                                    

                               }
                            

                        /**
                        * field for EstadoCorrectivo
                        */

                        
                                    protected java.lang.String localEstadoCorrectivo ;
                                

                           /**
                           * Auto generated getter method
                           * @return java.lang.String
                           */
                           public  java.lang.String getEstadoCorrectivo(){
                               return localEstadoCorrectivo;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param EstadoCorrectivo
                               */
                               public void setEstadoCorrectivo(java.lang.String param){
                            
                                            this.localEstadoCorrectivo=param;
                                    

                               }
                            

                        /**
                        * field for IndicadorPedidoComposto
                        */

                        
                                    protected java.lang.String localIndicadorPedidoComposto ;
                                

                           /**
                           * Auto generated getter method
                           * @return java.lang.String
                           */
                           public  java.lang.String getIndicadorPedidoComposto(){
                               return localIndicadorPedidoComposto;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param IndicadorPedidoComposto
                               */
                               public void setIndicadorPedidoComposto(java.lang.String param){
                            
                                            this.localIndicadorPedidoComposto=param;
                                    

                               }
                            

                        /**
                        * field for CodConservatoria
                        */

                        
                                    protected java.lang.String localCodConservatoria ;
                                

                           /**
                           * Auto generated getter method
                           * @return java.lang.String
                           */
                           public  java.lang.String getCodConservatoria(){
                               return localCodConservatoria;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param CodConservatoria
                               */
                               public void setCodConservatoria(java.lang.String param){
                            
                                            this.localCodConservatoria=param;
                                    

                               }
                            

                        /**
                        * field for TipoApresentacao
                        */

                        
                                    protected java.lang.String localTipoApresentacao ;
                                

                           /**
                           * Auto generated getter method
                           * @return java.lang.String
                           */
                           public  java.lang.String getTipoApresentacao(){
                               return localTipoApresentacao;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param TipoApresentacao
                               */
                               public void setTipoApresentacao(java.lang.String param){
                            
                                            this.localTipoApresentacao=param;
                                    

                               }
                            

                        /**
                        * field for RegimeTransitorio
                        */

                        
                                    protected java.lang.String localRegimeTransitorio ;
                                

                           /**
                           * Auto generated getter method
                           * @return java.lang.String
                           */
                           public  java.lang.String getRegimeTransitorio(){
                               return localRegimeTransitorio;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param RegimeTransitorio
                               */
                               public void setRegimeTransitorio(java.lang.String param){
                            
                                            this.localRegimeTransitorio=param;
                                    

                               }
                            

                        /**
                        * field for Acto
                        * This was an Array!
                        */

                        
                                    protected novabase.itij.autoonline.ws.apresentacao.ActoIn[] localActo ;
                                

                           /**
                           * Auto generated getter method
                           * @return novabase.itij.autoonline.ws.apresentacao.ActoIn[]
                           */
                           public  novabase.itij.autoonline.ws.apresentacao.ActoIn[] getActo(){
                               return localActo;
                           }

                           
                        


                               
                              /**
                               * validate the array for Acto
                               */
                              protected void validateActo(novabase.itij.autoonline.ws.apresentacao.ActoIn[] param){
                             
                              if ((param != null) && (param.length > 2)){
                                throw new java.lang.RuntimeException();
                              }
                              
                              if ((param != null) && (param.length < 1)){
                                throw new java.lang.RuntimeException();
                              }
                              
                              }


                             /**
                              * Auto generated setter method
                              * @param param Acto
                              */
                              public void setActo(novabase.itij.autoonline.ws.apresentacao.ActoIn[] param){
                              
                                   validateActo(param);

                               
                                      this.localActo=param;
                              }

                               
                             
                             /**
                             * Auto generated add method for the array for convenience
                             * @param param novabase.itij.autoonline.ws.apresentacao.ActoIn
                             */
                             public void addActo(novabase.itij.autoonline.ws.apresentacao.ActoIn param){
                                   if (localActo == null){
                                   localActo = new novabase.itij.autoonline.ws.apresentacao.ActoIn[]{};
                                   }

                            

                               java.util.List list =
                            org.apache.axis2.databinding.utils.ConverterUtil.toList(localActo);
                               list.add(param);
                               this.localActo =
                             (novabase.itij.autoonline.ws.apresentacao.ActoIn[])list.toArray(
                            new novabase.itij.autoonline.ws.apresentacao.ActoIn[list.size()]);

                             }
                             

                        /**
                        * field for TipoPagamento
                        */

                        
                                    protected java.lang.String localTipoPagamento ;
                                

                           /**
                           * Auto generated getter method
                           * @return java.lang.String
                           */
                           public  java.lang.String getTipoPagamento(){
                               return localTipoPagamento;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param TipoPagamento
                               */
                               public void setTipoPagamento(java.lang.String param){
                            
                                            this.localTipoPagamento=param;
                                    

                               }
                            

                        /**
                        * field for IsencaoPagamento
                        */

                        
                                    protected java.lang.String localIsencaoPagamento ;
                                

                           /**
                           * Auto generated getter method
                           * @return java.lang.String
                           */
                           public  java.lang.String getIsencaoPagamento(){
                               return localIsencaoPagamento;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param IsencaoPagamento
                               */
                               public void setIsencaoPagamento(java.lang.String param){
                            
                                            this.localIsencaoPagamento=param;
                                    

                               }
                            

                        /**
                        * field for EmissaoTitulo
                        */

                        
                                    protected java.lang.String localEmissaoTitulo ;
                                

                           /**
                           * Auto generated getter method
                           * @return java.lang.String
                           */
                           public  java.lang.String getEmissaoTitulo(){
                               return localEmissaoTitulo;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param EmissaoTitulo
                               */
                               public void setEmissaoTitulo(java.lang.String param){
                            
                                            this.localEmissaoTitulo=param;
                                    

                               }
                            

                        /**
                        * field for SujeitoPassivo
                        */

                        
                                    protected novabase.itij.autoonline.ws.apresentacao.Sujeito2 localSujeitoPassivo ;
                                
                           /*  This tracker boolean wil be used to detect whether the user called the set method
                          *   for this attribute. It will be used to determine whether to include this field
                           *   in the serialized XML
                           */
                           protected boolean localSujeitoPassivoTracker = false ;
                           

                           /**
                           * Auto generated getter method
                           * @return novabase.itij.autoonline.ws.apresentacao.Sujeito2
                           */
                           public  novabase.itij.autoonline.ws.apresentacao.Sujeito2 getSujeitoPassivo(){
                               return localSujeitoPassivo;
                           }

                           
                        
                            /**
                               * Auto generated setter method
                               * @param param SujeitoPassivo
                               */
                               public void setSujeitoPassivo(novabase.itij.autoonline.ws.apresentacao.Sujeito2 param){
                            
                                       if (param != null){
                                          //update the setting tracker
                                          localSujeitoPassivoTracker = true;
                                       } else {
                                          localSujeitoPassivoTracker = false;
                                              
                                       }
                                   
                                            this.localSujeitoPassivo=param;
                                    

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
                       ArgApresentacaoAO.this.serialize(parentQName,factory,xmlWriter);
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
               

                   java.lang.String namespacePrefix = registerPrefix(xmlWriter,"http://itij.mj.pt/schemas/services/ao/apresentacao/messages");
                   if ((namespacePrefix != null) && (namespacePrefix.trim().length() > 0)){
                       writeAttribute("xsi","http://www.w3.org/2001/XMLSchema-instance","type",
                           namespacePrefix+":ArgApresentacaoAO",
                           xmlWriter);
                   } else {
                       writeAttribute("xsi","http://www.w3.org/2001/XMLSchema-instance","type",
                           "ArgApresentacaoAO",
                           xmlWriter);
                   }

               
                   }
               
                                    namespace = "http://itij.mj.pt/schemas/services/ao/apresentacao/messages";
                                    if (! namespace.equals("")) {
                                        prefix = xmlWriter.getPrefix(namespace);

                                        if (prefix == null) {
                                            prefix = generatePrefix(namespace);

                                            xmlWriter.writeStartElement(prefix,"matricula", namespace);
                                            xmlWriter.writeNamespace(prefix, namespace);
                                            xmlWriter.setPrefix(prefix, namespace);

                                        } else {
                                            xmlWriter.writeStartElement(namespace,"matricula");
                                        }

                                    } else {
                                        xmlWriter.writeStartElement("matricula");
                                    }
                                

                                          if (localMatricula==null){
                                              // write the nil attribute
                                              
                                                     throw new org.apache.axis2.databinding.ADBException("matricula cannot be null!!");
                                                  
                                          }else{

                                        
                                                   xmlWriter.writeCharacters(localMatricula);
                                            
                                          }
                                    
                                   xmlWriter.writeEndElement();
                             
                                    namespace = "http://itij.mj.pt/schemas/services/ao/apresentacao/messages";
                                    if (! namespace.equals("")) {
                                        prefix = xmlWriter.getPrefix(namespace);

                                        if (prefix == null) {
                                            prefix = generatePrefix(namespace);

                                            xmlWriter.writeStartElement(prefix,"numPedidoSite", namespace);
                                            xmlWriter.writeNamespace(prefix, namespace);
                                            xmlWriter.setPrefix(prefix, namespace);

                                        } else {
                                            xmlWriter.writeStartElement(namespace,"numPedidoSite");
                                        }

                                    } else {
                                        xmlWriter.writeStartElement("numPedidoSite");
                                    }
                                

                                          if (localNumPedidoSite==null){
                                              // write the nil attribute
                                              
                                                     throw new org.apache.axis2.databinding.ADBException("numPedidoSite cannot be null!!");
                                                  
                                          }else{

                                        
                                                   xmlWriter.writeCharacters(localNumPedidoSite);
                                            
                                          }
                                    
                                   xmlWriter.writeEndElement();
                             
                                    namespace = "http://itij.mj.pt/schemas/services/ao/apresentacao/messages";
                                    if (! namespace.equals("")) {
                                        prefix = xmlWriter.getPrefix(namespace);

                                        if (prefix == null) {
                                            prefix = generatePrefix(namespace);

                                            xmlWriter.writeStartElement(prefix,"pedidoDeSolicitador", namespace);
                                            xmlWriter.writeNamespace(prefix, namespace);
                                            xmlWriter.setPrefix(prefix, namespace);

                                        } else {
                                            xmlWriter.writeStartElement(namespace,"pedidoDeSolicitador");
                                        }

                                    } else {
                                        xmlWriter.writeStartElement("pedidoDeSolicitador");
                                    }
                                
                                               if (false) {
                                           
                                                         throw new org.apache.axis2.databinding.ADBException("pedidoDeSolicitador cannot be null!!");
                                                      
                                               } else {
                                                    xmlWriter.writeCharacters(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(localPedidoDeSolicitador));
                                               }
                                    
                                   xmlWriter.writeEndElement();
                             
                                    namespace = "http://itij.mj.pt/schemas/services/ao/apresentacao/messages";
                                    if (! namespace.equals("")) {
                                        prefix = xmlWriter.getPrefix(namespace);

                                        if (prefix == null) {
                                            prefix = generatePrefix(namespace);

                                            xmlWriter.writeStartElement(prefix,"estadoCorrectivo", namespace);
                                            xmlWriter.writeNamespace(prefix, namespace);
                                            xmlWriter.setPrefix(prefix, namespace);

                                        } else {
                                            xmlWriter.writeStartElement(namespace,"estadoCorrectivo");
                                        }

                                    } else {
                                        xmlWriter.writeStartElement("estadoCorrectivo");
                                    }
                                

                                          if (localEstadoCorrectivo==null){
                                              // write the nil attribute
                                              
                                                     throw new org.apache.axis2.databinding.ADBException("estadoCorrectivo cannot be null!!");
                                                  
                                          }else{

                                        
                                                   xmlWriter.writeCharacters(localEstadoCorrectivo);
                                            
                                          }
                                    
                                   xmlWriter.writeEndElement();
                             
                                    namespace = "http://itij.mj.pt/schemas/services/ao/apresentacao/messages";
                                    if (! namespace.equals("")) {
                                        prefix = xmlWriter.getPrefix(namespace);

                                        if (prefix == null) {
                                            prefix = generatePrefix(namespace);

                                            xmlWriter.writeStartElement(prefix,"indicadorPedidoComposto", namespace);
                                            xmlWriter.writeNamespace(prefix, namespace);
                                            xmlWriter.setPrefix(prefix, namespace);

                                        } else {
                                            xmlWriter.writeStartElement(namespace,"indicadorPedidoComposto");
                                        }

                                    } else {
                                        xmlWriter.writeStartElement("indicadorPedidoComposto");
                                    }
                                

                                          if (localIndicadorPedidoComposto==null){
                                              // write the nil attribute
                                              
                                                     throw new org.apache.axis2.databinding.ADBException("indicadorPedidoComposto cannot be null!!");
                                                  
                                          }else{

                                        
                                                   xmlWriter.writeCharacters(localIndicadorPedidoComposto);
                                            
                                          }
                                    
                                   xmlWriter.writeEndElement();
                             
                                    namespace = "http://itij.mj.pt/schemas/services/ao/apresentacao/messages";
                                    if (! namespace.equals("")) {
                                        prefix = xmlWriter.getPrefix(namespace);

                                        if (prefix == null) {
                                            prefix = generatePrefix(namespace);

                                            xmlWriter.writeStartElement(prefix,"codConservatoria", namespace);
                                            xmlWriter.writeNamespace(prefix, namespace);
                                            xmlWriter.setPrefix(prefix, namespace);

                                        } else {
                                            xmlWriter.writeStartElement(namespace,"codConservatoria");
                                        }

                                    } else {
                                        xmlWriter.writeStartElement("codConservatoria");
                                    }
                                

                                          if (localCodConservatoria==null){
                                              // write the nil attribute
                                              
                                                     throw new org.apache.axis2.databinding.ADBException("codConservatoria cannot be null!!");
                                                  
                                          }else{

                                        
                                                   xmlWriter.writeCharacters(localCodConservatoria);
                                            
                                          }
                                    
                                   xmlWriter.writeEndElement();
                             
                                    namespace = "http://itij.mj.pt/schemas/services/ao/apresentacao/messages";
                                    if (! namespace.equals("")) {
                                        prefix = xmlWriter.getPrefix(namespace);

                                        if (prefix == null) {
                                            prefix = generatePrefix(namespace);

                                            xmlWriter.writeStartElement(prefix,"tipoApresentacao", namespace);
                                            xmlWriter.writeNamespace(prefix, namespace);
                                            xmlWriter.setPrefix(prefix, namespace);

                                        } else {
                                            xmlWriter.writeStartElement(namespace,"tipoApresentacao");
                                        }

                                    } else {
                                        xmlWriter.writeStartElement("tipoApresentacao");
                                    }
                                

                                          if (localTipoApresentacao==null){
                                              // write the nil attribute
                                              
                                                     throw new org.apache.axis2.databinding.ADBException("tipoApresentacao cannot be null!!");
                                                  
                                          }else{

                                        
                                                   xmlWriter.writeCharacters(localTipoApresentacao);
                                            
                                          }
                                    
                                   xmlWriter.writeEndElement();
                             
                                    namespace = "http://itij.mj.pt/schemas/services/ao/apresentacao/messages";
                                    if (! namespace.equals("")) {
                                        prefix = xmlWriter.getPrefix(namespace);

                                        if (prefix == null) {
                                            prefix = generatePrefix(namespace);

                                            xmlWriter.writeStartElement(prefix,"regimeTransitorio", namespace);
                                            xmlWriter.writeNamespace(prefix, namespace);
                                            xmlWriter.setPrefix(prefix, namespace);

                                        } else {
                                            xmlWriter.writeStartElement(namespace,"regimeTransitorio");
                                        }

                                    } else {
                                        xmlWriter.writeStartElement("regimeTransitorio");
                                    }
                                

                                          if (localRegimeTransitorio==null){
                                              // write the nil attribute
                                              
                                                     throw new org.apache.axis2.databinding.ADBException("regimeTransitorio cannot be null!!");
                                                  
                                          }else{

                                        
                                                   xmlWriter.writeCharacters(localRegimeTransitorio);
                                            
                                          }
                                    
                                   xmlWriter.writeEndElement();
                             
                                       if (localActo!=null){
                                            for (int i = 0;i < localActo.length;i++){
                                                if (localActo[i] != null){
                                                 localActo[i].serialize(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","acto"),
                                                           factory,xmlWriter);
                                                } else {
                                                   
                                                           throw new org.apache.axis2.databinding.ADBException("acto cannot be null!!");
                                                    
                                                }

                                            }
                                     } else {
                                        
                                               throw new org.apache.axis2.databinding.ADBException("acto cannot be null!!");
                                        
                                    }
                                 
                                    namespace = "http://itij.mj.pt/schemas/services/ao/apresentacao/messages";
                                    if (! namespace.equals("")) {
                                        prefix = xmlWriter.getPrefix(namespace);

                                        if (prefix == null) {
                                            prefix = generatePrefix(namespace);

                                            xmlWriter.writeStartElement(prefix,"tipoPagamento", namespace);
                                            xmlWriter.writeNamespace(prefix, namespace);
                                            xmlWriter.setPrefix(prefix, namespace);

                                        } else {
                                            xmlWriter.writeStartElement(namespace,"tipoPagamento");
                                        }

                                    } else {
                                        xmlWriter.writeStartElement("tipoPagamento");
                                    }
                                

                                          if (localTipoPagamento==null){
                                              // write the nil attribute
                                              
                                                     throw new org.apache.axis2.databinding.ADBException("tipoPagamento cannot be null!!");
                                                  
                                          }else{

                                        
                                                   xmlWriter.writeCharacters(localTipoPagamento);
                                            
                                          }
                                    
                                   xmlWriter.writeEndElement();
                             
                                    namespace = "http://itij.mj.pt/schemas/services/ao/apresentacao/messages";
                                    if (! namespace.equals("")) {
                                        prefix = xmlWriter.getPrefix(namespace);

                                        if (prefix == null) {
                                            prefix = generatePrefix(namespace);

                                            xmlWriter.writeStartElement(prefix,"isencaoPagamento", namespace);
                                            xmlWriter.writeNamespace(prefix, namespace);
                                            xmlWriter.setPrefix(prefix, namespace);

                                        } else {
                                            xmlWriter.writeStartElement(namespace,"isencaoPagamento");
                                        }

                                    } else {
                                        xmlWriter.writeStartElement("isencaoPagamento");
                                    }
                                

                                          if (localIsencaoPagamento==null){
                                              // write the nil attribute
                                              
                                                     throw new org.apache.axis2.databinding.ADBException("isencaoPagamento cannot be null!!");
                                                  
                                          }else{

                                        
                                                   xmlWriter.writeCharacters(localIsencaoPagamento);
                                            
                                          }
                                    
                                   xmlWriter.writeEndElement();
                             
                                    namespace = "http://itij.mj.pt/schemas/services/ao/apresentacao/messages";
                                    if (! namespace.equals("")) {
                                        prefix = xmlWriter.getPrefix(namespace);

                                        if (prefix == null) {
                                            prefix = generatePrefix(namespace);

                                            xmlWriter.writeStartElement(prefix,"emissaoTitulo", namespace);
                                            xmlWriter.writeNamespace(prefix, namespace);
                                            xmlWriter.setPrefix(prefix, namespace);

                                        } else {
                                            xmlWriter.writeStartElement(namespace,"emissaoTitulo");
                                        }

                                    } else {
                                        xmlWriter.writeStartElement("emissaoTitulo");
                                    }
                                

                                          if (localEmissaoTitulo==null){
                                              // write the nil attribute
                                              
                                                     throw new org.apache.axis2.databinding.ADBException("emissaoTitulo cannot be null!!");
                                                  
                                          }else{

                                        
                                                   xmlWriter.writeCharacters(localEmissaoTitulo);
                                            
                                          }
                                    
                                   xmlWriter.writeEndElement();
                              if (localSujeitoPassivoTracker){
                                            if (localSujeitoPassivo==null){
                                                 throw new org.apache.axis2.databinding.ADBException("sujeitoPassivo cannot be null!!");
                                            }
                                           localSujeitoPassivo.serialize(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","sujeitoPassivo"),
                                               factory,xmlWriter);
                                        }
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

                
                                      elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages",
                                                                      "matricula"));
                                 
                                        if (localMatricula != null){
                                            elementList.add(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(localMatricula));
                                        } else {
                                           throw new org.apache.axis2.databinding.ADBException("matricula cannot be null!!");
                                        }
                                    
                                      elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages",
                                                                      "numPedidoSite"));
                                 
                                        if (localNumPedidoSite != null){
                                            elementList.add(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(localNumPedidoSite));
                                        } else {
                                           throw new org.apache.axis2.databinding.ADBException("numPedidoSite cannot be null!!");
                                        }
                                    
                                      elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages",
                                                                      "pedidoDeSolicitador"));
                                 
                                elementList.add(
                                   org.apache.axis2.databinding.utils.ConverterUtil.convertToString(localPedidoDeSolicitador));
                            
                                      elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages",
                                                                      "estadoCorrectivo"));
                                 
                                        if (localEstadoCorrectivo != null){
                                            elementList.add(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(localEstadoCorrectivo));
                                        } else {
                                           throw new org.apache.axis2.databinding.ADBException("estadoCorrectivo cannot be null!!");
                                        }
                                    
                                      elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages",
                                                                      "indicadorPedidoComposto"));
                                 
                                        if (localIndicadorPedidoComposto != null){
                                            elementList.add(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(localIndicadorPedidoComposto));
                                        } else {
                                           throw new org.apache.axis2.databinding.ADBException("indicadorPedidoComposto cannot be null!!");
                                        }
                                    
                                      elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages",
                                                                      "codConservatoria"));
                                 
                                        if (localCodConservatoria != null){
                                            elementList.add(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(localCodConservatoria));
                                        } else {
                                           throw new org.apache.axis2.databinding.ADBException("codConservatoria cannot be null!!");
                                        }
                                    
                                      elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages",
                                                                      "tipoApresentacao"));
                                 
                                        if (localTipoApresentacao != null){
                                            elementList.add(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(localTipoApresentacao));
                                        } else {
                                           throw new org.apache.axis2.databinding.ADBException("tipoApresentacao cannot be null!!");
                                        }
                                    
                                      elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages",
                                                                      "regimeTransitorio"));
                                 
                                        if (localRegimeTransitorio != null){
                                            elementList.add(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(localRegimeTransitorio));
                                        } else {
                                           throw new org.apache.axis2.databinding.ADBException("regimeTransitorio cannot be null!!");
                                        }
                                    
                             if (localActo!=null) {
                                 for (int i = 0;i < localActo.length;i++){

                                    if (localActo[i] != null){
                                         elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages",
                                                                          "acto"));
                                         elementList.add(localActo[i]);
                                    } else {
                                        
                                               throw new org.apache.axis2.databinding.ADBException("acto cannot be null !!");
                                            
                                    }

                                 }
                             } else {
                                 
                                        throw new org.apache.axis2.databinding.ADBException("acto cannot be null!!");
                                    
                             }

                        
                                      elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages",
                                                                      "tipoPagamento"));
                                 
                                        if (localTipoPagamento != null){
                                            elementList.add(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(localTipoPagamento));
                                        } else {
                                           throw new org.apache.axis2.databinding.ADBException("tipoPagamento cannot be null!!");
                                        }
                                    
                                      elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages",
                                                                      "isencaoPagamento"));
                                 
                                        if (localIsencaoPagamento != null){
                                            elementList.add(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(localIsencaoPagamento));
                                        } else {
                                           throw new org.apache.axis2.databinding.ADBException("isencaoPagamento cannot be null!!");
                                        }
                                    
                                      elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages",
                                                                      "emissaoTitulo"));
                                 
                                        if (localEmissaoTitulo != null){
                                            elementList.add(org.apache.axis2.databinding.utils.ConverterUtil.convertToString(localEmissaoTitulo));
                                        } else {
                                           throw new org.apache.axis2.databinding.ADBException("emissaoTitulo cannot be null!!");
                                        }
                                     if (localSujeitoPassivoTracker){
                            elementList.add(new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages",
                                                                      "sujeitoPassivo"));
                            
                            
                                    if (localSujeitoPassivo==null){
                                         throw new org.apache.axis2.databinding.ADBException("sujeitoPassivo cannot be null!!");
                                    }
                                    elementList.add(localSujeitoPassivo);
                                }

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
        public static ArgApresentacaoAO parse(javax.xml.stream.XMLStreamReader reader) throws java.lang.Exception{
            ArgApresentacaoAO object =
                new ArgApresentacaoAO();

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
                    
                            if (!"ArgApresentacaoAO".equals(type)){
                                //find namespace for the prefix
                                java.lang.String nsUri = reader.getNamespaceContext().getNamespaceURI(nsPrefix);
                                return (ArgApresentacaoAO)novabase.itij.autoonline.ws.apresentacao.ExtensionMapper.getTypeObject(
                                     nsUri,type,reader);
                              }
                        

                  }
                

                }

                

                
                // Note all attributes that were handled. Used to differ normal attributes
                // from anyAttributes.
                java.util.Vector handledAttributes = new java.util.Vector();
                

                 
                    
                    reader.next();
                
                        java.util.ArrayList list9 = new java.util.ArrayList();
                    
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","matricula").equals(reader.getName())){
                                
                                    java.lang.String content = reader.getElementText();
                                    
                                              object.setMatricula(
                                                    org.apache.axis2.databinding.utils.ConverterUtil.convertToString(content));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","numPedidoSite").equals(reader.getName())){
                                
                                    java.lang.String content = reader.getElementText();
                                    
                                              object.setNumPedidoSite(
                                                    org.apache.axis2.databinding.utils.ConverterUtil.convertToString(content));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","pedidoDeSolicitador").equals(reader.getName())){
                                
                                    java.lang.String content = reader.getElementText();
                                    
                                              object.setPedidoDeSolicitador(
                                                    org.apache.axis2.databinding.utils.ConverterUtil.convertToBoolean(content));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","estadoCorrectivo").equals(reader.getName())){
                                
                                    java.lang.String content = reader.getElementText();
                                    
                                              object.setEstadoCorrectivo(
                                                    org.apache.axis2.databinding.utils.ConverterUtil.convertToString(content));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","indicadorPedidoComposto").equals(reader.getName())){
                                
                                    java.lang.String content = reader.getElementText();
                                    
                                              object.setIndicadorPedidoComposto(
                                                    org.apache.axis2.databinding.utils.ConverterUtil.convertToString(content));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","codConservatoria").equals(reader.getName())){
                                
                                    java.lang.String content = reader.getElementText();
                                    
                                              object.setCodConservatoria(
                                                    org.apache.axis2.databinding.utils.ConverterUtil.convertToString(content));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","tipoApresentacao").equals(reader.getName())){
                                
                                    java.lang.String content = reader.getElementText();
                                    
                                              object.setTipoApresentacao(
                                                    org.apache.axis2.databinding.utils.ConverterUtil.convertToString(content));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","regimeTransitorio").equals(reader.getName())){
                                
                                    java.lang.String content = reader.getElementText();
                                    
                                              object.setRegimeTransitorio(
                                                    org.apache.axis2.databinding.utils.ConverterUtil.convertToString(content));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","acto").equals(reader.getName())){
                                
                                    
                                    
                                    // Process the array and step past its final element's end.
                                    list9.add(novabase.itij.autoonline.ws.apresentacao.ActoIn.Factory.parse(reader));
                                                                
                                                        //loop until we find a start element that is not part of this array
                                                        boolean loopDone9 = false;
                                                        while(!loopDone9){
                                                            // We should be at the end element, but make sure
                                                            while (!reader.isEndElement())
                                                                reader.next();
                                                            // Step out of this element
                                                            reader.next();
                                                            // Step to next element event.
                                                            while (!reader.isStartElement() && !reader.isEndElement())
                                                                reader.next();
                                                            if (reader.isEndElement()){
                                                                //two continuous end elements means we are exiting the xml structure
                                                                loopDone9 = true;
                                                            } else {
                                                                if (new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","acto").equals(reader.getName())){
                                                                    list9.add(novabase.itij.autoonline.ws.apresentacao.ActoIn.Factory.parse(reader));
                                                                        
                                                                }else{
                                                                    loopDone9 = true;
                                                                }
                                                            }
                                                        }
                                                        // call the converter utility  to convert and set the array
                                                        
                                                        object.setActo((novabase.itij.autoonline.ws.apresentacao.ActoIn[])
                                                            org.apache.axis2.databinding.utils.ConverterUtil.convertToArray(
                                                                novabase.itij.autoonline.ws.apresentacao.ActoIn.class,
                                                                list9));
                                                            
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","tipoPagamento").equals(reader.getName())){
                                
                                    java.lang.String content = reader.getElementText();
                                    
                                              object.setTipoPagamento(
                                                    org.apache.axis2.databinding.utils.ConverterUtil.convertToString(content));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","isencaoPagamento").equals(reader.getName())){
                                
                                    java.lang.String content = reader.getElementText();
                                    
                                              object.setIsencaoPagamento(
                                                    org.apache.axis2.databinding.utils.ConverterUtil.convertToString(content));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","emissaoTitulo").equals(reader.getName())){
                                
                                    java.lang.String content = reader.getElementText();
                                    
                                              object.setEmissaoTitulo(
                                                    org.apache.axis2.databinding.utils.ConverterUtil.convertToString(content));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                else{
                                    // A start element we are not expecting indicates an invalid parameter was passed
                                    throw new org.apache.axis2.databinding.ADBException("Unexpected subelement " + reader.getLocalName());
                                }
                            
                                    
                                    while (!reader.isStartElement() && !reader.isEndElement()) reader.next();
                                
                                    if (reader.isStartElement() && new javax.xml.namespace.QName("http://itij.mj.pt/schemas/services/ao/apresentacao/messages","sujeitoPassivo").equals(reader.getName())){
                                
                                                object.setSujeitoPassivo(novabase.itij.autoonline.ws.apresentacao.Sujeito2.Factory.parse(reader));
                                              
                                        reader.next();
                                    
                              }  // End of if for expected property start element
                                
                                    else {
                                        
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
           
          