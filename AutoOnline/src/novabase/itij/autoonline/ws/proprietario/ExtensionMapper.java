
/**
 * ExtensionMapper.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:41 LKT)
 */

            package novabase.itij.autoonline.ws.proprietario;
            /**
            *  ExtensionMapper class
            */
        
        public  class ExtensionMapper{

          public static java.lang.Object getTypeObject(java.lang.String namespaceURI,
                                                       java.lang.String typeName,
                                                       javax.xml.stream.XMLStreamReader reader) throws java.lang.Exception{

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/validaproprietario/messages".equals(namespaceURI) &&
                  "Matricula".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.proprietario.Matricula.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "parametroGenericoType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.proprietario.ParametroGenericoType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/validaproprietario/messages".equals(namespaceURI) &&
                  "Texto2".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.proprietario.Texto2.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/validaproprietario/messages".equals(namespaceURI) &&
                  "Texto9".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.proprietario.Texto9.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "AuditoriaType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.proprietario.AuditoriaType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/validaproprietario/messages".equals(namespaceURI) &&
                  "TipoIdProprietario".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.proprietario.TipoIdProprietario.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/validaproprietario/messages".equals(namespaceURI) &&
                  "Mensagem".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.proprietario.Mensagem.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "parametrosGenericosType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.proprietario.ParametrosGenericosType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/validaproprietario/messages".equals(namespaceURI) &&
                  "DadosPesquisa".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.proprietario.DadosPesquisa.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/validaproprietario/messages".equals(namespaceURI) &&
                  "TipoOutput".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.proprietario.TipoOutput.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/validaproprietario/messages".equals(namespaceURI) &&
                  "ArgRaValidaProprietario".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.proprietario.ArgRaValidaProprietario.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/validaproprietario/messages".equals(namespaceURI) &&
                  "Texto160".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.proprietario.Texto160.Factory.parse(reader);
                        

                  }

              
             throw new org.apache.axis2.databinding.ADBException("Unsupported type " + namespaceURI + " " + typeName);
          }

        }
    