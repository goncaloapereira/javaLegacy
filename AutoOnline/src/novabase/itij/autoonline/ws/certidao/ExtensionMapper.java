
/**
 * ExtensionMapper.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:41 LKT)
 */

            package novabase.itij.autoonline.ws.certidao;
            /**
            *  ExtensionMapper class
            */
        
        public  class ExtensionMapper{

          public static java.lang.Object getTypeObject(java.lang.String namespaceURI,
                                                       java.lang.String typeName,
                                                       javax.xml.stream.XMLStreamReader reader) throws java.lang.Exception{

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/certidaoPermanente/messages".equals(namespaceURI) &&
                  "TipoOutput".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.certidao.TipoOutput.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "parametroGenericoType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.certidao.ParametroGenericoType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/certidaoPermanente/messages".equals(namespaceURI) &&
                  "Mensagem".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.certidao.Mensagem.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "AuditoriaType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.certidao.AuditoriaType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/certidaoPermanente/messages".equals(namespaceURI) &&
                  "DadosPesquisa".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.certidao.DadosPesquisa.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "parametrosGenericosType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.certidao.ParametrosGenericosType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/certidaoPermanente/messages".equals(namespaceURI) &&
                  "ArgRACertidaoPermanente".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.certidao.ArgRACertidaoPermanente.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/certidaoPermanente/messages".equals(namespaceURI) &&
                  "Matricula".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.certidao.Matricula.Factory.parse(reader);
                        

                  }

              
             throw new org.apache.axis2.databinding.ADBException("Unsupported type " + namespaceURI + " " + typeName);
          }

        }
    