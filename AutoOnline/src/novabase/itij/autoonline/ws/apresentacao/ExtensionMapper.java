
/**
 * ExtensionMapper.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:41 LKT)
 */

            package novabase.itij.autoonline.ws.apresentacao;
            /**
            *  ExtensionMapper class
            */
        
        public  class ExtensionMapper{

          public static java.lang.Object getTypeObject(java.lang.String namespaceURI,
                                                       java.lang.String typeName,
                                                       javax.xml.stream.XMLStreamReader reader) throws java.lang.Exception{

              
                  if (
                  "http://itij.mj.pt/schemas/services/ao/apresentacao/messages".equals(namespaceURI) &&
                  "Identificacao".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.apresentacao.Identificacao.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "AuditoriaType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.apresentacao.AuditoriaType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ao/apresentacao/messages".equals(namespaceURI) &&
                  "ActoOut".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.apresentacao.ActoOut.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ao/apresentacao/messages".equals(namespaceURI) &&
                  "DadosPesquisa".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.apresentacao.DadosPesquisa.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "parametroGenericoType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.apresentacao.ParametroGenericoType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ao/apresentacao/messages".equals(namespaceURI) &&
                  "TipoOutput".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.apresentacao.TipoOutput.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ao/apresentacao/messages".equals(namespaceURI) &&
                  "ActoIn".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.apresentacao.ActoIn.Factory.parse(reader);
                        

                  }

              
                  if (
                  "urn:SeeBeyond:soap".equals(namespaceURI) &&
                  "detail_type0".equals(typeName)){
                   
                            return  soap.seebeyond.Detail_type0.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ao/apresentacao/messages".equals(namespaceURI) &&
                  "Residencia".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.apresentacao.Residencia.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "parametrosGenericosType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.apresentacao.ParametrosGenericosType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ao/apresentacao/messages".equals(namespaceURI) &&
                  "Sujeito1".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.apresentacao.Sujeito1.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ao/apresentacao/messages".equals(namespaceURI) &&
                  "Sujeito2".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.apresentacao.Sujeito2.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ao/apresentacao/messages".equals(namespaceURI) &&
                  "ArgApresentacaoAO".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.apresentacao.ArgApresentacaoAO.Factory.parse(reader);
                        

                  }

              
             throw new org.apache.axis2.databinding.ADBException("Unsupported type " + namespaceURI + " " + typeName);
          }

        }
    