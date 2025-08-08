
/**
 * ExtensionMapper.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:41 LKT)
 */

            package novabase.itij.autoonline.ws.matricula;
            /**
            *  ExtensionMapper class
            */
        
        public  class ExtensionMapper{

          public static java.lang.Object getTypeObject(java.lang.String namespaceURI,
                                                       java.lang.String typeName,
                                                       javax.xml.stream.XMLStreamReader reader) throws java.lang.Exception{

              
                  if (
                  "http://itij.mj.pt/schemas/services/ao/messages".equals(namespaceURI) &&
                  "AOOutput".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.matricula.AOOutput.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ao/messages".equals(namespaceURI) &&
                  "AOInput".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.matricula.AOInput.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ao/messages".equals(namespaceURI) &&
                  "AOExceptionType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.matricula.AOExceptionType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.pt/schemas/services/ao/messages".equals(namespaceURI) &&
                  "matricula".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.matricula.Matricula.Factory.parse(reader);
                        

                  }

              
             throw new org.apache.axis2.databinding.ADBException("Unsupported type " + namespaceURI + " " + typeName);
          }

        }
    