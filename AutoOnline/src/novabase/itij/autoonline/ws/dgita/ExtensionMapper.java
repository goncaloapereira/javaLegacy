
/**
 * ExtensionMapper.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:41 LKT)
 */

            package novabase.itij.autoonline.ws.dgita;
            /**
            *  ExtensionMapper class
            */
        
        public  class ExtensionMapper{

          public static java.lang.Object getTypeObject(java.lang.String namespaceURI,
                                                       java.lang.String typeName,
                                                       javax.xml.stream.XMLStreamReader reader) throws java.lang.Exception{

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "parametroGenericoType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.dgita.ParametroGenericoType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "AuditoriaType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.dgita.AuditoriaType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages".equals(namespaceURI) &&
                  "Texto128".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.dgita.Texto128.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages".equals(namespaceURI) &&
                  "Num9o".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.dgita.Num9O.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages".equals(namespaceURI) &&
                  "Texto4o".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.dgita.Texto4O.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages".equals(namespaceURI) &&
                  "Mensagem".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.dgita.Mensagem.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/data/auditoria".equals(namespaceURI) &&
                  "parametrosGenericosType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.dgita.ParametrosGenericosType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages".equals(namespaceURI) &&
                  "ArgDGITAValidaCredencial".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.dgita.ArgDGITAValidaCredencial.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/dgita/validaCredencial/messages".equals(namespaceURI) &&
                  "Num4".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.dgita.Num4.Factory.parse(reader);
                        

                  }

              
             throw new org.apache.axis2.databinding.ADBException("Unsupported type " + namespaceURI + " " + typeName);
          }

        }
    