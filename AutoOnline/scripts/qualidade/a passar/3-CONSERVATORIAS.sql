-- Backup Table
create table CONSERVATORIAS_BACKUP as select * from "CONSERVATORIA" where '1' = '1';

alter table "CONSERVATORIA" drop column "CRIADO_EM";
alter table "CONSERVATORIA" drop column "CRIADO_POR";
alter table "CONSERVATORIA" drop column "ALTERADO_EM";
alter table "CONSERVATORIA" drop column "ALTERADO_POR";
alter table "CONSERVATORIA" drop column "LIMITE_PEDIDOS";
alter table "CONSERVATORIA" drop column "EMAIL";
alter table "CONSERVATORIA" drop column "UTILIZADOR_RESP";
alter table "CONSERVATORIA" drop column "TERM";
alter table "CONSERVATORIA" add (FERIADO VARCHAR2(5) DEFAULT '01-01' NOT NULL);

begin
						for cur in (select fk.owner, fk.constraint_name , fk.table_name 
							from all_constraints fk, all_constraints pk 
							where fk.CONSTRAINT_TYPE = 'R' and 
							--pk.owner = 'QLDDUAOL1_USER' and
							fk.R_CONSTRAINT_NAME = pk.CONSTRAINT_NAME and 
							pk.TABLE_NAME = 'CONSERVATORIA') loop
						  execute immediate 'ALTER TABLE '||cur.owner||'.'||cur.table_name||' MODIFY CONSTRAINT '||cur.constraint_name||' DISABLE';
					   end loop;
					end;
/					

truncate table "CONSERVATORIA" drop storage;

insert into conservatoria values(1,'1106301','Conservatória do Registo Automóvel de Lisboa',1,'13-06');
insert into conservatoria values(2,'1401101','Conservatória do Registo Predial, Comercial e Automóvel de Abrantes',0,'14-06');
insert into conservatoria values(3,'0101101','Conservatória do Registo Predial, Comercial, e de Automóveis de Águeda',0,'25-05');
insert into conservatoria values(4,'0102101','Conservatória dos Registos Predial e Comercial de Albergaria-a-Velha',0,'17-08');
insert into conservatoria values(5,'0801101','Conservatória do Registo Predial e Comercial de Albufeira',0,'20-08');
insert into conservatoria values(6,'1402801','Conservatória do Registo Civil, Predial, Comercial e Automóvel e Serviços Notariais Alcanena',0,'21-05');
insert into conservatoria values(7,'1403401','Conservatória dos Registos Civil, Predial, Comercial e Automóveis de Almeirim',0,'21-05');
insert into conservatoria values(8,'1115102','2ª Conservatória dos Registos Predial de Amadora',0,'11-09');
insert into conservatoria values(9,'1301101','Conservatória do Registo Predial, Comercial e Automóveis de Amarante',0,'08-07');
insert into conservatoria values(10,'0103101','Conservatória do Registo Predial, Comercial e Automóvel de Anadia',0,'21-05');
insert into conservatoria values(11,'1601101','Conservatória do Registo Predial, Comercial e Automóvel de Arcos de Valdevez',0,'11-07');
insert into conservatoria values(12,'0105101','Conservatória dos Registos Predial, Comercial, Navios e Automóveis de Aveiro',0,'12-05');
insert into conservatoria values(13,'0302101','Conservatória do Registo Predial e Comercial de Barcelos',0,'03-05');
insert into conservatoria values(14,'1004401','Conservatória do Registo Civil, Predial e Comercial da Batalha',0,'14-08');
insert into conservatoria values(15,'0205101','Conservatória dos Registos Predial, Comercial, Automóveis e Serviços Notariais de Beja',0,'21-05');
insert into conservatoria values(16,'1405401','Conservatória dos Registos Civil, Predial e Comercial de Benavente',0,'21-05');
insert into conservatoria values(17,'0303601','Conservatória dos Registos Comercial e de Automóveis de Braga',1,'24-06');
insert into conservatoria values(18,'0402101','Conservatória dos Registos Predial e Comercial de Bragança',0,'22-08');
insert into conservatoria values(19,'1006101','Conservatória do Registo Predial e Comercial de Caldas da Rainha',0,'15-05');
insert into conservatoria values(20,'1602401','Conservatória do Registo Civil e Predial de Caminha',0,'13-04');
insert into conservatoria values(21,'0502101','Conservatória do Registo Predial Comercial e de Automóveis de Castelo Branco',0,'28-04');
insert into conservatoria values(22,'1105201','Conservatória de registo Comercial de Cascais',0,'13-06');
insert into conservatoria values(23,'0106401','Conservatória do Registo Civil, Predial, Comercial e Automóveis de Castelo de Paiva',0,'24-06');
insert into conservatoria values(24,'0305401','Conservatória dos Registos Civil, Predial, Comercial e Automóveis de Celorico de Basto',0,'25-07');
insert into conservatoria values(25,'1703101','Conservatória do Registo Predial, Comercial e Automóveis de Chaves',0,'08-07');
insert into conservatoria values(26,'0603601','Conservatória dos Registos Comercial e Automóveis de Coimbra',1,'04-07');
insert into conservatoria values(27,'0503101','Conservatória dos Registos Predial, Comercial e Automóvel da Covilhã',0,'20-10');
insert into conservatoria values(28,'1207101','Conservatória do Registo Predial de Elvas',0,'14-01');
insert into conservatoria values(29,'1410401','Conservatória dos Registos Civil, Predial e Comercial de Entroncamento',0,'24-11');
insert into conservatoria values(30,'0107101','Conservatória do Registo Predial, Comercial e Automóvel de Espinho',0,'16-06');
insert into conservatoria values(31,'0306101','Conservatória do Registo Predial, Comercial e Automóvel de Esposende',0,'19-08');
insert into conservatoria values(32,'0108101','Conservatória do Registo Predial, Comercial e Automóveis de Estarreja',0,'13-06');
insert into conservatoria values(33,'0704101','Conservatória dos Registos Predial, Comercial e Automóveis de Estremoz',0,'21-05');
insert into conservatoria values(34,'0705101','Conservatória dos Registos Predial, Comercial e Automóvel de Évora',0,'29-06');
insert into conservatoria values(35,'0307101','Conservatória do Registo Predial, Comercial e Automóvel de Fafe',0,'16-05');
insert into conservatoria values(36,'0805101','Conservatória dos Registos Predial, Comercial e de Automóveis de Faro',0,'07-09');
insert into conservatoria values(37,'1303101','Conservatória do Registo Predial e Comercial de Felgueiras',0,'29-06');
insert into conservatoria values(38,'0504101','Conservatória do Registo Predial, Comercial e Automóvel de Fundão',0,'15-09');
insert into conservatoria values(39,'0605101','1ª Conservatória do Registo Predial da Figueira da Foz',0,'24-06');
insert into conservatoria values(40,'0605102','2ª Conservatória do Registo Predial e Comercial da Figueira da Foz',0,'24-06');
insert into conservatoria values(41,'0907101','Conservatória dos Registos Predial, Comercial e Automóvel da Guarda',0,'27-11');
insert into conservatoria values(42,'0308102','2ª Conservatória do Registo Predial de Guimarães',0,'24-06');
insert into conservatoria values(43,'0806401','Conservatória dos Registos Civil, Predial e Comercial de Lagoa - Algarve',0,'08-09');
insert into conservatoria values(44,'0807101','Conservatória do Registo Predial, Comercial e de Automóveis de Lagos',0,'27-10');
insert into conservatoria values(45,'1805101','Conservatória do Registo Predial de Lamego',0,'08-09');
insert into conservatoria values(46,'1009102','2ª Conservatória do Registo Predial e Automóvel de Leiria',0,'22-05');
insert into conservatoria values(47,'1305401','Conservatória dos Registos Civil, Predial e Comercial de Lousada',0,'27-07');
insert into conservatoria values(48,'1306101','1ª Conservatória do Registo Predial da Maia',0,'13-07');
insert into conservatoria values(49,'1307101','Conservatória do Registo Predial e Comercial de Marco de Canaveses',0,'08-09');
insert into conservatoria values(50,'0405401','Conservatória do Registo Civil, Predial, Comercial e Automóvel de Macedo de Cavaleiros',0,'29-06');
insert into conservatoria values(51,'0407101','Conservatória do Registo Predial, Comercial e Automóvel de Mirandela',0,'25-05');
insert into conservatoria values(52,'1604401','Conservatória dos Registos Civil e Predial de Monção',0,'11-06');
insert into conservatoria values(53,'0706101','Conservatória do Registo Predial, Comercial e Automóveis de Montemor o Novo',0,'08-03');
insert into conservatoria values(54,'0707801','Conservatória do Registo Civil, Predial, Comercial, Automóveis e Serviços Notariais de Mora',0,'13-04');
insert into conservatoria values(55,'1707801','Conservatória do Registo Civil, Predial, Comercial, Automóveis e Serviços Notariais de Murça',0,'08-05');
insert into conservatoria values(56,'0211101','Conservatória do Registo Predial e Comercial de Odemira',0,'08-09');
insert into conservatoria values(57,'1110102','2ª Conservatória do Registo Predial de Oeiras',0,'07-06');
insert into conservatoria values(58,'0810101','Conservatória do Registo Civil e Automóveis de Olhão',0,'16-06');
insert into conservatoria values(59,'0113101','Conservatória Registo Predial, Comercial e Automóveis de Oliveira de Azeméis',0,'10-08');
insert into conservatoria values(60,'0114401','Conservatória do Registo Civil e Predial de Oliveira do Bairro',0,'21-05');
insert into conservatoria values(61,'0611401','Conservatória do Registo Predial de Oliveira do Hospital',0,'07-10');
insert into conservatoria values(62,'1421101','Conservatória dos Registos Predial, Comercial e Automóveis de Ourém',0,'20-06');
insert into conservatoria values(63,'0212401','Conservatória dos Registos Civil, Predial e Comercial de Ourique',0,'08-09');
insert into conservatoria values(64,'0115101','Conservatória do Registo Predial, Comercial de Ovar',0,'25-07');
insert into conservatoria values(65,'1309401','Conservatória dos Registos Civil, Predial e Comercial de Paços de Ferreira',0,'06-11');
insert into conservatoria values(66,'1310101','Conservatória dos Registos Predial, Comercial e Automóveis de Paredes',0,'20-07');
insert into conservatoria values(67,'1311101','Conservatória do Registo Predial, Comercial e de Automóveis de Penafiel',0,'11-11');
insert into conservatoria values(68,'1014101','Conservatória dos Registos Predial e Comercial de Peniche',0,'03-08');
insert into conservatoria values(69,'1708101','Conservatória do Registo Predial, Comercial e Automóveis de Peso da Régua',0,'16-08');
insert into conservatoria values(70,'0910401','Conservatória do Registo Civil e Predial e Cartório de Pinhel',0,'25-08');
insert into conservatoria values(71,'1607101','Conservatória Registo Predial e Comercial Ponte de Lima',0,'20-09');
insert into conservatoria values(72,'1213401','Conservatória Registo Civil, Predial, Comercial e Automóvel de Ponte de Sôr',0,'13-04');
insert into conservatoria values(73,'1214101','Conservatória do Registo Predial e Comercial de Portalegre',0,'23-05');
insert into conservatoria values(74,'1312301','Conservatória do Registo de Automóveis do Porto',1,'24-06');
insert into conservatoria values(75,'1016401','Conservatória do Registo Civil, Predial, Comercial e Automóveis de Porto de Mós',0,'29-06');
insert into conservatoria values(76,'0309401','Conservatória do Registos Civil, Predial, Comercial e de Automóveis da Póvoa do Lanhoso',0,'19-03');
insert into conservatoria values(77,'1313101','Conservatória do Registo Predial, Comercial e Automóvel de Póvoa do Varzim',0,'29-06');
insert into conservatoria values(78,'0116401','Conservatória do Registo Civil, Predial, Comercial e Automóvel de S. João da Madeira',0,'11-10');
insert into conservatoria values(79,'1815401','Conservatória do Registo Civil, Predial, Comercial e Automóvel de S. João da Pesqueira',0,'24-06');
insert into conservatoria values(80,'0812401','Conservatória do Registo Civil, Predial e Comercial de São Brás de Alportel',0,'01-06');
insert into conservatoria values(81,'1415401','Conservatória do Registo Civil, Predial, Comercial e Automóvel de Salvaterra de Magos',0,'21-05');
insert into conservatoria values(82,'0109102','2ª Conservatória do Registo Predial de Santa Maria da Feira',0,'20-01');
insert into conservatoria values(83,'1416101','Conservatória dos Registos Predial, Comercial e Automóveis de Santarém',0,'19-03');
insert into conservatoria values(84,'1314101','Conservatória do Registo Predial e Comercial de Santo Tirso',0,'11-07');
insert into conservatoria values(85,'0912801','Conservatória do Registo Predial, Comercial e Automóvel de Seia',0,'03-07');
insert into conservatoria values(86,'0213101','Conservatória do Registo Predial, Comercial e Automóvel de Serpa',0,'14-04');
insert into conservatoria values(87,'0509101','Conservatória do Registo Predial, Comercial e Automóvel de Sertã',0,'24-06');
insert into conservatoria values(88,'1512101','1.ª Conservatória do Registo Predial de Setúbal',0,'15-09');
insert into conservatoria values(89,'1111201','Conservatória do Registo Comercial de Sintra',0,'29-06');
insert into conservatoria values(90,'0615101','Conservatória do Registo Predial, Comercial e Automóvel de Soure',0,'21-09');
insert into conservatoria values(91,'1418101','Conservatória do Registo Predial e Comercial de Tomar',0,'01-03');
insert into conservatoria values(92,'1821101','Conservatória do Registo Predial e Comercial de Tondela',0,'16-09');
insert into conservatoria values(93,'1419101','Conservatória do Registo Predial e Comercial de Torres Novas',0,'21-05');
insert into conservatoria values(94,'1318101','Conservatória dos Registos Predial e Comercial da Trofa',0,'19-11');
insert into conservatoria values(95,'0119401','Conservatória dos Registos Civil e Predial de Vale de Cambra',0,'13-06');
insert into conservatoria values(96,'1608401','Conservatória dos Registos Civil, Predial, Comercial e Automóveis de Valença',0,'18-02');
insert into conservatoria values(97,'0712101','Conservatória dos Registos  Predial, Comercial e Automóvel  de Vendas Novas',0,'07-09');
insert into conservatoria values(98,'1609101','Conservatória dos Registos Predial e Comercial de Viana do Castelo',0,'20-08');
insert into conservatoria values(99,'1316101','Conservatória dos Registos Predial, Comercial e Automóvel de Vila do Conde',0,'24-06');
insert into conservatoria values(100,'1713401','Conservatória dos Registos Civil e Predial de Vila Pouca de Aguiar',0,'22-06');
insert into conservatoria values(101,'1610401','Conservatória do Registo Civil, Predial e Comercial de Vila Nova de Cerveira',0,'01-10');
insert into conservatoria values(102,'0312101','Conservatória do Registo Predial de Vila Nova de Famalicão',0,'13-06');
insert into conservatoria values(103,'1317201','Conservatória do Registo Comercial de Vila Nova de Gaia',0,'24-06');
insert into conservatoria values(104,'1714101','Conservatória do Registo Predial, Comercial e Automóveis de Vila Real',0,'13-06');
insert into conservatoria values(105,'0816401','Conservatória do Registo Predial e Comercial de Vila Real de Santo António',0,'13-05');
insert into conservatoria values(106,'1823102','2ª Conservatória do Registo Predial e Automóvel de Viseu',0,'21-09');
insert into conservatoria values(107,'0314401','Conservatória dos Registos Civil e Predial de Vizela',0,'19-03');
insert into conservatoria values(108,'1824401','Conservatória dos Registos Civil, Predial e Comercial de Vouzela',0,'14-05');
insert into conservatoria values(109,'0208401','Conservatória do Registo Civil, Predial, Comercial e Notário de Ferreira do Alentejo',0,'05-03');
insert into conservatoria values(110,'1107103','Conservatória do Registo Predial e Comercial de Odivelas',0,'19-11');
insert into conservatoria values(111,'0711401','Conservatória dos Registos Civil, Predial e Comercial de Reguengos de Monsaraz',0,'13-06');
Insert into CONSERVATORIA values (112,'1106000','Instituto de Registos e Notariado',0,'01-01');


update distribuicao set cod_conservatoria = '1106301' where cod_conservatoria = 'CRAL';
update utilizadores set cod_conservatoria = '1106301' where cod_conservatoria = 'CRAL';
update vo_pedidos_registo set cod_conservatoria = '1106301' where cod_conservatoria = 'CRAL';

commit;

