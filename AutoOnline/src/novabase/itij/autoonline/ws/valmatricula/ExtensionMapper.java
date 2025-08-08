
/**
 * ExtensionMapper.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:41 LKT)
 */

            package novabase.itij.autoonline.ws.valmatricula;
            /**
            *  ExtensionMapper class
            */
        
        public  class ExtensionMapper{

          public static java.lang.Object getTypeObject(java.lang.String namespaceURI,
                                                       java.lang.String typeName,
                                                       javax.xml.stream.XMLStreamReader reader) throws java.lang.Exception{

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/valMatriculaObtImposto/messages".equals(namespaceURI) &&
                  "TipoOutput".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.valmatricula.TipoOutput.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "parametroGenericoType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.valmatricula.ParametroGenericoType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/valMatriculaObtImposto/messages".equals(namespaceURI) &&
                  "Mensagem".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.valmatricula.Mensagem.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "AuditoriaType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.valmatricula.AuditoriaType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/valMatriculaObtImposto/messages".equals(namespaceURI) &&
                  "DadosPesquisa".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.valmatricula.DadosPesquisa.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "parametrosGenericosType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.valmatricula.ParametrosGenericosType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/valMatriculaObtImposto/messages".equals(namespaceURI) &&
                  "Matricula".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.valmatricula.Matricula.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ra/valMatriculaObtImposto/messages".equals(namespaceURI) &&
                  "ArgRAValMatriculaObtImposto".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.valmatricula.ArgRAValMatriculaObtImposto.Factory.parse(reader);
                        

                  }

              
             throw new org.apache.axis2.databinding.ADBException("Unsupported type " + namespaceURI + " " + typeName);
          }

        }
    