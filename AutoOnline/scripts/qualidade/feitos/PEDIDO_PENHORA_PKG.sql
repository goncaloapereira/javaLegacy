
  CREATE OR REPLACE PACKAGE "DUAOL1_USER"."PEDIDO_PENHORA_PKG" AS

  PROCEDURE INSERE_PEDIDO_PENHORA_PROC
    ( matricula IN VARCHAR2
    , marca IN VARCHAR2
    , n_quadro_veiculo IN VARCHAR2
    , tipo_veiculo IN VARCHAR2
    , montante_penhora IN NUMBER
    , descritivo_tribunal IN VARCHAR2
    , num_processo IN VARCHAR2
    , data_pagamento IN NUMBER
    , ref_pagamento IN NUMBER
    , isencao_pagamento IN VARCHAR2
    , codigo_acto in VARCHAR2
    , estado_pedido in VARCHAR2
    , tipo_confirmacao in VARCHAR2
    , req_qualidade_interveniente IN VARCHAR2
    , req_num_cedula IN VARCHAR2
    , req_email IN VARCHAR2
    , req_nome IN VARCHAR2
    , req_cod_postal4 IN VARCHAR2
    , req_cod_postal3 IN VARCHAR2
    , req_localidade_postal IN VARCHAR2
    , req_morada IN VARCHAR2
    , req_nif IN NUMBER
    , fact_nome IN VARCHAR2
    , fact_cod_postal4 IN VARCHAR2
    , fact_cod_postal3 IN VARCHAR2
    , fact_localidade_postal IN VARCHAR2
    , fact_morada IN VARCHAR2
    , fact_nif IN NUMBER
    , act_qualidade_interveniente IN VARCHAR2
    , act_tipo_identificacao IN NUMBER
    , act_num_identificacao IN VARCHAR2
    , act_nif IN NUMBER
    , act_nome IN VARCHAR2
    , act_ind_solteiro_menor IN VARCHAR2
    , act_cod_postal4 IN VARCHAR2
    , act_cod_postal3 IN VARCHAR2
    , act_localidade_postal IN VARCHAR2
    , act_morada IN VARCHAR2
    , pas_qualidade_interveniente IN VARCHAR2
    , pas_tipo_identificacao IN NUMBER
    , pas_num_identificacao IN VARCHAR2
    , pas_nif IN NUMBER
    , pas_nome IN VARCHAR2
    , pas_ind_solteiro_menor IN VARCHAR2
    , pas_cod_postal4 IN VARCHAR2
    , pas_cod_postal3 IN VARCHAR2
    , pas_localidade_postal IN VARCHAR2
    , pas_morada IN VARCHAR2
    , emolumento IN NUMBER
    , imposto_selo IN NUMBER
    , out_ind_conclusao_pedido OUT NUMBER
    , out_descritivo_erro OUT VARCHAR2
    , out_num_pedido OUT VARCHAR2
    , out_data_pedido OUT NUMBER
    );  

END PEDIDO_PENHORA_PKG;
/
CREATE OR REPLACE PACKAGE BODY "DUAOL1_USER"."PEDIDO_PENHORA_PKG" AS

  PROCEDURE INSERE_PEDIDO_PENHORA_PROC
    ( matricula IN VARCHAR2
    , marca IN VARCHAR2
    , n_quadro_veiculo IN VARCHAR2
    , tipo_veiculo IN VARCHAR2
    , montante_penhora IN NUMBER
    , descritivo_tribunal IN VARCHAR2
    , num_processo IN VARCHAR2
    , data_pagamento IN NUMBER
    , ref_pagamento IN NUMBER
    , isencao_pagamento IN VARCHAR2
    , codigo_acto in VARCHAR2
    , estado_pedido in VARCHAR2
    , tipo_confirmacao in VARCHAR2
    , req_qualidade_interveniente IN VARCHAR2
    , req_num_cedula IN VARCHAR2
    , req_email IN VARCHAR2
    , req_nome IN VARCHAR2
    , req_cod_postal4 IN VARCHAR2
    , req_cod_postal3 IN VARCHAR2
    , req_localidade_postal IN VARCHAR2
    , req_morada IN VARCHAR2
    , req_nif IN NUMBER
    , fact_nome IN VARCHAR2
    , fact_cod_postal4 IN VARCHAR2
    , fact_cod_postal3 IN VARCHAR2
    , fact_localidade_postal IN VARCHAR2
    , fact_morada IN VARCHAR2
    , fact_nif IN NUMBER
    , act_qualidade_interveniente IN VARCHAR2
    , act_tipo_identificacao IN NUMBER
    , act_num_identificacao IN VARCHAR2
    , act_nif IN NUMBER
    , act_nome IN VARCHAR2
    , act_ind_solteiro_menor IN VARCHAR2
    , act_cod_postal4 IN VARCHAR2
    , act_cod_postal3 IN VARCHAR2
    , act_localidade_postal IN VARCHAR2
    , act_morada IN VARCHAR2
    , pas_qualidade_interveniente IN VARCHAR2
    , pas_tipo_identificacao IN NUMBER
    , pas_num_identificacao IN VARCHAR2
    , pas_nif IN NUMBER
    , pas_nome IN VARCHAR2
    , pas_ind_solteiro_menor IN VARCHAR2
    , pas_cod_postal4 IN VARCHAR2
    , pas_cod_postal3 IN VARCHAR2
    , pas_localidade_postal IN VARCHAR2
    , pas_morada IN VARCHAR2
    , emolumento IN NUMBER
    , imposto_selo IN NUMBER
    , out_ind_conclusao_pedido OUT NUMBER
    , out_descritivo_erro OUT VARCHAR2
    , out_num_pedido OUT VARCHAR2
    , out_data_pedido OUT NUMBER
    ) AS
    
  num_pedido  VARCHAR2(15);
  dt DATE;
  
  tipo_pedido VARCHAR(1) := 'P';
  estado NUMBER := 2;
  codigo_conservatoria VARCHAR2(40) := 'CRAL';
  
  tipo_id NUMBER := 3;
  tmp_isencao_pagamento VARCHAR2(1) := 'S';
  
  valor_reducao NUMBER := -1 * emolumento / 2;
  
  valor_total NUMBER := emolumento + imposto_selo + valor_reducao;
      
  BEGIN
    
    SELECT CONCAT(TO_CHAR(ID_VO_NUM_PEDIDO.NEXTVAL),CONCAT('/',TO_CHAR(SYSDATE,'YYYY'))) into num_pedido FROM DUAL;
    
    DBMS_APPLICATION_INFO.SET_CLIENT_INFO('_PEDIDO_PENHORA_PKG_');
    
    IF isencao_pagamento IS NOT NULL THEN
      tmp_isencao_pagamento := isencao_pagamento;
    END IF;
    
    INSERT INTO VO_PEDIDOS_REGISTO (
      NUM_PEDIDO
      , ESTADO
      , MATRICULA
      , NUM_QUADRO
      , MARCA
      , COD_CONSERVATORIA
      , TIPO_CONFIRMACAO
      , TIPO_VEICULO
      , TIPO_PEDIDO
      , MONTANTE_PENHORA
      , DESCRITIVO_TRIBUNAL
      , N_PROCESSO
      , DATA_PAGAMENTO
      , REFERENCIA_PAGAMENTO
      , ISENCAO_PAGAMENTO
      , VALOR
      , VALOR_IMPOSTO_SELO
      , VALOR_REDUCAO
      , VALOR_TOTAL
    ) VALUES (
      num_pedido
      , estado
      , matricula
      , n_quadro_veiculo
      , marca
      , codigo_conservatoria
      , tipo_confirmacao
      , tipo_veiculo
      , tipo_pedido
      , montante_penhora
      , descritivo_tribunal
      , num_processo
      , TO_DATE(TO_CHAR(data_pagamento, '99999999'), 'YYYYMMDD')
      , ref_pagamento
      , tmp_isencao_pagamento
      , emolumento
      , imposto_selo
      , valor_reducao
      , valor_total
    );
      
    INSERT INTO VO_INTERVENIENTES (
      NUM_PEDIDO
      , QUALIDADE
      , NOME
      , MORADA
      , CODIGO_POSTAL4
      , CODIGO_POSTAL3
      , LOCALIDADE
      , EMAIL
      , NIF
      , DOC_ID
      , NUM_DOC_ID
    ) VALUES (
      num_pedido
      , req_qualidade_interveniente
      , req_nome
      , req_morada
      , req_cod_postal4
      , req_cod_postal3
      , req_localidade_postal
      , req_email
      , req_nif
      , 2
      , req_num_cedula
    );
    
    INSERT INTO VO_EMISSAO_FACTURA (
      NUM_PEDIDO_FK
      , NOME
      , COD_POSTAL4
      , COD_POSTAL3
      , LOCALIDADE_POSTAL
      , MORADA
      , NIF
    ) VALUES (
      num_pedido
      , fact_nome
      , fact_cod_postal4
      , fact_cod_postal3
      , fact_localidade_postal
      , fact_morada
      , fact_nif
    );
    
    IF act_tipo_identificacao <> 3 THEN
      tipo_id :=  act_tipo_identificacao - 1;
    END IF;

    INSERT INTO VO_INTERVENIENTES (
      NUM_PEDIDO
      , QUALIDADE
      , NOME
      , MORADA
      , CODIGO_POSTAL4
      , CODIGO_POSTAL3
      , LOCALIDADE
      , NIF
      , DOC_ID
      , NUM_DOC_ID
      , MAIOR_MENOR
    ) VALUES (
      num_pedido
      , act_qualidade_interveniente
      , act_nome
      , act_morada
      , act_cod_postal4
      , act_cod_postal3
      , act_localidade_postal
      , act_nif
      , tipo_id
      , act_num_identificacao
      , act_ind_solteiro_menor
    );
    
    tipo_id := 3;
    IF pas_tipo_identificacao <> 3 THEN
      tipo_id := pas_tipo_identificacao - 1;
    END IF;
    
    INSERT INTO VO_INTERVENIENTES (
      NUM_PEDIDO
      , QUALIDADE
      , NOME
      , MORADA
      , CODIGO_POSTAL4
      , CODIGO_POSTAL3
      , LOCALIDADE
      , NIF
      , DOC_ID
      , NUM_DOC_ID
      , MAIOR_MENOR
    ) VALUES (
      num_pedido
      , pas_qualidade_interveniente
      , pas_nome
      , pas_morada
      , pas_cod_postal4
      , pas_cod_postal3
      , pas_localidade_postal
      , pas_nif
      , tipo_id
      , pas_num_identificacao
      , pas_ind_solteiro_menor
    );
      
      out_ind_conclusao_pedido := TO_NUMBER('00', '99');
      out_num_pedido := num_pedido;
      out_descritivo_erro := NULL;
      
      SELECT SYSDATE into dt FROM DUAL;
      
      out_data_pedido := TO_NUMBER(TO_CHAR(dt, 'YYYYMMDD'), '99999999');
      
      EXCEPTION
        WHEN OTHERS THEN
          out_ind_conclusao_pedido := TO_NUMBER('02', '99');
          out_descritivo_erro := SQLERRM;
    
  END INSERE_PEDIDO_PENHORA_PROC;

END PEDIDO_PENHORA_PKG;
/
 