call dbms_application_info.set_client_info('SIRP1_USER');

INSERT INTO DUAOL1_USER.CODIGOS(CODIGO, TIPO, ESTADO, DESCRICAO, ORDEM ) VALUES(3, 'DO', 'A', 'Identificação Revendedor', 3); 

COMMIT;