CREATE OR REPLACE PACKAGE DUAOL1_USER.Limpa_Bd_Pck AS

PROCEDURE por_num_pedido(p_num_pedido IN VARCHAR2);

END Limpa_Bd_Pck;
/


CREATE OR REPLACE PACKAGE BODY DUAOL1_USER.Limpa_Bd_Pck AS

PROCEDURE por_num_pedido(p_num_pedido IN VARCHAR2)
IS

BEGIN
dbms_output.put_line('Eliminando pedido número ' || p_num_pedido || '...');

-- eliminar chave de acesso para pedidos de certidao online
DELETE FROM CHAVE_ACESSO
WHERE NUM_PEDIDO = p_num_pedido;
dbms_output.put_line('Registos em CHAVE_ACESSO eliminados!');

-- eliminar documentos
DELETE FROM VO_DOCUMENTOS
WHERE NUM_PEDIDO = p_num_pedido;
dbms_output.put_line('Registos em VO_DOCUMENTOS eliminados!');

-- eliminar historico de estado
DELETE FROM VO_HISTORICO_ESTADO
WHERE NUM_PEDIDO = p_num_pedido;
dbms_output.put_line('Registos em VO_HISTORICO_ESTADO eliminados!');

-- eliminar intervenientes
DELETE FROM VO_INTERVENIENTES
WHERE NUM_PEDIDO = p_num_pedido;
dbms_output.put_line('Registos em VO_INTERVENIENTES eliminados!');

-- eliminar referencias multibanco
DELETE FROM VO_REF_MB_PEDIDO
WHERE NUM_PEDIDO = p_num_pedido;
dbms_output.put_line('Registos em VO_REF_MB_PEDIDO eliminados!');

-- eliminar referencias multibanco
DELETE FROM VO_PEDIDOS_REGISTO
WHERE NUM_PEDIDO = p_num_pedido;
dbms_output.put_line('Registos em VO_PEDIDOS_REGISTO eliminados!');

dbms_output.put_line(' ');
dbms_output.put_line('Pedido número ' || p_num_pedido || ' eliminado!');

END;

END Limpa_Bd_Pck;
/


