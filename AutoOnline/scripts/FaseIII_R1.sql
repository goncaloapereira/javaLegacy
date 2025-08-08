CALL dbms_application_info.set_client_info('_ALTERSCHEMA_FASE3_');

------------------------------------------------------------------------------------
--
-- Alteracoes na tabela 'CONSERVATORIA'
--
------------------------------------------------------------------------------------
ALTER TABLE CONSERVATORIA ADD ARQUIVO NUMBER(1) NULL;
UPDATE CONSERVATORIA SET ARQUIVO = 0;
UPDATE CONSERVATORIA SET ARQUIVO = 1 WHERE CODIGO IN ('CRAL', '1312301', '0303601', '0603601');
INSERT INTO CONSERVATORIA (CODIGO, TERM, NOME, LIMITE_PEDIDOS, ARQUIVO) VALUES ('1106000', 'LRAIRN', 'Instituto de Registos e Notariado', 0, 0);
COMMIT;

/*
-- Em producao ja se encontram os nomes correctos
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial e Automóvel de Abrantes' WHERE CODIGO = '1401101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial, e de Automóveis de Águeda' WHERE CODIGO = '0101101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial e Comercial de Albergaria-a-Velha' WHERE CODIGO = '0102101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial e Comercial de Albufeira' WHERE CODIGO = '0801101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil, Predial, Comercial e Automóveis de Almeirim' WHERE CODIGO = '1403401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial e Automóveis de Amarante' WHERE CODIGO = '1301101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial, Comercial, Navios e Automóveis de Aveiro' WHERE CODIGO = '0105101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Civil, Predial e Comercial da Batalha' WHERE CODIGO = '1004401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial, Comercial, Automóveis e Serviços Notariais de Beja' WHERE CODIGO = '0205101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil, Predial e Comercial de Benavente' WHERE CODIGO = '1405401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Comercial e de Automóveis de Braga' WHERE CODIGO = '0303601';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial e Comercial de Bragança' WHERE CODIGO = '0402101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Civil e Predial de Caminha' WHERE CODIGO = '1602401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial Comercial e de Automóveis de Castelo Branco' WHERE CODIGO = '0502101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Civil, Predial, Comercial e Automóveis de Castelo de Paiva' WHERE CODIGO = '0106401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil, Predial, Comercial e Automóveis de Celorico de Basto' WHERE CODIGO = '0305401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial e Automóveis de Chaves' WHERE CODIGO = '1703101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Comercial e Automóveis de Coimbra' WHERE CODIGO = '0603601';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial, Comercial e Automóvel da Covilhã' WHERE CODIGO = '0503101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial de Elvas' WHERE CODIGO = '1207101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil, Predial e Comercial de Entroncamento' WHERE CODIGO = '1410401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial e Automóvel de Espinho' WHERE CODIGO = '0107101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial e Automóveis de Estarreja' WHERE CODIGO = '0108101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial, Comercial e Automóveis de Estremoz' WHERE CODIGO = '0704101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial, Comercial e Automóvel de Évora' WHERE CODIGO = '0705101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial e Automóvel de Fafe' WHERE CODIGO = '0307101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial, Comercial e de Automóveis de Faro' WHERE CODIGO = '0805101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial e Comercial de Felgueiras' WHERE CODIGO = '1303101';
UPDATE CONSERVATORIA SET NOME =  '1ª Conservatória do Registo Predial da Figueira da Foz' WHERE CODIGO = '0605101';
UPDATE CONSERVATORIA SET NOME =  '2ª Conservatória do Registo Predial e Comercial da Figueira da Foz' WHERE CODIGO = '0605102';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial, Comercial e Automóvel da Guarda' WHERE CODIGO = '0907101';
UPDATE CONSERVATORIA SET NOME =  '2ª Conservatória do Registo Predial de Guimarães' WHERE CODIGO = '0308102';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil, Predial e Comercial de Lagoa - Algarve' WHERE CODIGO = '0806401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial e de Automóveis de Lagos' WHERE CODIGO = '0807101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial de Lamego' WHERE CODIGO = '1805101';
UPDATE CONSERVATORIA SET NOME =  '2ª Conservatória do Registo Predial e Automóvel de Leiria' WHERE CODIGO = '1009102';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil, Predial e Comercial de Lousada' WHERE CODIGO = '1305401';
UPDATE CONSERVATORIA SET NOME =  '1ª Conservatória do Registo Predial da Maia' WHERE CODIGO = '1306101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial e Comercial de Marco de Canaveses' WHERE CODIGO = '1307101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial e Automóvel de Mirandela' WHERE CODIGO = '0407101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil e Predial de Monção' WHERE CODIGO = '1604401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial e Automóveis de Montemor o Novo' WHERE CODIGO = '0706101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial e Comercial de Odemira' WHERE CODIGO = '0211101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Civil e Automóveis de Olhão' WHERE CODIGO = '0810101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória Registo Predial, Comercial e Automóveis de Oliveira de Azeméis' WHERE CODIGO = '0113101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Civil e Predial de Oliveira do Bairro' WHERE CODIGO = '0114401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial de Oliveira do Hospital' WHERE CODIGO = '0611401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial, Comercial e Automóveis de Ourém' WHERE CODIGO = '1421101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil, Predial e Comercial de Ourique' WHERE CODIGO = '0212401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial de Ovar' WHERE CODIGO = '0115101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil, Predial e Comercial de Paços de Ferreira' WHERE CODIGO = '1309401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial, Comercial e Automóveis de Paredes' WHERE CODIGO = '1310101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial e de Automóveis de Penafiel' WHERE CODIGO = '1311101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial e Comercial de Peniche' WHERE CODIGO = '1014101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial e Automóveis de Peso da Régua' WHERE CODIGO = '1708101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Civil e Predial e Cartório de Pinhel' WHERE CODIGO = '0910401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória Registo Predial e Comercial Ponte de Lima' WHERE CODIGO = '1607101';
UPDATE CONSERVATORIA SET NOME = 'Conservatória do Registo Predial e Comercial de Portalegre' WHERE CODIGO = '1214101';
UPDATE CONSERVATORIA SET NOME = 'Conservatória do Registo de Automóveis do Porto' WHERE CODIGO = '1312301';
UPDATE CONSERVATORIA SET NOME = 'Conservatória do Registo Civil, Predial, Comercial e Automóveis de Porto de Mós' WHERE CODIGO = '1016401';
UPDATE CONSERVATORIA SET NOME = 'Conservatória do Registos Civil, Predial, Comercial e de Automóveis da Póvoa do Lanhoso' WHERE CODIGO = '0309401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Civil, Predial e Comercial de São Brás de Alportel' WHERE CODIGO = '0812401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Civil, Predial, Comercial e Automóvel de Salvaterra de Magos' WHERE CODIGO = '1415401';
UPDATE CONSERVATORIA SET NOME =  '2ª Conservatória do Registo Predial de Santa Maria da Feira' WHERE CODIGO = '0109102';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial, Comercial e Automóveis de Santarém' WHERE CODIGO = '1416101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial e Comercial de Santo Tirso' WHERE CODIGO = '1314101';
UPDATE CONSERVATORIA SET NOME =  '1.ª Conservatória do Registo Predial de Setúbal' WHERE CODIGO = '1512101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial e Comercial de Tomar' WHERE CODIGO = '1418101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial e Comercial de Tondela' WHERE CODIGO = '1821101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial e Comercial de Torres Novas' WHERE CODIGO = '1419101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial e Comercial da Trofa' WHERE CODIGO = '1318101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil e Predial de Vale de Cambra' WHERE CODIGO = '0119401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil, Predial, Comercial e Automóveis de Valença' WHERE CODIGO = '1608401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Predial e Comercial de Viana do Castelo' WHERE CODIGO = '1609101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Civil, Predial e Comercial de Vila Nova de Cerveira' WHERE CODIGO = '1610401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial de Vila Nova de Famalicão' WHERE CODIGO = '0312101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Comercial de Vila Nova de Gaia' WHERE CODIGO = '1317201';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial, Comercial e Automóveis de Vila Real' WHERE CODIGO = '1714101';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial e Comercial de Vila Real de Santo António' WHERE CODIGO = '0816401';
UPDATE CONSERVATORIA SET NOME =  '2ª Conservatória do Registo Predial e Automóvel de Viseu' WHERE CODIGO = '1823102';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil e Predial de Vizela' WHERE CODIGO = '0314401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil, Predial e Comercial de Vouzela' WHERE CODIGO = '1824401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Civil, Predial, Comercial e Notário de Ferreira do Alentejo' WHERE CODIGO = '0208401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Predial e Comercial de Odivelas' WHERE CODIGO = '1107103';
UPDATE CONSERVATORIA SET NOME =  'Conservatória dos Registos Civil, Predial e Comercial de Reguengos de Monsaraz' WHERE CODIGO = '0711401';
UPDATE CONSERVATORIA SET NOME =  'Conservatória do Registo Automóvel de Lisboa' WHERE CODIGO = 'CRAL';
COMMIT;
*/
------------------------------------------------------------------------------------
--
-- Novos campos da tabela 'VO_PEDIDOS_REGISTO'
--
------------------------------------------------------------------------------------
ALTER TABLE VO_PEDIDOS_REGISTO ADD DATA_ARQUIVO DATE NULL;
ALTER TABLE VO_PEDIDOS_REGISTO ADD CONSERVATORIA_ARQUIVO VARCHAR2(40) NULL;
ALTER TABLE VO_PEDIDOS_REGISTO ADD DOCUMENTO_ARQUIVADO NUMBER(1) NULL;
ALTER TABLE VO_PEDIDOS_REGISTO ADD RENTACAR VARCHAR2(1) NULL;
ALTER TABLE VO_PEDIDOS_REGISTO ADD QUANTIA_RESERVA NUMBER(15,2) NULL;
ALTER TABLE VO_PEDIDOS_REGISTO ADD CLAUSULAPENAL_RESERVA NUMBER(15,2) NULL;
ALTER TABLE VO_PEDIDOS_REGISTO ADD DATA_INICIO_LOCACAO DATE NULL;
ALTER TABLE VO_PEDIDOS_REGISTO ADD DATA_FIM_LOCACAO DATE NULL;
ALTER TABLE VO_PEDIDOS_REGISTO ADD DATA_CONTRATO DATE NULL;
ALTER TABLE VO_PEDIDOS_REGISTO ADD NUM_APRESENTACAO_REGISTO NUMBER(15) NULL;
ALTER TABLE VO_PEDIDOS_REGISTO ADD DATA_APRESENTACAO_REGISTO DATE NULL;
ALTER TABLE VO_PEDIDOS_REGISTO ADD NOME_ANTERIOR VARCHAR2(160) NULL;
ALTER TABLE VO_PEDIDOS_REGISTO ADD COMPOSTO_COM VARCHAR2(10) NULL;

-- ATENCAO: aquando da insercao de um novo pedido de registo, e' necessario colocar o campo DOCUMENTO_ARQUIVADO a '0'
UPDATE VO_PEDIDOS_REGISTO SET DOCUMENTO_ARQUIVADO = 0;
COMMIT;

------------------------------------------------------------------------------------
--
-- Remocao das constraints relativas ao 'NUM_PEDIDO'
--
------------------------------------------------------------------------------------
--ALTER TABLE VO_INTERVENIENTES ADD CONSTRAINT VO_INTERVENIENTES_NUM_PEDIDO FOREIGN KEY (NUM_PEDIDO) REFERENCING VO_PEDIDOS_REGISTO (NUM_PEDIDO)
ALTER TABLE VO_INTERVENIENTES DROP CONSTRAINT VO_INTERVENIENTES_NUM_PEDIDO;
ALTER TABLE VO_HISTORICO_ESTADO DROP CONSTRAINT VO_HISTORICO_ESTADO_NUM_PEDIDO;
ALTER TABLE VO_DOCUMENTOS DROP CONSTRAINT VO_DOCUMENTOS_NUM_PEDIDO;
ALTER TABLE VO_REF_MB_PEDIDO DROP CONSTRAINT VO_REF_MB_PEDIDO_NUM_PEDIDO;
ALTER TABLE VO_PEDIDOS_REGISTO DROP CONSTRAINT VO_PEDIDOS_REGISTO_NUM_PEDIDO;
ALTER TABLE VO_PEDIDOS_REGISTO MODIFY (TIPO_PEDIDO VARCHAR2(10));
COMMIT;

------------------------------------------------------------------------------------
--
-- Insercao das novas percentagens na tabela 'DISTRIBUICAO'
--
------------------------------------------------------------------------------------
ALTER TABLE distribuicao MODIFY (TIPO_PEDIDO VARCHAR2(10));
ALTER TABLE distribuicao ADD N_PEDIDOS_DIST NUMBER(9,0) NULL;

-- Reserva
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(192, 'CRAL', 'RE', 40);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(193, '1312301', 'RE', 30);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(194, '0603601', 'RE', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(195, '0303601', 'RE', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(196, '1317201', 'RE', 10);

-- Locacao
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(197, 'CRAL', 'L', 40);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(198, '1312301', 'L', 30);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(199, '0603601', 'L', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(200, '0303601', 'L', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(201, '1317201', 'L', 10);

-- Extincao Reserva
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(202, 'CRAL', 'ERE', 40);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(203, '1312301', 'ERE', 30);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(204, '0603601', 'ERE', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(205, '0303601', 'ERE', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(206, '1317201', 'ERE', 10);

-- Extincao Locacao
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(207, 'CRAL', 'EL', 40);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(208, '1312301', 'EL', 30);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(209, '0603601', 'EL', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(210, '0303601', 'EL', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(211, '1317201', 'EL', 10);

-- Alteracao Nome
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(212, 'CRAL', 'AN', 40);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(213, '1312301', 'AN', 30);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(214, '0603601', 'AN', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(215, '0303601', 'AN', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(216, '1317201', 'AN', 10);

-- Alteracao Morada
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(217, 'CRAL', 'AM', 40);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(218, '1312301', 'AM', 30);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(219, '0603601', 'AM', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(220, '0303601', 'AM', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(221, '1317201', 'AM', 10);

-- Transmissao Locacao Locatario
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(222, 'CRAL', 'TLT', 40);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(223, '1312301', 'TLT', 30);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(224, '0603601', 'TLT', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(225, '0303601', 'TLT', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(226, '1317201', 'TLT', 10);

-- Transmissao Locacao Locador
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(227, 'CRAL', 'TLD', 40);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(228, '1312301', 'TLD', 30);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(229, '0603601', 'TLD', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(230, '0303601', 'TLD', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(231, '1317201', 'TLD', 10);

-- Alteracao Locacao
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(232, 'CRAL', 'AL', 40);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(233, '1312301', 'AL', 30);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(234, '0603601', 'AL', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(235, '0303601', 'AL', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(236, '1317201', 'AL', 10);

-- Cancelamento Matricula
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(237, 'CRAL', 'CM', 40);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(238, '1312301', 'CM', 30);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(239, '0603601', 'CM', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(240, '0303601', 'CM', 10);
insert into distribuicao (id, cod_conservatoria, tipo_pedido, percentagem) values(241, '1317201', 'CM', 10);

-- Penhora
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (242,'CRAL','P',53.65345652,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (243,'1401101','P',0.089958668,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (244,'0101101','P',0.359024232,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (245,'0102101','P',0.143447605,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (246,'0801101','P',0.367939055,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (247,'1403401','P',0.210713996,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (248,'1301101','P',0.489504822,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (249,'0105101','P',1.496879812,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (250,'1004401','P',0.332279763,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (251,'0205101','P',0.542183321,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (252,'1405401','P',0.066455953,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (253,'0303601','P',1.485533674,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (254,'0402101','P',0.72047978,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (255,'1602401','P',0.027554907,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (256,'0502101','P',0.472485615,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (257,'0106401','P',0.059162007,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (258,'0305401','P',0.196126104,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (259,'1703101','P',0.351730286,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (260,'0603601','P',3.931436907,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (261,'0503101','P',0.38090607,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (262,'1207101','P',0.184779966,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (263,'1410401','P',0.068887268,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (264,'0107101','P',0.385768701,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (265,'0108101','P',0.188832158,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (266,'0704101','P',0.269065564,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (267,'0705101','P',1.500932004,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (268,'0307101','P',0.235837588,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (269,'0805101','P',1.040602966,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (270,'1303101','P',0.379285193,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (271,'0605101','P',0.192073912,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (272,'0605102','P',0.222870573,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (273,'0907101','P',0.773968717,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (274,'0308102','P',0.62646892,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (275,'0806401','P',0.106167437,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (276,'0807101','P',0.554339898,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (277,'1805101','P',0.227733204,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (278,'1009102','P',1.226193371,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (279,'1305401','P',0.37037037,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (280,'1306101','P',0.178296458,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (281,'1307101','P',0.212334873,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (282,'0407101','P',0.217197504,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (283,'1604401','P',0.123186644,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (284,'0706101','P',0.152362428,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (285,'0211101','P',0.166139882,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (286,'0810101','P',0.354161601,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (287,'0113101','P',0.524353675,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (288,'0114401','P',0.133722344,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (289,'0611401','P',0.230974957,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (290,'1421101','P',0.17100251,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (291,'0212401','P',0.230164519,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (292,'0115101','P',0.23502715,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (293,'1309401','P',0.260150742,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (294,'1310101','P',0.337952832,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (295,'1311101','P',0.336331956,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (296,'1014101','P',0.186400843,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (297,'1708101','P',0.227733204,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (298,'0910401','P',0.03646973,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (299,'1607101','P',0.221249696,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (300,'1214101','P',0.256098549,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (301,'1312301','P',10.91174325,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (302,'1016401','P',0.128859713,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (303,'0309401','P',0.059162007,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (304,'0812401','P',0.158035497,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (305,'1415401','P',0.179917335,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (306,'0109102','P',0.66780128,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (307,'1416101','P',0.607018397,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (308,'1314101','P',0.368749493,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (309,'1512101','P',0.755328633,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (310,'1418101','P',0.16695032,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (311,'1821101','P',0.247183726,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (312,'1419101','P',0.051057622,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (313,'1318101','P',0.266634249,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (314,'0119401','P',0.142637167,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (315,'1608401','P',0.06240376,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (316,'1609101','P',1.443390874,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (317,'1610401','P',0.574600859,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (318,'0312101','P',0.41251317,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (319,'1317201','P',0.572169544,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (320,'1714101','P',0.484642191,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (321,'0816401','P',0.122376206,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (322,'1823102','P',2.730367129,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (323,'0314401','P',0.090769106,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (324,'1824401','P',0.07293946,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (325,'0208401','P',0,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (326,'1107103','P',0,0);
insert into DISTRIBUICAO (ID,COD_CONSERVATORIA,TIPO_PEDIDO,PERCENTAGEM,N_PEDIDOS_DIST) values (327,'0711401','P',0,0);

UPDATE distribuicao SET n_pedidos_dist = 0;

commit;

------------------------------------------------------------------------------------
--
-- Criacao da tabela 'DISTRIBUICAO_HELP'
--
------------------------------------------------------------------------------------
CREATE TABLE DISTRIBUICAO_HELP(
  DATA_DIST VARCHAR2(10 BYTE) NOT NULL ENABLE, 
  FREQ_DIST NUMBER, 
  CONSTRAINT "DISTRIBUICAO_HELP_PK" PRIMARY KEY (DATA_DIST)
);

insert into DISTRIBUICAO_HELP (DATA_DIST, FREQ_DIST) values (TO_CHAR(SYSDATE, 'dd-MM-yyyy'), 30);
commit;

------------------------------------------------------------------------------------
--
-- Novo pck de atribuicao de conservatorias a pedidos
--
------------------------------------------------------------------------------------
  CREATE OR REPLACE PACKAGE DISTRIBUICAO_PEDIDOS_PCK AS
	PROCEDURE atribui_conservatoria(p_num_pedido IN VARCHAR2, p_tipo_pedido IN VARCHAR2);
END DISTRIBUICAO_PEDIDOS_PCK;
/

create or replace PACKAGE BODY DISTRIBUICAO_PEDIDOS_PCK AS
PROCEDURE atribui_conservatoria(p_num_pedido IN VARCHAR2, p_tipo_pedido IN VARCHAR2)
IS
total_dist number;
reset_dist_date date;
today_date date;
cod_cons_choosen VARCHAR2(40);
v_matricula VARCHAR2(15);

begin

  -- retirar a matricula do pedido
  SELECT P.MATRICULA INTO v_matricula
  FROM VO_PEDIDOS_REGISTO P
  WHERE P.NUM_PEDIDO = p_num_pedido
  AND ROWNUM = 1;
  
   -- dbms_output.put_line('MATRICULA: '|| v_matricula);

  BEGIN
  
    SELECT P.COD_CONSERVATORIA INTO cod_cons_choosen
        FROM VO_PEDIDOS_REGISTO P
        WHERE P.MATRICULA = v_matricula
              AND P.TIPO_PEDIDO <> 'C'
              and (
                P.ESTADO not in (0, 1, 3, 4, 5, 6)
                or (
                  (P.ESTADO = 1 and P.TIPO_PEDIDO in ('CM', 'A'))
                )
              )
              AND P.NUM_PEDIDO != p_num_pedido
              AND ROWNUM <= 1;
  EXCEPTION
    WHEN OTHERS THEN
    cod_cons_choosen := null;
  END;
  
  -- dbms_output.put_line('Choosen Cons: ' || cod_cons_choosen);
  
  IF (cod_cons_choosen is not null) THEN
  
    BEGIN
      select COD_CONSERVATORIA INTO cod_cons_choosen from distribuicao where COD_CONSERVATORIA = cod_cons_choosen and tipo_pedido = p_tipo_pedido;
    EXCEPTION
      WHEN OTHERS THEN
      cod_cons_choosen := null;
    END; 
    
  END IF;
  
  -- dbms_output.put_line('Choosen Cons: ' || cod_cons_choosen);
  
  IF (cod_cons_choosen is null) THEN

    -- dbms_application_info.set_client_info('_AtribuiConservatoria_');
    
    -- Begin Verify if there is need to reset values
    select (to_date(data_dist, 'dd-MM-yyyy') + freq_dist) into reset_dist_date from distribuicao_help;
    select sysdate into today_date from dual;
    
    -- dbms_output.put_line(reset_dist_date);
    
    if reset_dist_date < today_date then
      -- Reset n_pedidos_dist in DISTRIBUICAO and update data_dist in DISTRIBUICAO_HELP
      
      -- dbms_output.put_line('Do Reset');
      begin
        update distribuicao set n_pedidos_dist = 0;
      
        update distribuicao_help set data_dist = to_char(today_date, 'dd-MM-yyyy');
        
        commit;
      end;
    end if;
    -- End Verify if there is need to reset values
    
    
    select sum(n_pedidos_dist) into total_dist from distribuicao where tipo_pedido = p_tipo_pedido;
    -- dbms_output.put_line('total_dist: ' || total_dist);
    
    if total_dist = 0 then
      select cod_conservatoria into cod_cons_choosen from (
        select cod_conservatoria, max(percentagem) m from distribuicao where tipo_pedido = p_tipo_pedido
        group by cod_conservatoria
        order by m desc
      ) where rownum = 1;
    else 
      select cod_conservatoria into cod_cons_choosen from (
        select cod_conservatoria, (percentagem - 100 * ( n_pedidos_dist / total_dist)) diff 
        from distribuicao 
        where tipo_pedido = p_tipo_pedido
        order by diff desc
      ) where rownum = 1;
    end if;
  END IF;
  
  -- dbms_output.put_line('Choosen Cons: ' || cod_cons_choosen);
  
  update distribuicao set n_pedidos_dist = (n_pedidos_dist + 1)
      where cod_conservatoria = cod_cons_choosen and tipo_pedido = p_tipo_pedido;

	dbms_application_info.set_client_info('_DISTRIBUICAO_PEDIDOS_');
  
  update vo_pedidos_registo set cod_conservatoria = cod_cons_choosen 
      where num_pedido = p_num_pedido;
    
    commit;
end;
END DISTRIBUICAO_PEDIDOS_PCK;
/

------------------------------------------------------------------------------------
--
-- Actualização do 'PEDIDO_PENHORA_PKG' com a chamada do novo pck de conservatorias
--
------------------------------------------------------------------------------------
create or replace
PACKAGE BODY "PEDIDO_PENHORA_PKG" AS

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
    , codigo_acto IN VARCHAR2
    , estado_pedido IN VARCHAR2
    , tipo_confirmacao IN VARCHAR2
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

    SAVEPOINT a;
	
    SELECT CONCAT(TO_CHAR(ID_VO_NUM_PEDIDO.NEXTVAL),CONCAT('/',TO_CHAR(SYSDATE,'YYYY'))) INTO num_pedido FROM DUAL;
    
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
	  , DATA_PUBLICACAO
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
	  , SYSDATE
      , ref_pagamento
      , tmp_isencao_pagamento
      , emolumento
      , imposto_selo
      , valor_reducao
      , valor_total
    );
	
	 dbms_output.put_line('insert VO_PEDIDOS_REGISTO') ;
	
	
      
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
      
      SELECT SYSDATE INTO dt FROM DUAL;
      
      out_data_pedido := TO_NUMBER(TO_CHAR(dt, 'YYYYMMDD'), '99999999');
	  DISTRIBUICAO_PEDIDOS_PCK.atribui_conservatoria(num_pedido, 'P');	
	  
	  COMMIT;
      
      EXCEPTION
        WHEN OTHERS THEN
		BEGIN
          out_ind_conclusao_pedido := TO_NUMBER('02', '99');
          out_descritivo_erro := SQLERRM;
		   dbms_output.put_line('ERROR: ' || SQLERRM) ;
		  --ROLLBACK TO a;
	END;
    
  END INSERE_PEDIDO_PENHORA_PROC;

END Pedido_Penhora_Pkg;
/

------------------------------------------------------------------------------------
--
-- Eliminacao do anterior PCK de distribuicao dos pedidos nas conservatorias
--
------------------------------------------------------------------------------------
DROP PACKAGE atribui_conservatoria_pck;

------------------------------------------------------------------------------------
--
-- Criacao da tabela 'VO_CENTRO_ARBITRAL'
--
------------------------------------------------------------------------------------
CREATE TABLE VO_CENTRO_ARBITRAL
(	ID NUMBER NOT NULL, 
	NUM_PEDIDO VARCHAR2(15 BYTE) NOT NULL, 
	SUJ_ACTIVO VARCHAR2(1 BYTE), 
	SUJ_PASSIVO VARCHAR2(1 BYTE), 
	CRIADO_EM DATE NOT NULL, 
	CRIADO_POR VARCHAR2(40 BYTE) NOT NULL, 
	ALTERADO_EM DATE NOT NULL, 
	ALTERADO_POR VARCHAR2(40 BYTE) NOT NULL
);

ALTER TABLE VO_CENTRO_ARBITRAL ADD CONSTRAINT VO_CENTRO_ARBITRAL_NUM_PEDIDO UNIQUE (NUM_PEDIDO);

ALTER TABLE VO_CENTRO_ARBITRAL ADD (
  CONSTRAINT PK_VO_CENTRO_ARBITRAL PRIMARY KEY (ID)
    USING INDEX 
    TABLESPACE DUAOL_DATA
    PCTFREE    10
    INITRANS   2
    MAXTRANS   255
    STORAGE    (
                INITIAL          64K
                MINEXTENTS       1
                MAXEXTENTS       2147483645
                PCTINCREASE      0
                FREELISTS        1
                FREELIST GROUPS  1
               ));

CREATE SEQUENCE ID_VO_CENTRO_ARBITRAL
  START WITH 1
  MAXVALUE 99999999999999999999999
  MINVALUE 1
  NOCYCLE
  NOCACHE
  NOORDER;

CREATE OR REPLACE TRIGGER VO_CENTRO_ARBITRAL_BF_INSERT
BEFORE INSERT
ON VO_CENTRO_ARBITRAL 
REFERENCING NEW AS NEW OLD AS OLD
FOR EACH ROW
DECLARE
BEGIN
SELECT ID_VO_CENTRO_ARBITRAL.NEXTVAL
INTO :NEW.ID
FROM DUAL;
:NEW.CRIADO_EM := SYSDATE;
:NEW.CRIADO_POR := USERENV ('client_info');
:NEW.ALTERADO_EM := SYSDATE;
:NEW.ALTERADO_POR := USERENV ('client_info');
EXCEPTION
WHEN OTHERS
THEN
-- Consider logging the error and then re-raise
RAISE;
END;
/
ALTER TRIGGER VO_CENTRO_ARBITRAL_BF_INSERT ENABLE;
 

CREATE OR REPLACE TRIGGER VO_CENTRO_ARBITRAL_BF_UPDATE
BEFORE UPDATE
ON VO_CENTRO_ARBITRAL 
REFERENCING NEW AS NEW OLD AS OLD
FOR EACH ROW
DECLARE
BEGIN
:NEW.ALTERADO_EM := SYSDATE;
:NEW.ALTERADO_POR := USERENV ('client_info');
EXCEPTION
WHEN OTHERS
THEN
-- Consider logging the error and then re-raise
RAISE;
END;
/
ALTER TRIGGER VO_CENTRO_ARBITRAL_BF_UPDATE ENABLE;

------------------------------------------------------------------------------------
--
-- Criacao da tabela 'DISTRIBUICAO_PRIORIDADE'
--
------------------------------------------------------------------------------------
CREATE TABLE DISTRIBUICAO_PRIORIDADE (
ID NUMBER NOT NULL, 
TIPO_PEDIDO_1 VARCHAR2(10 BYTE) NOT NULL, 
TIPO_PEDIDO_2 VARCHAR2(10 BYTE) NOT NULL, 
RESULTADO VARCHAR2(10 BYTE) NOT NULL, 
CONSTRAINT DISTRIBUICAO_PRIORIDADE_PK PRIMARY KEY (ID)
);
   
Insert into DISTRIBUICAO_PRIORIDADE (ID,TIPO_PEDIDO_1,TIPO_PEDIDO_2,RESULTADO) values (1,'R','L','L');
Insert into DISTRIBUICAO_PRIORIDADE (ID,TIPO_PEDIDO_1,TIPO_PEDIDO_2,RESULTADO) values (2,'R','RE','R');
Insert into DISTRIBUICAO_PRIORIDADE (ID,TIPO_PEDIDO_1,TIPO_PEDIDO_2,RESULTADO) values (3,'R','ERE','ERE');
Insert into DISTRIBUICAO_PRIORIDADE (ID,TIPO_PEDIDO_1,TIPO_PEDIDO_2,RESULTADO) values (4,'R','EL','EL');
Insert into DISTRIBUICAO_PRIORIDADE (ID,TIPO_PEDIDO_1,TIPO_PEDIDO_2,RESULTADO) values (5,'AM','AN','AN');
 
commit;