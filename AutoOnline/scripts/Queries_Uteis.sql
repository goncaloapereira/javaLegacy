-- Query que devolve pedidos sem intervenientes
select * from (
  select 
    p.num_pedido, p.tipo_pedido, count(i.num_pedido) interv 
  from 
    vo_pedidos_registo p, vo_intervenientes i 
  where 
    i.num_pedido (+)= p.num_pedido and p.tipo_pedido <> 'C'
  group by 
    p.tipo_pedido, p.num_pedido 
  order by interv, num_pedido
) where interv  = 0

-- Query que devolve os pedidos com confirmação online cujo documento não exista na tabela certificados
select 
  p.num_pedido, p.DOC_CONFIRMACAO 
from 
  vo_pedidos_registo p 
where 
  not exists (select * from vo_certificados c where c.num_documento = p.DOC_CONFIRMACAO) 
  and p.CONFIRMACAO_ONLINE = 'V' 
  and p.estado=0

-- Query que retorna Referências duplicadas para um dado pedido
select * from (
select 
  num_pedido, count(num_pedido) n 
from 
  vo_ref_mb_pedido
group by 
  num_pedido
order by 
  n desc
) where n > 1

-- Query que devolve para o dia o nº de pedidos por tipo e estado
select count(*) TOTAL, tipo_pedido TIPO, to_char(estado) ESTADO from vo_pedidos_registo r 
where to_char(r.data_pedido, 'dd-MM-yyyy') = to_char(sysdate, 'dd-MM-yyyy')
group by tipo_pedido, estado
UNION
select count(*), 'TODOS', 'TODOS' from vo_pedidos_registo r 
where to_char(r.data_pedido, 'dd-MM-yyyy') = to_char(sysdate, 'dd-MM-yyyy')
--group by TIPO, ESTADO
order by 2