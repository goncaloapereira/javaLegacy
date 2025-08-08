
  CREATE OR REPLACE PACKAGE "DUAOL1_USER"."ATRIBUI_CONSERVATORIA_PCK" AS

PROCEDURE atribui_conservatoria_proc(p_num_pedido IN VARCHAR2, p_tipo_pedido IN VARCHAR2);

END Atribui_Conservatoria_Pck;
/
CREATE OR REPLACE PACKAGE BODY "DUAOL1_USER"."ATRIBUI_CONSERVATORIA_PCK" AS

PROCEDURE atribui_conservatoria_proc(p_num_pedido IN VARCHAR2, p_tipo_pedido IN VARCHAR2)
IS
v_num_pedido_pendente VARCHAR2(15);
v_matricula VARCHAR2(15);
v_conservatoria_atribuida VARCHAR2(40);
v_conservatoria VARCHAR2(40);
v_conservatoria_eleita VARCHAR2(40);
v_conservatoria_eleita_pct NUMBER;
v_pedidos_conservatoria INT;
v_min_pedidos INT;
v_limite_pedidos NUMBER;
v_pedidos_anteriores INT;
v_total_pedidos INT;
v_percentagem_utilizacao NUMBER;
v_margem NUMBER;
v_max_margem NUMBER;
v_percentagem NUMBER;

CURSOR c1 IS
	SELECT C.COD_CONSERVATORIA AS v_conservatoria, COUNT(P.NUM_PEDIDO) AS v_pedidos_conservatoria, C.PERCENTAGEM AS v_percentagem
	FROM VO_PEDIDOS_REGISTO P RIGHT OUTER JOIN DISTRIBUICAO C ON C.COD_CONSERVATORIA = P.COD_CONSERVATORIA
        AND P.ESTADO NOT IN (3, 4, 5, 6) AND P.TIPO_PEDIDO = p_tipo_pedido WHERE C.TIPO_PEDIDO = p_tipo_pedido
	GROUP BY C.COD_CONSERVATORIA, C.PERCENTAGEM;

BEGIN

-- dbms_output.put_line('INICIO');

-- retirar a matricula do pedido
SELECT P.MATRICULA INTO v_matricula
FROM VO_PEDIDOS_REGISTO P
WHERE P.NUM_PEDIDO = p_num_pedido;

-- dbms_output.put_line('MATRICULA: '|| v_matricula);

-- verificar se o veiculo ja tem algum pedido pendente
SELECT COUNT(*) INTO v_pedidos_anteriores
FROM VO_PEDIDOS_REGISTO P
WHERE P.MATRICULA = v_matricula
AND P.ESTADO NOT IN (3, 4, 5, 6)
AND P.NUM_PEDIDO != p_num_pedido
AND P.TIPO_PEDIDO = p_tipo_pedido;

-- dbms_output.put_line('NUMERO DE PEDIDOS ANTERIORES: '|| v_pedidos_anteriores);

IF (v_pedidos_anteriores > 0) THEN
-- atribui a conservatoria onde ja estava a ser tratado um pedido do mesmo veiculo
BEGIN
	dbms_output.put_line('JA EXISTIA REGISTO!');

	SELECT P.COD_CONSERVATORIA INTO v_conservatoria_eleita
	FROM VO_PEDIDOS_REGISTO P
	WHERE P.MATRICULA = v_matricula
        AND P.ESTADO NOT IN (3, 4, 5, 6)
        AND P.NUM_PEDIDO != p_num_pedido
        AND P.TIPO_PEDIDO = p_tipo_pedido
        AND ROWNUM <= 1;

	-- dbms_output.put_line('CONSERVATORIA ATRIBUIDA: '||v_conservatoria_eleita);
END;
ELSE
BEGIN
-- nao tendo nenhum pedido pendente, seleccionar uma conservatoria para atender o pedido
	-- dbms_output.put_line('NÃO EXISTIA REGISTO!');

	SELECT COUNT(NUM_PEDIDO) INTO v_total_pedidos
	FROM VO_PEDIDOS_REGISTO P
	WHERE P.ESTADO NOT IN (3, 4, 5, 6)
	AND P.TIPO_PEDIDO = p_tipo_pedido;

	v_conservatoria_eleita := 'CRAL';
	v_total_pedidos:= v_total_pedidos + 1;
	v_max_margem := 0;
        v_conservatoria_eleita_pct := 0;

	FOR rec IN c1
	LOOP
		SELECT D.PERCENTAGEM INTO v_limite_pedidos
		FROM DISTRIBUICAO D
		WHERE D.COD_CONSERVATORIA = rec.v_conservatoria AND D.TIPO_PEDIDO = p_tipo_pedido;

                IF(v_limite_pedidos > 0) THEN
                  
                  
                  IF(rec.v_conservatoria = 'CRAL') THEN
                    v_percentagem_utilizacao := ((rec.v_pedidos_conservatoria - 1) * 100) / v_total_pedidos;
                    -- dbms_output.put_line('Número de Pedidos da conservatória ' || rec.v_conservatoria || ': '|| rec.v_pedidos_conservatoria);
                  END IF;
                  
                  IF(rec.v_conservatoria != 'CRAL') THEN
                    v_percentagem_utilizacao := (rec.v_pedidos_conservatoria * 100) / v_total_pedidos;
                    -- dbms_output.put_line('Número de Pedidos da conservatória ' || rec.v_conservatoria || ': '|| rec.v_pedidos_conservatoria);
                  END IF;
                  
                  v_margem := (v_limite_pedidos - v_percentagem_utilizacao) / v_limite_pedidos;
  
                  
                  -- dbms_output.put_line('Limite de utilização da conservatória ' || rec.v_conservatoria || ': '|| v_limite_pedidos);
                  -- dbms_output.put_line('Percentagem de utilização da conservatória ' || rec.v_conservatoria || ': '|| v_percentagem_utilizacao);
                  -- dbms_output.put_line('Margem da conservatória ' || rec.v_conservatoria || ': '|| v_margem);
                  -- dbms_output.put_line('Pct / Pct select' || v_limite_pedidos || ': '|| v_conservatoria_eleita_pct);
  
                  IF(v_margem = v_max_margem) THEN
                    IF(v_limite_pedidos >= v_conservatoria_eleita_pct) THEN
                      v_conservatoria_eleita := rec.v_conservatoria;
                      v_conservatoria_eleita_pct := v_limite_pedidos;
                    END IF;
                    
                  END IF;
                  
                  IF(v_margem > v_max_margem) THEN
                          v_max_margem := v_margem;
                          v_conservatoria_eleita := rec.v_conservatoria;
                          v_conservatoria_eleita_pct := v_limite_pedidos;
                  END IF;
                  
                END IF;

	END LOOP;
	-- dbms_output.put_line(' ');
	dbms_output.put_line('CONSERVATÓRIA ELEITA: '|| v_conservatoria_eleita||', com margem ' || v_max_margem);
END;
END IF;

dbms_application_info.set_client_info('_ATRIBUI_CONSERVATORIA_PCK_');

UPDATE VO_PEDIDOS_REGISTO
SET COD_CONSERVATORIA = v_conservatoria_eleita
WHERE NUM_PEDIDO = p_num_pedido;
COMMIT;

-- dbms_output.put_line('ACTUALIZEI O PEDIDO: '|| p_num_pedido);
-- dbms_output.put_line(' ');

END;
END Atribui_Conservatoria_Pck;
/
 