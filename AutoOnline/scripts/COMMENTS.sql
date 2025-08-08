------------------------------------------------------------------------------------
--
-- Comentários da tabela 'CODIGOS'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE CODIGOS IS 'Tabela com a lista dos códigos utilizados na aplicação.';
COMMENT ON COLUMN CODIGOS.ID IS 'Chave primária da tabela. Esta coluna é preenchida através do trigger CODIGOS_BF_INSERT recorrendo à sequência ID_CODIGOS.';
COMMENT ON COLUMN CODIGOS.CODIGO IS 'Código do tipo de código. Por exemplo, existe o código 0 para o tipo DI, e o código 0 para o tipo TV.';
COMMENT ON COLUMN CODIGOS.TIPO IS 'Tipo de código. À data da elaboração do presente documento existem os seguintes valores: DI – Documento de Identificação; TV – Tipo de Veículo; TD – Tipo de Documento; EP – Estado do Pedido; DO – Outro documento de Identificação.';
COMMENT ON COLUMN CODIGOS.ESTADO IS 'Indica o estado do registo (A – Activo; I – Inactivo). Caso esteja Activo é apresentado ao utilizador. Caso contrário apenas é utilizado para mostrar histórico.';
COMMENT ON COLUMN CODIGOS.DESCRICAO IS 'Descrição para o tipo de código.';
COMMENT ON COLUMN CODIGOS.ORDEM IS 'Ordem pela qual é apresentado ao utilizador nas comboboxes da aplicação.';
COMMENT ON COLUMN CODIGOS.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN CODIGOS.CRIADO_POR IS 'Login do utilizador que criou o registo.';
COMMENT ON COLUMN CODIGOS.ALTERADO_EM IS 'Data em que foi alterado pela última vez o registo.';
COMMENT ON COLUMN CODIGOS.ALTERADO_POR IS 'Login do utilizador que alterou o registo pela última vez.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'CONSERVATORIA'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE CONSERVATORIA IS 'Tabela com as conservatórias do registo automóvel com acesso à aplicação.';
COMMENT ON COLUMN CONSERVATORIA.ID IS 'Chave primária da tabela. Esta coluna é preenchida através do trigger CONSERVATORIA_BF_INSERT recorrendo à sequência ID_CONSERVATORIA.';
COMMENT ON COLUMN CONSERVATORIA.CODIGO IS 'Código (IMS) que permite identificar uma conservatória.';
COMMENT ON COLUMN CONSERVATORIA.NOME IS 'Nome da conservatória.';
COMMENT ON COLUMN CONSERVATORIA.MORADA IS 'Morada da conservatória.';
COMMENT ON COLUMN CONSERVATORIA.NIF IS 'Número de Identificação Fiscal da conservatória.';
COMMENT ON COLUMN CONSERVATORIA.EMAIL IS 'Email de contacto da conservatória.';
COMMENT ON COLUMN CONSERVATORIA.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN CONSERVATORIA.CRIADO_POR IS 'Login do utilizador que criou o registo.';
COMMENT ON COLUMN CONSERVATORIA.ALTERADO_EM IS 'Data em que foi alterado pela última vez o registo.';
COMMENT ON COLUMN CONSERVATORIA.ALTERADO_POR IS 'Login do utilizador que alterou o registo pela última vez.';
COMMENT ON COLUMN CONSERVATORIA.ARQUIVO IS 'Indica se a conservatória está ou não apta a proceder ao arquivo de documentação relativa aos pedidos.';
COMMENT ON COLUMN CONSERVATORIA.ORDENACAO IS 'Campo que serve como critério de ordenação da conservatória. Preenchido actualmente com a localidade da conservatória.';
COMMENT ON COLUMN CONSERVATORIA.ESTADO IS 'Indica se a conservatória está ou não activa na aplicação.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'UTILIZADORES'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE UTILIZADORES IS 'Tabela com a lista de utilizadores da aplicação. Podem ser utilizadores associados às conservatórias do registo automóvel ou utilizadores de supervisão destinados ao helpdesk.';
COMMENT ON COLUMN UTILIZADORES.ID IS 'Chave primária da tabela. Esta coluna é preenchida recorrendo à sequência ID_UTILIZADORES.';
COMMENT ON COLUMN UTILIZADORES.LOGIN IS 'Login do utilizador para acesso ao BackOffice do site.';
COMMENT ON COLUMN UTILIZADORES.PASSWORD IS 'Password atribuída ao utilizador. O valor encontra-se cifrado.';
COMMENT ON COLUMN UTILIZADORES.NOME IS 'Nome do utilizador.';
COMMENT ON COLUMN UTILIZADORES.EMAIL IS 'Email do utilizador.';
COMMENT ON COLUMN UTILIZADORES.PERFIL IS 'Perfil de acesso do utilizador: NULL – Utilizador "comum" de Conservatória; A – Perfil de Administrador de Conservatória; SA – Perfil de Administrador Geral.';
COMMENT ON COLUMN UTILIZADORES.COD_CONSERVATORIA IS 'Chave estrangeira para a tabela CONSERVATORIA, coluna CODIGO. Código da conservatória a que pertence o utilizador. Os utilizadores com perfil SA não devem estar associados a nenhuma conservatória.';
COMMENT ON COLUMN UTILIZADORES.ESTADO IS 'Estado o utilizador (A – Activo; I – Inactivo). O utilizador apenas consegue realizar o login no site caso esteja Activo.';
COMMENT ON COLUMN UTILIZADORES.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN UTILIZADORES.CRIADO_POR IS 'Login do utilizador que criou o registo';
COMMENT ON COLUMN UTILIZADORES.ALTERADO_EM IS 'Data em que foi alterado pela última vez o registo.';
COMMENT ON COLUMN UTILIZADORES.ALTERADO_POR IS 'Login do utilizador que alterou o registo pela última vez.';
COMMENT ON COLUMN UTILIZADORES.ULTIMO_ACESSO_EM IS 'Data do último login do utilizador.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'VO_CERTIFICADOS'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE VO_CERTIFICADOS IS 'Tabela que regista a informação dos certificados digitais utilizados para obter o acesso à área pública do site.';
COMMENT ON COLUMN VO_CERTIFICADOS.ID IS 'Chave primária da tabela. Esta coluna é preenchida recorrendo à sequência ID_VO_CERTIFICADOS.';
COMMENT ON COLUMN VO_CERTIFICADOS.NUM_SERIE IS 'Número de série do certificado digital.';
COMMENT ON COLUMN VO_CERTIFICADOS.NOME IS 'Nome do utilizador obtido através do certificado digital.';
COMMENT ON COLUMN VO_CERTIFICADOS.MORADA IS 'Morada do utilizador obtido através do certificado digital.';
COMMENT ON COLUMN VO_CERTIFICADOS.CODIGO_POSTAL4 IS 'Código postal (4 dígitos) do utilizador obtido através do certificado digital.';
COMMENT ON COLUMN VO_CERTIFICADOS.CODIGO_POSTAL3 IS 'Código postal (3 dígitos) do utilizador obtido através do certificado digital.';
COMMENT ON COLUMN VO_CERTIFICADOS.LOCALIDADE IS 'Localidade do utilizador obtido através do certificado digital.';
COMMENT ON COLUMN VO_CERTIFICADOS.EMAIL IS 'Endereço de email do utilizador obtido através do certificado digital.';
COMMENT ON COLUMN VO_CERTIFICADOS.NUM_DOCUMENTO IS 'Número do documento de identificação (bilhete de identidade ou número de cédula profissional) do utilizador obtido através do certificado digital.';
COMMENT ON COLUMN VO_CERTIFICADOS.TIPO IS 'Tipo de certificado digital: C – Cartão do Cidadão; A – Advogado; S – Solicitador; N – Notário; R - Revendedor; NF - Contribuinte; X – Não identificado.';
COMMENT ON COLUMN VO_CERTIFICADOS.ESTADO IS 'Estado do certificado: A – Activo; I – Inactivo. (Ou o certificado é desconhecido, ou no caso dos advogados, está suspenso na base de dados proveniente do SITAF); R – Revogado. Apenas com o estado Activo é que é concedido o acesso à aplicação.';
COMMENT ON COLUMN VO_CERTIFICADOS.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN VO_CERTIFICADOS.CRIADO_POR IS 'Login do utilizador que criou o registo.';
COMMENT ON COLUMN VO_CERTIFICADOS.ALTERADO_EM IS 'Data em que foi alterado pela última vez o registo.';
COMMENT ON COLUMN VO_CERTIFICADOS.ALTERADO_POR IS 'Login do utilizador que alterou o registo pela última vez.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'VO_PEDIDOS_REGISTO'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE VO_PEDIDOS_REGISTO IS 'Tabela com a informação dos pedidos de alteração de propriedade introduzidos na área pública do site.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.ID IS 'Chave primária da tabela. Esta coluna é preenchida recorrendo à sequência ID_VO_PEDIDOS_REGISTO.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.NUM_PEDIDO IS 'Número do pedido. Este número é atribuído pela camada aplicacional e tem o seguinte formato: XX/AAAA, onde: XX – Número sequencial obtido através da sequência ID_VO_NUM_PEDIDO; AAAA – Ano em que foi feito o registo.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_PEDIDO IS 'Data em foi realizado o pedido. É preenchida automaticamente com a data corrente.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_CONFIRMACAO IS 'Data em foi confirmado o pedido. Caso não exista aprovação online por parte do vendedor é preenchida com a data corrente no momento da inserção. Caso contrário é preenchida com a data em que o vendedor realizou a aprovação.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_NEGOCIO IS 'Data de venda introduzida pelo requerente.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.CHAVE IS 'Chave de acesso ao registo para aprovação on-line por parte do vendedor. Este atributo não está a ser utilizado actualmente.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.ESTADO IS 'Estado do pedido. Para obter a descrição do estado deverá ser cruzado com a tabela códigos: CODIGOS.CODIGO=VO_PEDIDOS_REGISTO.ESTADO AND CODIGOS.TIPO="E"’.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.MATRICULA IS 'Matrícula do veículo introduzida pelo utilizador.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.NUM_QUADRO IS 'Número do quadro do veículo, obtido através do web service do IMS para validação da matrícula.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.MARCA IS 'Marca do veículo, obtido através do web service do IMS para validação da matrícula.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.QUOTA_PARTE_ADQUIRIDA IS 'Quota-parte adquirida. Este atributo não está a ser utilizado actualmente.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.QUOTA_PARTE_PERT IS 'Quota-parte pertencente. Este atributo não está a ser utilizado actualmente.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.COD_CONSERVATORIA IS 'Código da conservatória à qual foi atribuída o pedido.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.VALOR IS 'Valor do emolumento a pagar, obtido através do web service do IMS para validação da matrícula.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.VALOR_ACERTO IS 'Valor do acerto introduzido pelo utilizador da conservatória.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_ACERTO IS 'Data do acerto.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DOC_CONFIRMACAO IS 'Número do documento de identificação do vendedor que deverá realizar a aprovação on-line do pedido.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.TIPO_CONFIRMACAO IS 'Tipo de certificado do vendedor que deverá realizar aprovação on-line do pedido: C – Cidadão; A – Advogado; S – Solicitador; N - Notário; R - Revendedor.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.TIPO_VEICULO IS 'Tipo de veículo introduzido pelo requerente: V – Veículo; R – Reboque.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.CONFIRMACAO_ONLINE IS 'Tipo de confirmação on-line requerida pelo requerente: S – Sem aprovação on-line; V – Aprovação on-line pelo vendedor, ou seu representante.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.VALOR_TOTAL IS 'Valor total a pagar. Este valor é calculado automaticamente pela camada aplicacional através da seguinte fórmula: VALOR + VALOR_REDUCAO + VALOR_AGRAVAMENTO + VALOR_IMPOSTO_SELO (quando aplicável).';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.VALOR_IMPOSTO_SELO IS 'Valor do imposto de selo a pagar, obtido através do web service do IMS para validação da matrícula.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.VALOR_AGRAVAMENTO IS 'Valor dependente da DATA_NEGOCIO.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.VALOR_REDUCAO IS 'Valor da redução on-line (50% da soma do valor do emolumento com o valor da multa).';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DESCRICAO_ACERTO IS 'Descrição do acerto introduzida pelo utilizador da conservatória.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.COMENTARIOS IS 'Despacho introduzido pelo utilizador da conservatória aquando da conclusão, motivo da correcção ou rejeição do pedido.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.URGENTE IS 'Indicação se o pedido foi solicitado com carácter de urgência (S – Sim; N – Não). Este atributo não está a ser utilizado actualmente.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.VALOR_URGENCIA IS 'Valor decorrente do pedido ser introduzido com carácter de urgência. Este atributo não está a ser utilizado actualmente.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_PUBLICACAO IS 'Data em o pedido ficou disponível para a conservatória proceder ao processamento. Esta data corresponde à data em que foi verificado o pagamento do pedido.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_ESTADO IS 'Data de actualização do estado do registo. Esta coluna é preenchida através do trigger VO_PEDIDOS_REGISTO_DATA_ESTADO.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.NUM_APRESENTACAO IS 'Número de apresentação no IMS, introduzido automaticamente pela rotina de Apresentação Automática.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.NUM_CONTA IS 'Número da conta no IMS, introduzido automaticamente pela rotina de Apresentação Automática.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.CRIADO_POR IS 'Login do utilizador que criou o registo.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.ALTERADO_EM IS 'Data em que foi alterado pela última vez o registo.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.ALTERADO_POR IS 'Login do utilizador que alterou o registo pela última vez.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.TIPO_PEDIDO IS 'Tipo do pedido.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.MONTANTE_PENHORA IS 'Montante da penhora do pedido do tipo "Penhora".';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DESCRITIVO_TRIBUNAL IS 'Designação do Tribunal do pedido do tipo "Penhora".';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.N_PROCESSO IS 'Número do processo do pedido do tipo "Penhora".';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_PAGAMENTO IS 'Data de pagamento do pedido.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.REFERENCIA_PAGAMENTO IS 'Referência de pagamento do pedido.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.ISENCAO_PAGAMENTO IS 'Isenção de pagamento do pedido do tipo "Penhora".';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_APRESENTACAO IS 'Data de apresentação no IMS, introduzido automaticamente pela aplicação.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_NOTIFICACAO IS 'Data em que foi enviada a notificação, para pedidos do tipo "Transitório".';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_ARQUIVO IS 'Data em que foram arquivados os documentos do pedido.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.CONSERVATORIA_ARQUIVO IS 'Conservatória em que foram arquivados os documentos do pedido.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DOCUMENTO_ARQUIVADO IS 'Indica se o pedido tem ou não documentos arquivados numa conservatória.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.RENTACAR IS 'Indica se o veículo é para rent-a-car.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.QUANTIA_RESERVA IS 'Quantia da reserva de propriedade.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.CLAUSULAPENAL_RESERVA IS 'Clausula penal da reserva de propriedade.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_INICIO_LOCACAO IS 'Data de ínicio da locação financeira.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_FIM_LOCACAO IS 'Data de fim da locação financeira.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_CONTRATO IS 'Data de contrato da locação finaceira.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.NUM_APRESENTACAO_REGISTO IS 'Número de apresentação do pedido a alterar.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_APRESENTACAO_REGISTO IS 'Data de apresentação do pedido a alterar.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.COMPOSTO_COM IS 'Tipo do outro acto que compõe o pedido (em pedidos compostos por dois actos).';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.NOME_ANTERIOR IS 'Anterior nome/designação a alterar.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.ID_REF_MB IS 'Identificador da referência multibanco criada para o pedido.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.QUANTIA_HPA IS 'Quantia relativa aos pedidos de "Hipoteca"/"Penhora"/"Arresto".';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.MOTIVO_SEGUNDA_VIA IS 'Motivo de pedido de 2ª Via de Certificado de Matrícula.';
COMMENT ON COLUMN VO_PEDIDOS_REGISTO.DATA_AA IS 'Data relativa aos pedidos de "Apreensão"/"Acção".';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'VO_INTERVENIENTES'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE VO_INTERVENIENTES IS 'Tabela com os intervenientes dos pedidos de registo.';
COMMENT ON COLUMN VO_INTERVENIENTES.ID IS 'Chave primária da tabela. Esta coluna é preenchida recorrendo à sequência ID_VO_INTERVENIENTES.';
COMMENT ON COLUMN VO_INTERVENIENTES.ID_CERTIFICADO IS 'Chave estrangeira para a tabela VO_CERTIFICADOS, coluna ID. Identificação do certificado utilizado para a introdução do pedido. Esta coluna apenas está preenchido para o comprador ou o seu representante (ver coluna QUALIDADE).';
COMMENT ON COLUMN VO_INTERVENIENTES.NUM_PEDIDO IS 'Chave estrangeira para a tabela VO_PEDIDOS_REGISTO, coluna NUM_PEDIDO. Número do pedido.';
COMMENT ON COLUMN VO_INTERVENIENTES.QUALIDADE IS 'Qualidade de intervenção.';
COMMENT ON COLUMN VO_INTERVENIENTES.NOME IS 'Nome do interveniente.';
COMMENT ON COLUMN VO_INTERVENIENTES.MORADA IS 'Morada do interveniente.';
COMMENT ON COLUMN VO_INTERVENIENTES.CODIGO_POSTAL4 IS 'Código postal (4 dígitos) do interveniente.';
COMMENT ON COLUMN VO_INTERVENIENTES.CODIGO_POSTAL3 IS 'Código postal (3 dígitos) do interveniente.';
COMMENT ON COLUMN VO_INTERVENIENTES.LOCALIDADE IS 'Localidade do interveniente.';
COMMENT ON COLUMN VO_INTERVENIENTES.EMAIL IS 'Endereço de email do interveniente.';
COMMENT ON COLUMN VO_INTERVENIENTES.TELEFONE IS 'Telefone do interveniente.';
COMMENT ON COLUMN VO_INTERVENIENTES.NIF IS 'Número de identificação fiscal ou número de pessoa colectiva do interveniente.';
COMMENT ON COLUMN VO_INTERVENIENTES.NUM_CERTIDAO IS 'Código da certidão on-line do registo comercial.';
COMMENT ON COLUMN VO_INTERVENIENTES.DOC_ID IS 'Tipo de documento de identificação. Para obter a descrição do estado deverá ser cruzado com a tabela códigos: CODIGOS.CODIGO=VO_INTERVENIENTES.DOC_ID AND CODIGOS.TIPO="DI".';
COMMENT ON COLUMN VO_INTERVENIENTES.NUM_DOC_ID IS 'Número do documento de identificação do interveniente.';
COMMENT ON COLUMN VO_INTERVENIENTES.OUTRO_DOC_ID IS 'Outro documento de identificação. Para obter a descrição do estado deverá ser cruzado com a tabela códigos: CODIGOS.CODIGO=VO_INTERVENIENTES.DOC_ID AND CODIGOS.TIPO="DO".';
COMMENT ON COLUMN VO_INTERVENIENTES.MAIOR_MENOR IS 'Indicação se o interveniente é maior ou menor (M – Maior; N – Menor';
COMMENT ON COLUMN VO_INTERVENIENTES.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN VO_INTERVENIENTES.CRIADO_POR IS 'Login do utilizador que criou o registo.';
COMMENT ON COLUMN VO_INTERVENIENTES.ALTERADO_EM IS 'Data em que foi alterado pela última vez o registo.';
COMMENT ON COLUMN VO_INTERVENIENTES.ALTERADO_POR IS 'Login do utilizador que alterou o registo pela última vez.';
COMMENT ON COLUMN VO_INTERVENIENTES.DATA_EMISSAO IS 'Data de emissão do documento de identificação.';
COMMENT ON COLUMN VO_INTERVENIENTES.ENTIDADE_EMITENTE IS 'Entidade que emitiu o documento de identificação.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'VO_REF_MB_PEDIDO'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE VO_REF_MB_PEDIDO IS 'Tabela com as referências Multibanco geradas para pagamento dos pedidos de registo. Esta tabela é preenchida com informação resultante a invocação do web service de pagamentos.';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.ID IS 'Chave primária da tabela e chave estrangeira para a tabela VO_PEDIDOS_REGISTO, coluna ID_REF_MB. Esta coluna é preenchida recorrendo à sequência ID_VO_REF_MB_PEDIDO.';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.DATA IS 'Data em foi realizado o pedido de geração de referência. É preenchida automaticamente com a data corrente.';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.ID_REFERENCIA IS 'Identificador da referência devolvida pelo web service de pagamentos. Este identificador é utilizado para a consulta de estado do pagamento.';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.ENTIDADE IS 'Código da entidade de pagamento devolvido pelo web service de pagamento.';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.REFERENCIA IS 'Referência de pagamento devolvido pelo web service de pagamento.';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.VALOR IS 'Valor a pagar. Igual à coluna VALOR_TOTAL da tabela VO_PEDIDOS_REGISTO. Nota: Optou-se colocar esta coluna por questões de performance.';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.ESTADO IS 'Estado o pagamento (Novo – Ainda não foi verificado o pagamento; Pago – O pagamento já foi realizado; ForaPrazo - O pagamento foi efectuado fora do prazo previsto.)';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.DATA_LIMITE IS 'Data limite para pagamento. A data limite é calculada com base no parâmetro de configuração da aplicação AO_DIAS_EXPIRACAO.';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.DATA_PAGAMENTO IS 'Data em que foi realizado o pagamento, devolvida pelo web service de pagamentos.';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.VALOR_PAGO IS 'Valor pago devolvido pelo web service de pagamentos.';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.CRIADO_POR IS 'Login do utilizador que criou o registo.';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.ALTERADO_EM IS 'Data em que foi alterado pela última vez o registo.';
COMMENT ON COLUMN VO_REF_MB_PEDIDO.ALTERADO_POR IS 'Login do utilizador que alterou o registo pela última vez.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'VO_DOCUMENTOS'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE VO_DOCUMENTOS IS 'Tabela com os documentos uploaded pelo utilizador e que estão associados a um pedido.';
COMMENT ON COLUMN VO_DOCUMENTOS.ID IS 'Chave primária da tabela. Esta coluna é preenchida recorrendo à sequência ID_VO_DOCUMENTOS.';
COMMENT ON COLUMN VO_DOCUMENTOS.CAMINHO IS 'Contador de número de ficheiro enviado para o FILENET. Esta coluna é preenchida recorrendo à sequência ID_COD_DOCUMENTO.';
COMMENT ON COLUMN VO_DOCUMENTOS.NOME IS 'Nome do ficheiro documento uploaded pelo utilizador.';
COMMENT ON COLUMN VO_DOCUMENTOS.ESTADO IS 'Estado do documento (Novo – Encontra-se activo e disponível para consulta; Removido – Foi removido pelo utilizador e deixa de estar disponível para consulta). Nota: O ficheiro nunca é removido fisicamente do file system.';
COMMENT ON COLUMN VO_DOCUMENTOS.NUM_PEDIDO IS 'Chave estrangeira para a tabela VO_PEDIDOS_REGISTO, coluna NUM_PEDIDO. Número do pedido.';
COMMENT ON COLUMN VO_DOCUMENTOS.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN VO_DOCUMENTOS.CRIADO_POR IS 'Login do utilizador que criou o registo.';
COMMENT ON COLUMN VO_DOCUMENTOS.ALTERADO_EM IS 'Data em que foi alterado pela última vez o registo.';
COMMENT ON COLUMN VO_DOCUMENTOS.ALTERADO_POR IS 'Login do utilizador que alterou o registo pela última vez.';
COMMENT ON COLUMN VO_DOCUMENTOS.ID_FILENET IS 'Código identificador do documento na aplicação FILENET.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'VO_EMISSAO_FACTURA'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE VO_EMISSAO_FACTURA IS 'Tabela com os dados relativos à emissão da factura dos pedidos do tipo "Penhora".';
COMMENT ON COLUMN VO_EMISSAO_FACTURA.ID IS 'Chave primária da tabela. Esta coluna é preenchida recorrendo à sequência ID_VO_EMISSAO_FACTURA.';
COMMENT ON COLUMN VO_EMISSAO_FACTURA.NUM_PEDIDO_FK IS 'Chave estrangeira para a tabela VO_PEDIDOS_REGISTO, coluna NUM_PEDIDO. Número do pedido.';
COMMENT ON COLUMN VO_EMISSAO_FACTURA.NOME IS 'Nome da entidade a incluir na factura.';
COMMENT ON COLUMN VO_EMISSAO_FACTURA.COD_POSTAL4 IS 'Código postal (4 dígitos) da entidade a incluir na factura';
COMMENT ON COLUMN VO_EMISSAO_FACTURA.COD_POSTAL3 IS 'Código postal (3 dígitos) da entidade a incluir na factura';
COMMENT ON COLUMN VO_EMISSAO_FACTURA.LOCALIDADE_POSTAL IS 'Localidade postal da entidade a incluir na factura.';
COMMENT ON COLUMN VO_EMISSAO_FACTURA.MORADA IS 'Morada da entidade a incluir na factura.';
COMMENT ON COLUMN VO_EMISSAO_FACTURA.NIF IS 'Número de identificação fiscal da entidade a incluir na factura.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'VO_HISTORICO_ESTADO'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE VO_HISTORICO_ESTADO IS 'Tabela com as alterações do estado de um pedido.';
COMMENT ON COLUMN VO_HISTORICO_ESTADO.ID IS 'Chave primária da tabela. Esta coluna é preenchida através do trigger VO_HISTORICO_ESTADO_BF_INSERT recorrendo à sequência ID_VO_HISTORICO_ESTADO.';
COMMENT ON COLUMN VO_HISTORICO_ESTADO.NUM_PEDIDO IS 'Chave estrangeira para a tabela VO_PEDIDOS_REGISTO, coluna NUM_PEDIDO. Número do pedido.';
COMMENT ON COLUMN VO_HISTORICO_ESTADO.DATA IS 'Data da alteração do estado do pedido.';
COMMENT ON COLUMN VO_HISTORICO_ESTADO.ESTADO IS 'Estado para o qual o pedido foi alterado.';
COMMENT ON COLUMN VO_HISTORICO_ESTADO.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN VO_HISTORICO_ESTADO.CRIADO_POR IS 'Login do utilizador que criou o registo.';
COMMENT ON COLUMN VO_HISTORICO_ESTADO.ALTERADO_EM IS 'Data em que foi alterado pela última vez o registo.';
COMMENT ON COLUMN VO_HISTORICO_ESTADO.ALTERADO_POR IS 'Login do utilizador que alterou o registo pela última vez.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'CHAVE_ACESSO'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE CHAVE_ACESSO IS 'Tabela que contém as chaves de acesso aos pedidos do tipo "Certidão".';
COMMENT ON COLUMN CHAVE_ACESSO.ID IS 'Chave primária da tabela. Esta coluna é preenchida recorrendo à sequência ID_CHAVE_ACESSO.';
COMMENT ON COLUMN CHAVE_ACESSO.NUM_PEDIDO IS 'Chave estrangeira para a tabela VO_PEDIDOS_REGISTO, coluna NUM_PEDIDO. Número do pedido.';
COMMENT ON COLUMN CHAVE_ACESSO.DATA_INICIAL IS 'Data inicial da validade da chave de acesso à certidão.';
COMMENT ON COLUMN CHAVE_ACESSO.DATA_FINAL IS 'Data final da validade da chave de acesso à certidão.';
COMMENT ON COLUMN CHAVE_ACESSO.CHAVE IS 'Código de acesso à certidão.';
COMMENT ON COLUMN CHAVE_ACESSO.ACTIVA IS 'Indica se a chave de acesso se encontra ou não activa.';
COMMENT ON COLUMN CHAVE_ACESSO.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN CHAVE_ACESSO.CRIADO_POR IS 'Login do utilizador que criou o registo.';
COMMENT ON COLUMN CHAVE_ACESSO.ALTERADO_EM IS 'Data em que foi alterado pela última vez o registo.';
COMMENT ON COLUMN CHAVE_ACESSO.ALTERADO_POR IS 'Login do utilizador que alterou o registo pela última vez.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'DISTRIBUICAO'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE DISTRIBUICAO IS 'Tabela com a distribuição de cada tipo de pedido por conservatória.';
COMMENT ON COLUMN DISTRIBUICAO.ID IS 'Chave primária da tabela. Esta coluna é preenchida recorrendo à sequência ID_DISTRIBUICAO.';
COMMENT ON COLUMN DISTRIBUICAO.COD_CONSERVATORIA IS 'Código da conservatória.';
COMMENT ON COLUMN DISTRIBUICAO.TIPO_PEDIDO IS 'Tipo de pedido.';
COMMENT ON COLUMN DISTRIBUICAO.PERCENTAGEM IS 'Percentagem máxima da distribuição dos pedidos para um tipo de pedido, numa conservatória.';
COMMENT ON COLUMN DISTRIBUICAO.N_PEDIDOS_DIST IS 'Número de pedidos de um tipo atribuidos à conservatória.';
COMMENT ON COLUMN DISTRIBUICAO.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN DISTRIBUICAO.CRIADO_POR IS 'Login do utilizador que criou o registo.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'DISTRIBUICAO_HELP'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE DISTRIBUICAO_HELP IS 'Tabela auxiliar à distribuição dos pedidos pelas conservatórias.';
COMMENT ON COLUMN DISTRIBUICAO_HELP.DATA_DIST IS 'Data da distribuição.';
COMMENT ON COLUMN DISTRIBUICAO_HELP.FREQ_DIST IS 'Número de pedidos distribuidos.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'DISTRIBUICAO_PRIORIDADE'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE DISTRIBUICAO_PRIORIDADE IS 'Tabela que contém as prioridades de atribuição de conservatórias aos pedidos compostos.';
COMMENT ON COLUMN DISTRIBUICAO_PRIORIDADE.ID IS 'Chave primária da tabela, preenchida manualmente.';
COMMENT ON COLUMN DISTRIBUICAO_PRIORIDADE.TIPO_PEDIDO_1 IS 'Tipo de pedido de um dos actos.';
COMMENT ON COLUMN DISTRIBUICAO_PRIORIDADE.TIPO_PEDIDO_2 IS 'Tipo de pedido do outro acto.';
COMMENT ON COLUMN DISTRIBUICAO_PRIORIDADE.RESULTADO IS 'Tipo de pedido ao qual é dada a prioridade na atribuição da conservatória.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'VO_CENTRO_ARBITRAL'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE VO_CENTRO_ARBITRAL IS 'Tabela que contém a indicação das adesões ao CASA.';
COMMENT ON COLUMN VO_CENTRO_ARBITRAL.ID IS 'Chave primária da tabela. Esta coluna é preenchida recorrendo à sequência ID_VO_CENTRO_ARBITRAL.';
COMMENT ON COLUMN VO_CENTRO_ARBITRAL.NUM_PEDIDO IS 'Chave estrangeira para a tabela VO_PEDIDOS_REGISTO, coluna NUM_PEDIDO. Número do pedido.';
COMMENT ON COLUMN VO_CENTRO_ARBITRAL.SUJ_ACTIVO IS 'Indica se o sujeito activo pretende aderir ao CASA.';
COMMENT ON COLUMN VO_CENTRO_ARBITRAL.SUJ_PASSIVO IS 'Indica se o sujeito passivo pretende aderir ao CASA.';
COMMENT ON COLUMN VO_CENTRO_ARBITRAL.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN VO_CENTRO_ARBITRAL.CRIADO_POR IS 'Login do utilizador que criou o registo.';
COMMENT ON COLUMN VO_CENTRO_ARBITRAL.ALTERADO_EM IS 'Data em que foi alterado pela última vez o registo.';
COMMENT ON COLUMN VO_CENTRO_ARBITRAL.ALTERADO_POR IS 'Login do utilizador que alterou o registo pela última vez.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'TB_CODIGOS_POSTAIS'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE TB_CODIGOS_POSTAIS IS 'Tabela que contém informação sobre os códigos postais.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.DD IS 'Código do Distrito.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.CC IS 'Código do Concelho.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.LLLL IS 'Código da localidade.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.LOCALIDADE IS 'Nome da localidade.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.ART_COD IS 'Código da Artéria.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.ART_TIPO IS 'Artéria - Tipo (Rua, Praça, etc).';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.PRI_PRE IS 'Primeira preposição';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.ART_TITULO IS 'Artéria - Titulo (Doutor, Eng.º, Professor, etc).';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.SEG_PREP IS 'Segunda preposição.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.ART_DESIGN IS 'Artéria - Designação.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.ART_LOCAL IS 'Artéria - Informação do Local/Zona.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.TROCO IS 'Descrição do troço.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.PORTA IS 'Número da porta do cliente.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.CLIENTE IS 'Nome do cliente.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.CP4 IS 'N.º do código postal.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.CP3 IS 'Extensão do n.º do código postal.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.CPALF IS 'Designação Postal.';
COMMENT ON COLUMN TB_CODIGOS_POSTAIS.ID_PK IS 'Chave primária da tabela.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'FERIADOS'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE FERIADOS IS 'Tabela que contém os feriados nacionais, locais e as interrupções de serviço das conservatórias.';
COMMENT ON COLUMN FERIADOS.ID IS 'Chave primária da tabela. Esta coluna é preenchida recorrendo à sequência ID_FERIADOS.';
COMMENT ON COLUMN FERIADOS.FERIADO IS 'Dia do feriado. Poderá assumir o formato "DD-MM", para feriados locais; ou "DD-MM-AAAA", para feriados nacionais ou interrupções de serviço.';
COMMENT ON COLUMN FERIADOS.TIPO_FERIADO IS 'Tipo de feriado. Poderá assumir os valores "N": Nacional; "L": Local; "I": Interrupção de Serviço.';
COMMENT ON COLUMN FERIADOS.COD_CONSERVATORIA IS 'Código da conservatória.';
COMMENT ON COLUMN FERIADOS.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN FERIADOS.CRIADO_POR IS 'Login do utilizador que criou o registo.';
COMMENT ON COLUMN FERIADOS.ALTERADO_EM IS 'Data em que foi alterado pela última vez o registo.';
COMMENT ON COLUMN FERIADOS.ALTERADO_POR IS 'Login do utilizador que alterou o registo pela última vez.';
COMMENT ON COLUMN FERIADOS.MOTIVO IS 'Motivo de criação da interrupção de serviço (apenas para feriados do tipo de interrupção de serviço).';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'DISTRIBUICAO_BACKUP'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE DISTRIBUICAO_BACKUP IS 'Tabela com o backup da tabela DISTRIBUICAO.';
COMMENT ON COLUMN DISTRIBUICAO_BACKUP.ID IS 'Chave primária da tabela.';
COMMENT ON COLUMN DISTRIBUICAO_BACKUP.COD_CONSERVATORIA IS 'Código da conservatória.';
COMMENT ON COLUMN DISTRIBUICAO_BACKUP.TIPO_PEDIDO IS 'Tipo de pedido.';
COMMENT ON COLUMN DISTRIBUICAO_BACKUP.PERCENTAGEM IS 'Percentagem máxima da distribuição dos pedidos para um tipo de pedido, numa conservatória.';
COMMENT ON COLUMN DISTRIBUICAO_BACKUP.N_PEDIDOS_DIST IS 'Número de pedidos de um tipo atribuidos à conservatória.';
COMMENT ON COLUMN DISTRIBUICAO_BACKUP.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN DISTRIBUICAO_BACKUP.CRIADO_POR IS 'Login do utilizador que criou o registo.';

------------------------------------------------------------------------------------
--
-- Comentários da tabela 'VO_SUPRIMENTOS'
--
------------------------------------------------------------------------------------
COMMENT ON TABLE VO_SUPRIMENTOS IS 'Tabela com a informação acerca dos Suprimentos (correções) associadas a um Pedido.';
COMMENT ON COLUMN VO_SUPRIMENTOS.ID IS 'Identificador Primário da Tabela.';
COMMENT ON COLUMN VO_SUPRIMENTOS.DATA_PUBLICACAO IS 'Data em o suprimento ficou disponível para a conservatória proceder ao processamento. Esta data corresponde à data em que foi verificado o pagamento do suprimento.';
COMMENT ON COLUMN VO_SUPRIMENTOS.ESTADO IS 'Estado do suprimento (0 - Aguarda Pagamento; 1 - Pago; 2 - Concluído; 3 - Cancelado)';
COMMENT ON COLUMN VO_SUPRIMENTOS.ID_REF_MB IS 'Identificador da referência multibanco criada para o suprimento.';
COMMENT ON COLUMN VO_SUPRIMENTOS.MOTIVO IS 'Motivo de criação do suprimento.';
COMMENT ON COLUMN VO_SUPRIMENTOS.NUM_PEDIDO IS 'Associação do suprimento ao respectivo pedido (pode ser composto).';
COMMENT ON COLUMN VO_SUPRIMENTOS.VALOR IS 'Valor a pagar pelo suprimento.';
COMMENT ON COLUMN VO_SUPRIMENTOS.CRIADO_EM IS 'Data em que foi criado o registo.';
COMMENT ON COLUMN VO_SUPRIMENTOS.CRIADO_POR IS 'Login do utilizador que criou o registo.';
COMMENT ON COLUMN VO_SUPRIMENTOS.ALTERADO_EM IS 'Data em que foi alterado pela última vez o registo.';
COMMENT ON COLUMN VO_SUPRIMENTOS.ALTERADO_POR IS 'Login do utilizador que alterou o registo pela última vez.';
