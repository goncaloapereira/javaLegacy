
/**
 * ExtensionMapper.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis2 version: 1.4.1  Built on : Aug 13, 2008 (05:03:41 LKT)
 */

            package novabase.itij.autoonline.ws.pagMbVisa;
            /**
            *  ExtensionMapper class
            */
        
        public  class ExtensionMapper{

          public static java.lang.Object getTypeObject(java.lang.String namespaceURI,
                                                       java.lang.String typeName,
                                                       javax.xml.stream.XMLStreamReader reader) throws java.lang.Exception{

              
                  if (
                  "http://itij.mj.gov.pt/webservices".equals(namespaceURI) &&
                  "IniciaTransaccaoCartaoCreditoResponse".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.pagMbVisa.IniciaTransaccaoCartaoCreditoResponse.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.gov.pt/webservices".equals(namespaceURI) &&
                  "ConsultaPagamentoRequest".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.pagMbVisa.ConsultaPagamentoRequest.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.gov.pt/webservices".equals(namespaceURI) &&
                  "ConsultaPagamentosResponse".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.pagMbVisa.ConsultaPagamentosResponse.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.gov.pt/webservices".equals(namespaceURI) &&
                  "DevolucaoTransaccaoCartaoCreditoRequest".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.pagMbVisa.DevolucaoTransaccaoCartaoCreditoRequest.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.gov.pt/webservices".equals(namespaceURI) &&
                  "ArrayOfPagamentoType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.pagMbVisa.ArrayOfPagamentoType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.gov.pt/webservices".equals(namespaceURI) &&
                  "ConsultaPagamentoResponse".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.pagMbVisa.ConsultaPagamentoResponse.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.gov.pt/webservices".equals(namespaceURI) &&
                  "FinalizaTransaccaoCartaoCreditoResponse".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.pagMbVisa.FinalizaTransaccaoCartaoCreditoResponse.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.gov.pt/webservices".equals(namespaceURI) &&
                  "FinalizaTransaccaoCartaoCreditoRequest".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.pagMbVisa.FinalizaTransaccaoCartaoCreditoRequest.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.gov.pt/webservices".equals(namespaceURI) &&
                  "PagamentoType".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.pagMbVisa.PagamentoType.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.gov.pt/webservices".equals(namespaceURI) &&
                  "GeraReferenciaMultibancoResponse".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.pagMbVisa.GeraReferenciaMultibancoResponse.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.gov.pt/webservices".equals(namespaceURI) &&
                  "IniciaTransaccaoCartaoCreditoRequest".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.pagMbVisa.IniciaTransaccaoCartaoCreditoRequest.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.gov.pt/webservices".equals(namespaceURI) &&
                  "GeraReferenciaMultibancoRequest".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.pagMbVisa.GeraReferenciaMultibancoRequest.Factory.parse(reader);
                        

                  }

              
                  if (
                  "http://itij.mj.gov.pt/webservices".equals(namespaceURI) &&
                  "ConsultaPagamentosRequest".equals(typeName)){
                   
                            return  novabase.itij.autoonline.ws.pagMbVisa.ConsultaPagamentosRequest.Factory.parse(reader);
                        

                  }

              
             throw new org.apache.axis2.databinding.ADBException("Unsupported type " + namespaceURI + " " + typeName);
          }

        }
    