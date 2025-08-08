package application.properties;

public class Constants extends AppProperties{
    
        private static AppProperties properties = new AppProperties();
	
	protected static final String PATH = "application/properties/constants.properties";
        
    public final static String NUM_PEDIDO_REGEX = "\\d+/\\d+";
    public final static String MATRICULA_REGEX = 
        	"^\\d{2}\\-\\d{2}\\-[A-z]{2}$|^\\d{2}\\-[A-z]{2}\\-\\d{2}$|^[A-z]{2}\\-\\d{2}\\-\\d{2}$|"
        	+ "^(A|AN|AV|BE|BN|BR|C|CB|E|FA|GD|H|L|LE|M|P|PT|SA|SE|VI|VC|VR|VS)\\-[0-9]{1,6}$";
	
	public static final String PROP_WS_MATRICULA_ENDPOINT = "WS_MATRICULA_ENDPOINT";
	public static final String PROP_WS_REGISTO_INICIAL_ENDPOINT = "WS_REGISTO_INICIAL_ENDPOINT";
	public static final String PROP_WS_CERTIDAO_ONLINE_ENDPOINT = "WS_CERTIDAO_ONLINE_ENDPOINT";
	public static final String PROP_WS_PAGAMENTOS_ENDPOINT = "WS_PAGAMENTOS_ENDPOINT";
	public static final String PROP_WS_VALIDA_PROPRIETARIO_ENDPOINT = "WS_VALIDA_PROPRIETARIO_ENDPOINT";
	public static final String PROP_WS_VALIDA_CREDENCIAL_DGITA_ENDPOINT = "WS_VALIDA_CREDENCIAL_DGITA_ENDPOINT";
	public static final String PROP_WS_APRESENTACAO_ENDPOINT = "WS_APRESENTACAO_ENDPOINT";
	public static final String PROP_WS_FILENET_ENDPOINT = "WS_FILENET_ENDPOINT";
	public static final String PROP_WS_FILENET_APPID = "WS_FILENET_APPID";
	public static final String PROP_WS_VALMATRICULA_ENDPOINT = "WS_VALMATRICULA_ENDPOINT";
	public static final String PROP_WS_ESTADOEMISSAO_ENDPOINT = "WS_ESTADOEMISSAO_ENDPOINT";
	public static final String PROP_WS_PAG_MB_VISA_ENDPOINT = "WS_PAG_MB_VISA_ENDPOINT";
        public static final String PROP_WS_VEICULO_ENDPOINT = "WS_VEICULO_ENDPOINT";
        public static final String PROP_WS_PEDIDO_ASSOCIADO_ENDPOINT = "WS_PEDIDO_ASSOCIADO_ENDPOINT";
        public static final String PROP_WS_NOTIFICACAO_GERAL_ENDPOINT = "WS_NOTIFICACAO_GERAL_ENDPOINT";
	
	public static final String ACTO_COMPRAVENDA = "RT";
              public final static String ACTO_TRANSFERENCIAPROPRIEDADEESPECIAL = "RTPO"; // @ apresentacao - RTPE; @ IMS - RTPO
	public static final String ACTO_RESERVA = "RE";
	public static final String ACTO_PENHORA = "PE";
	public static final String ACTO_PEDIDO_CERTIDAO = "PCE";
	public static final String ACTO_CONSULTA_CERTIDAO = "CE";
	public static final String ACTO_LOCACAO = "LO";
	public static final String ACTO_EXTINCAORESERVA = "ERRE";
	public static final String ACTO_EXTINCAOLOCACAO = "ERLO";	
	public static final String ACTO_ALTERACAONOME = "RAN";
	public static final String ACTO_ALTERACAOMORADA = "RAM";
	public static final String ACTO_TRANSMISSAOLOCACAO = "RTLO";
	public static final String ACTO_ALTERACAOLOCACAO = "AVLO";
	public static final String ACTO_REGISTOINICIAL = "RI";	
	public static final String ACTO_CANCELAMENTO_MATRICULA = "CM";
	public static final String ACTO_HIPOTECA = "HI";
	public static final String ACTO_CANCELAMENTOHIPOTECA = "ERHI";
	public static final String ACTO_REGISTOACCAO = "AC";
	public static final String ACTO_CANCELAMENTOREGISTOACCAO = "ERAC";
	public static final String ACTO_TRANSMISSAOPARTILHAHERANCA = "RTH";
	public static final String ACTO_SEGUNDAVIAMATRICULA = "ET";
              public static final String ACTO_CERTIFICADOMATRICULAESPECIAL = "ETPE"; 
	public static final String ACTO_CANCELAMENTOPENHORA = "ERPE";
	public static final String ACTO_SUPRIMENTO = "SUP";
              public static final String ACTO_EXTINCAOLOCACAOESPECIAL = "ERLO";
              public static final String ACTO_COMPRAVENDAALDESPECIAL = "RTLL";
              public static final String ACTO_COMPLEMENTO_PREPARO = "COMP";
	
	public static final String REVENDEDOR_NENHUM = "N";
	public static final String REVENDEDOR_COMPRADOR = "C";
	public static final String REVENDEDOR_VENDEDOR = "V";
	public static final String REVENDEDOR_AMBOS = "A";
	
	/*
	 * Tipos de Pedido
	 */
	public static final String TIPO_COMPRAVENDA = "R";
	public static final String TIPO_TRANSITORIO = "T";
	public static final String TIPO_PENHORA = "P";
	public static final String TIPO_CERTIDAOONLINE = "C";
	public static final String TIPO_APREENSAO = "A";
	public static final String TIPO_COMPRAVENDA_RESERVA = "RRE"; // Pedido composto R+RE
	public static final String TIPO_RESERVA = "RE"; 
	public static final String TIPO_LOCACAO = "L";
	public static final String TIPO_COMPRAVENDA_LOCACAO = "RL"; // Pedido composto R+L			
	public static final String TIPO_EXTINCAORESERVA = "ERE";
	public static final String TIPO_EXTINCAOLOCACAO = "EL";	
	public static final String TIPO_COMPRAVENDA_EXTINCAORESERVA = "RERE"; // Pedido composto R+ERE
	public static final String TIPO_COMPRAVENDA_EXTINCAOLOCACAO = "REL"; // Pedido composto R+EL
	public static final String TIPO_ALTERACAONOME_MORADA = "ANM";
	public static final String TIPO_ALTERACAONOME = "AN";
	public static final String TIPO_ALTERACAOMORADA = "AM";
	public static final String TIPO_TRANSMISSAOLOCACAO_LOCATARIO = "TLT";
	public static final String TIPO_TRANSMISSAOLOCACAO_LOCADOR = "TLD";
	public static final String TIPO_ALTERACAOLOCACAO = "AL";
	public static final String TIPO_CANCELAMENTOMATRICULA = "CM";
	public static final String TIPO_REGISTOINICIAL = "RI";
	public static final String TIPO_TODOS = "Todos";
	public static final String TIPO_HIPOTECALEGAL = "HL";
	public static final String TIPO_HIPOTECAJUDICIAL = "HJ";
	public static final String TIPO_HIPOTECAVOLUNTARIA = "HV";
	public static final String TIPO_CANCELAMENTOHIPOTECA = "CH";
	public static final String TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA = "RHV"; // Pedido composto R+HV
	public static final String TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA = "RCH"; // Pedido composto R+CH
        public static final String TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL = "RPE"; 
	public static final String TIPO_TRANSMISSAODOACAO = "TD";
	public static final String TIPO_TRANSMISSAOPARTILHAHERANCA = "TPH";
	public static final String TIPO_TRANSMISSAOPARTILHADIVORCIO = "TPD";
	public static final String TIPO_SEGUNDAVIAMATRICULA = "SVM";
        public static final String TIPO_CERTIFICADOMATRICULAESPECIAL = "SVE";
	public static final String TIPO_REGISTOACCAO = "RA";
        public static final String TIPO_RENTACAR = "RAC";
	public static final String TIPO_CANCELAMENTOREGISTOACCAO = "CRA";
	public static final String TIPO_DECISAOJUDICIAL = "DJ";
	public static final String TIPO_CANCELAMENTOPENHORA = "CP";
	public static final String TIPO_TRANSMISSAOFUSAO = "TF";
	public static final String TIPO_SUPRIMENTO = "SUP";        
        public static final String TIPO_EXTINCAOLOCACAOESPECIAL = "ELE";
        public static final String TIPO_COMPRAVENDA_ALDESPECIAL = "RLE";
        public static final String TIPO_CMP = "CMP";
        public static final String TIPO_COMPRAVENDAALDESPECIAL = "RTLL";
	
	//Descricao dos tipos de pedido
	public static final String TIPO_COMPRAVENDA_DESC = "Compra e Venda";
	public static final String TIPO_RESERVA_DESC = "Reserva de Propriedade";
	public static final String TIPO_TRANSITORIO_DESC = "Compra e Venda (Regime Transitório)";
	public static final String TIPO_PENHORA_DESC = "Penhora";
	public static final String TIPO_CERTIDAOONLINE_DESC = "Certidão";
	public static final String TIPO_APREENSAO_DESC = "Apreensão Administrativa de Veículos";
	public static final String TIPO_COMPRAVENDA_RESERVA_DESC = "Compra e Venda com Reserva de Propriedade";
	public static final String TIPO_LOCACAO_DESC = "Locação Financeira";
	public static final String TIPO_EXTINCAORESERVA_DESC = "Extinção de Reserva";
	public static final String TIPO_EXTINCAOLOCACAO_DESC = "Extinção de Locação";
	public static final String TIPO_COMPRAVENDA_EXTINCAORESERVA_DESC = "Extinção de Reserva + Compra e Venda"; // Pedido composto R+ER
	public static final String TIPO_COMPRAVENDA_EXTINCAOLOCACAO_DESC = "Extinção de Locação + Compra e Venda"; // Pedido composto R+EL
	public static final String TIPO_COMPRAVENDA_LOCACAO_DESC = "Compra e Venda + Locação Financeira"; // Pedido composto R+L	
	public static final String TIPO_ALTERACAONOME_DESC = "Alteração de Nome/Denominação";
	public static final String TIPO_ALTERACAOMORADA_DESC = "Alteração de Mudança de Residência/Sede";
	public static final String TIPO_ALTERACAONOME_MORADA_DESC = "Alteração de Nome/Denominação e/ou Mudança de Residência/Sede";
	public static final String TIPO_TRANSMISSAOLOCACAO_LOCATARIO_DESC = "Transmissão da posição de Locatário";
	public static final String TIPO_TRANSMISSAOLOCACAO_LOCADOR_DESC = "Transmissão da posição de Locador";
	public static final String TIPO_ALTERACAOLOCACAO_DESC = "Alteração do Contrato de Locação Financeira";
	public static final String TIPO_CANCELAMENTOMATRICULA_DESC = "Cancelamento de Registos";
	public static final String TIPO_REGISTOINICIAL_DESC = "Registo Inicial de Propriedade";
	public static final String TIPO_HIPOTECALEGAL_DESC = "Constituição Hipoteca Legal";
	public static final String TIPO_HIPOTECAJUDICIAL_DESC = "Constituição Hipoteca Judicial";
	public static final String TIPO_HIPOTECAVOLUNTARIA_DESC = "Constituição Hipoteca Voluntária";
	public static final String TIPO_CANCELAMENTOHIPOTECA_DESC = "Cancelamento de Hipoteca";
	public static final String TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA_DESC = "Compra e Venda + Hipoteca Voluntária"; // Pedido composto R+HV
	public static final String TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA_DESC = "Cancelamento de Hipoteca + Compra e Venda"; // Pedido composto R+CH
        public static final String TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL_DESC = "Registo de Transferência de Propriedade - Procedimento Especial"; 
	public static final String TIPO_TRANSMISSAODOACAO_DESC = "Transmissão da Propriedade por Doação";
	public static final String TIPO_TRANSMISSAOPARTILHAHERANCA_DESC = "Transmissão por Partilha de Herança";
	public static final String TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC = "Transmissão por Partilha Consequente a Divórcio ou Separação Judicial de Pessoas e Bens";
	public static final String TIPO_SEGUNDAVIAMATRICULA_DESC = "2ª Via do Certificado de Matrícula";
        public static final String TIPO_CERTIFICADOMATRICULAESPECIAL_DESC = "Certificado de Matrícula - Procedimento Especial";  
	public static final String TIPO_REGISTOACCAO_DESC = "Registo de Acção";
	public static final String TIPO_CANCELAMENTOREGISTOACCAO_DESC = "Cancelamento do Registo de Acção";
	public static final String TIPO_DECISAOJUDICIAL_DESC = "Registo de Decisão Judicial";
	public static final String TIPO_CANCELAMENTOPENHORA_DESC = "Cancelamento de Penhora";
	public static final String TIPO_TRANSMISSAOFUSAO_DESC = "Transmissão da Propriedade por Fusão";
	public static final String TIPO_SUPRIMENTO_DESC = "Suprimento Oficioso de Deficiências";
        public static final String TIPO_CMP_DESC = "Complemento de Preparo";
        public static final String TIPO_EXTINCAOLOCACAOESPECIAL_DESC = "";
        public static final String TIPO_COMPRAVENDA_ALDESPECIAL_DESC = "Transferência de Propriedade no fim de locação financeira ou ALD";  
	
	//Descricao dos tipos de pedido (Inglês)
	public static final String TIPO_COMPRAVENDA_DESC_EN = "Purchase and Sale";
	public static final String TIPO_RESERVA_DESC_EN = "Retention of Title";
	public static final String TIPO_TRANSITORIO_DESC_EN = "Purchase and Sale (Transitional Arrangements)";
	public static final String TIPO_PENHORA_DESC_EN = "Seizure";
	public static final String TIPO_CERTIDAOONLINE_DESC_EN = "Online Certificate";
	public static final String TIPO_APREENSAO_DESC_EN = "Administrative Seizure of Vehicles";
	public static final String TIPO_COMPRAVENDA_RESERVA_DESC_EN = "Purchase and Sale with Retention of Title";
	public static final String TIPO_LOCACAO_DESC_EN = "Leasing";
	public static final String TIPO_EXTINCAORESERVA_DESC_EN = "Cancellation of Retention of Title";
	public static final String TIPO_EXTINCAOLOCACAO_DESC_EN = "Cancellation of Leasing";
	public static final String TIPO_COMPRAVENDA_EXTINCAORESERVA_DESC_EN = "Cancellation of Retention of Title + Purchase and Sale"; // Pedido composto R+ER
	public static final String TIPO_COMPRAVENDA_EXTINCAOLOCACAO_DESC_EN = "Cancellation of Leasing + Purchase and Sale"; // Pedido composto R+EL
	public static final String TIPO_COMPRAVENDA_LOCACAO_DESC_EN = "Purchase and Sale + Leasing"; // Pedido composto R+L	
	public static final String TIPO_ALTERACAONOME_DESC_EN = "Change of Name/Company Name";
	public static final String TIPO_ALTERACAOMORADA_DESC_EN = "Change of Residence/Registered Head Office";
	public static final String TIPO_ALTERACAONOME_MORADA_DESC_EN = "Change of Name/Company Name and/or Change of Residence/Registered Head Office";
	public static final String TIPO_TRANSMISSAOLOCACAO_LOCATARIO_DESC_EN = "Transfer of Leasing (Transfer of Position as Lessee)";
	public static final String TIPO_TRANSMISSAOLOCACAO_LOCADOR_DESC_EN = "Transfer of Leasing (Transfer of Position as Lessor)";
	public static final String TIPO_ALTERACAOLOCACAO_DESC_EN = "Amendment to Leasing Contract";
	public static final String TIPO_CANCELAMENTOMATRICULA_DESC_EN = "Cancellation of registries following the cancellation of registration";
	public static final String TIPO_REGISTOINICIAL_DESC_EN = "Initial Registry of Property";
	public static final String TIPO_HIPOTECALEGAL_DESC_EN = "Legal Mortgage";
	public static final String TIPO_HIPOTECAJUDICIAL_DESC_EN = "Judicial Mortgage";
	public static final String TIPO_HIPOTECAVOLUNTARIA_DESC_EN = "Voluntary Mortgage";
	public static final String TIPO_CANCELAMENTOHIPOTECA_DESC_EN = "Cancellation of Mortgage";
	public static final String TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA_DESC_EN = "Purchase and Sale + Voluntary Mortgage"; // Pedido composto R+HV
	public static final String TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA_DESC_EN = "Cancellation of Mortgage + Purchase and Sale"; // Pedido composto R+CH
              public static final String TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL_DESC_EN = "Transfer of Property Registry - Special Procedure";  // Special procedure 
	public static final String TIPO_TRANSMISSAODOACAO_DESC_EN = "Transfer of Property by Gift";
	public static final String TIPO_TRANSMISSAOPARTILHAHERANCA_DESC_EN = "Transfer of Property Resulting from Inheritance";
	public static final String TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC_EN = "Transfer of Property Resulting from Divorce";
              public static final String TIPO_SEGUNDAVIAMATRICULA_DESC_EN = "Request a Duplicate of the Registration Certificate";
              public static final String TIPO_CERTIFICADOMATRICULAESPECIAL_DESC_EN= "Issuance of Registration Certificate - Special Procedure"; // Special procedure 
	public static final String TIPO_REGISTOACCAO_DESC_EN = "Registry of Action";
	public static final String TIPO_CANCELAMENTOREGISTOACCAO_DESC_EN = "Cancellation of Registry of Action";
	public static final String TIPO_DECISAOJUDICIAL_DESC_EN = "Registry of Sentence";
	public static final String TIPO_CANCELAMENTOPENHORA_DESC_EN = "Cancellation of Judicial Charging Order";
	public static final String TIPO_TRANSMISSAOFUSAO_DESC_EN = "Transfer of Property by Merger";
	public static final String TIPO_SUPRIMENTO_DESC_EN = "Officious Suppression of Deficiencies";
        public static final String TIPO_COMPRAVENDA_ALDESPECIAL_DESC_EN = "Transfer of Property at the end of Leasing contract, required by seller";
	
	/*
	 * Tipos de Certificados
	 */
	public static final String TIPO_CERT_ADVOGADO = "A";
	public static final String TIPO_CERT_NOTARIO = "N";
	public static final String TIPO_CERT_SOLICITADOR = "S";
	public static final String TIPO_CERT_CIDADAO = "C";
	public static final String TIPO_CERT_REVENDEDOR = "R";
	public static final String TIPO_CERT_CONTRIBUINTE = "NF";
	
	public static final String TIPO_CERT_ADVOGADO_DESC = "Advogado";
	public static final String TIPO_CERT_NOTARIO_DESC = "Notário";
	public static final String TIPO_CERT_SOLICITADOR_DESC = "Solicitador";
	public static final String TIPO_CERT_CIDADAO_DESC = "Cartão de Cidadão";
	public static final String TIPO_CERT_REVENDEDOR_DESC = "Revendedor Autorizado";
	public static final String TIPO_CERT_CONTRIBUINTE_DESC = "Contribuinte";
	
	/*
	 * Estados de Pedido
	 */
	public static final int PENDENTE = 0;
	public static final int REQUERIDO = 1;
	public static final int PAGO = 2;
	public static final int RECUSADO = 3;
	public static final int CONCLUIDO = 4;
	public static final int CANCELADO = 5;
	public static final int ARQUIVADO = 6;
	public static final int CORRECTIVO = 7;
	public static final int NOTIFICADO = 8;
	public static final int APRESENTADO = 9;
        public static final int REJEITADO = 10;
	public static final int PENDENTE_EDICAO_ONLINE = 11;
        public static final int CONFIRMADO = 12;

	/*
	 * Documentos de Identificacao
	 */
	public static final int DOC_BI = 0;
	public static final int DOC_PC = 1;
	public static final int DOC_CEDULA_PROF = 2;
	public static final int DOC_OUTRO = 3;
	public static final int DOC_OUTRO_PASSAPORTE = 0;
	public static final int DOC_OUTRO_RESIDENCIA = 1;
	public static final int DOC_OUTRO_CARTACONDUCAO = 2;
	public static final int DOC_OUTRO_IDREVENDEDOR = 3;
	
	/*
	 * Intervenientes no Pedido
	 */
	public static final String INTERV_COMPRADOR = "C";
	public static final String INTERV_VENDEDOR = "V";
	public static final String INTERV_UTILIZADOR = "U";
	public static final String INTERV_REPCOMPRADOR = "RC";
	public static final String INTERV_REPVENDEDOR = "RV";
	public static final String INTERV_REQUERENTE = "R";
	public static final String INTERV_PROPRIETARIO = "PA";
	public static final String INTERV_REPPROPRIETARIO = "RA";
	
	public static final String INTERV_SUJACTIVO = "SA";
	public static final String INTERV_SUJPASSIVO = "SP";
	public static final String INTERV_SUJLOCATARIO = "SL";
	public static final String INTERV_SUJUTILIZADOR = "SU";
	public static final String INTERV_SUJREPACTIVO = "RA";
	public static final String INTERV_SUJREPPASSIVO = "RP";
	public static final String INTERV_SUJREPLOCATARIO = "RL";
	
	/*
	 * Utilizadores automaticos
	 */
	public static final String USER_ACTUALIZA_PAGAMENTOS = "_ACTUALIZA_PAGAMENTOS_";
	public static final String USER_DISTRIBUI_CONSERVATORIAS = "_DISTRIBUI_CONSERVATORIAS_";
	public static final String USER_APRESENTACAO_AUTOMATICA = "_APRESENTACAO_AUTOMATICA_";
	public static final String USER_CONCLUI_SUPRIMENTOS = "_CONCLUI_SUPRIMENTOS_";
	public static final String USER_ACTUALIZA_CANCELADOS = "_ACTUALIZA_CANCELADOS_";
	
	/*
	 * Perfis
	 */
	public static final String PERFIL_ADMIN = "A";
	public static final String PERFIL_SUPERADMIN = "SA";
	public static final String PERFIL_IMTT = "IM";
	public static final String PERFIL_GRAL = "GR";
	public static final String PERFIL_CASA = "CA";
	
	/*
	 * Outros
	 */
	public static final String AO_DEBUG_PAGAMENTOS = "AO_DEBUG_PAGAMENTOS";
	public static final String AO_VALIDA_PAGAMENTOS = "AO_VALIDA_PAGAMENTOS";
	public static final String AO_FETCH_LIMIT = "AO_FETCH_LIMIT";
	
	public static final int PROPERTY_INITIAL_PAGAMENTOS = 60 * Integer.valueOf(properties.getPropertyValue("PROPERTY_INITIAL_PAGAMENTOS"));
	public static final int PROPERTY_INITIAL_NOTIFICADOS = 60 * Integer.valueOf(properties.getPropertyValue("PROPERTY_INITIAL_NOTIFICADOS"));
	public static final int PROPERTY_INITIAL_CANCELADOS = 60 * Integer.valueOf(properties.getPropertyValue("PROPERTY_INITIAL_CANCELADOS"));
	public static final int PROPERTY_INITIAL_APRESENTACAO = 60 * Integer.valueOf(properties.getPropertyValue("PROPERTY_INITIAL_APRESENTACAO"));
	public static final int PROPERTY_SLEEP_PAGAMENTOS = 60 * Integer.valueOf(properties.getPropertyValue("PROPERTY_SLEEP_PAGAMENTOS"));
	public static final int PROPERTY_SLEEP_NOTIFICADOS = 60 * Integer.valueOf(properties.getPropertyValue("PROPERTY_SLEEP_NOTIFICADOS"));
	public static final int PROPERTY_SLEEP_CANCELADOS = 60 * 60 * Integer.valueOf(properties.getPropertyValue("PROPERTY_SLEEP_CANCELADOS"));
	public static final int PROPERTY_SLEEP_APRESENTACAO = 60 * Integer.valueOf(properties.getPropertyValue("PROPERTY_SLEEP_APRESENTACAO"));
	
	public static final String CONSERVATORIA_INICIAL = "1106000";
        public static final long CONSERVATORIA_INICIAL_ID = 1;
	public static final String CONSERVATORIA_INICIAL_DESC = "Instituto de Registos e Notariado";
	public static final String CONSERVATORIA_INICIAL_EMAIL = "dgrn@dgrn.mj.pt";
	public static final String CONSERVATORIA_INICIAL_NIF = "508184258";
	public static final String CONSERVATORIA_INICIAL_MORADA = "Av. D. João II, nº 1.8.01D, Edifício H, Campus da Justiça, Apartado 8295 1803-001 Lisboa";
	
		
	public static final String AUD_APLICACAO = "AOnline";
	public static final String AUD_IDPROCESSO_AP = "AOnline_Apreensao";
	public static final String AUD_IDPROCESSO_PROPRIETARIO = "AOnline_Proprietario";
	public static final String AUD_IDPROCESSO_REGISTOINICIAL = "AOnline_RegistoInicial";
	public static final String AUD_IDPROCESSO_DGITA = "AOnline_DGITA";
	public static final String AUD_IDPROCESSO_VALMATRICULA = "AOnline_ValidarMatricula";
	public static final String AUD_IDPROCESSO_ESTADOEMISSAO = "AOnline_EstEmisCertMatricula";
	public static final String AUD_IDPROCESSO_CERTIDAOPERMANENTE = "AOnline_CertidaoPermanente";
        public static final String AUD_IDPROCESSO_CRIARUTILIZADOR = "AOnline_CriarUtilizador";
	public static final String AUD_IDPROCESSO_APREENSAO = "AOnline_Apreensao";
	public static final String AUD_IDPROCESSO_VO = "AOnline_VO";
	public static final String AUD_IDPROCESSO_CONFIRMACAO = "AOnline_Confirmacao";
	
	
	/*Auditoria Certidão Permanente*/
	
	public static final String NOME_CERTPERMANENTE = "AOnline_Nome_CertidaoPermanente";
	public static final String UTILIZADOR_CERTPERMANENTE = "AOnline_Utilizador_CertidaoPermanente";
	public static final String SERVICO_CERTPERMANENTE = "AOnline_Servico_CertidaoPermanente";
	
	
	public static final String AO_DGITA_IDSISTEMA = "AO_DGITA_IDSISTEMA";
	public static final String AO_DGITA_RETURN = "AO_DGITA_RETURN";
	public static final String AO_DGITA_ACTION_FORM = "AO_DGITA_ACTION_FORM";	
	
	public static final int LIMITE_MATRICULAS = 20;
	
	public static final String TIPO_FERIADO_NACIONAL = "N";
	
	public static final String AO_VALIDATE_APRESENTACAO_AVAILABLE = "AO_VALIDATE_APRESENTACAO_AVAILABLE";
	public static final String CONS_CLOSE = "AO_CONS_CLOSE";
	public static final String CONS_OPEN = "AO_CONS_OPEN";
	
	public static final String PROXY_HOST = "AO_PROXY_HOST";
	public static final String PROXY_PORT = "AO_PROXY_PORT";
	public static final String PROXY_ACTIVE = "AO_PROXY_ACTIVE";
	public static final String PAGAMENTOS_USE_PROXY = "WS_PAGAMENTOS_USE_PROXY";
	
	public static final String ORIGEM_CERTIDAO_FRONTOFFICE = "F";
	public static final String ORIGEM_CERTIDAO_BACKOFFICE = "B";
	
	/*
	 * Languages
	 */
	public static final String LANGUAGE_PT = "pt_PT";
	public static final String LANGUAGE_EN = "en_EN";
	
	/*
	 * Import/Export da distribuição dos pedidos em ficheiro Excel
	 */
	public static final short DIST_TITLE_ROW = 0;
	public static final short DIST_SUBTITLE_ROW = 2;
	public static final short DIST_TABLE_HEADER_ROW = 5;
	public static final short DIST_TABLE_START_ROW = 6;
	
	public static final short DIST_EXCEL_COLS = 3;
	public static final short DIST_IDX_NOME_CONS = 0;
	public static final short DIST_IDX_COD_CONS = 1;
	public static final short DIST_IDX_DISTRIBUICAO= 2;
	public static final short DIST_IDX_A = 2;
	public static final short DIST_IDX_AL = 3;
	public static final short DIST_IDX_AM = 4;
	public static final short DIST_IDX_AN = 5;
	public static final short DIST_IDX_CH = 6;
	public static final short DIST_IDX_CM = 7;
	public static final short DIST_IDX_CP = 8;
	public static final short DIST_IDX_CRA = 9;
	public static final short DIST_IDX_DJ = 10;
	public static final short DIST_IDX_EL = 11;
	public static final short DIST_IDX_ERE = 12;
	public static final short DIST_IDX_HJ = 13;
	public static final short DIST_IDX_HL = 14;
	public static final short DIST_IDX_HV = 15;
	public static final short DIST_IDX_L = 16;
	public static final short DIST_IDX_P = 17;
	public static final short DIST_IDX_R = 18;
	public static final short DIST_IDX_RA = 19;
	public static final short DIST_IDX_RE = 20;
	public static final short DIST_IDX_RI = 21;
	public static final short DIST_IDX_T = 22;
	public static final short DIST_IDX_TD = 23;
	public static final short DIST_IDX_TF = 24;
	public static final short DIST_IDX_TLD = 25;
	public static final short DIST_IDX_TLT = 26;
	public static final short DIST_IDX_TPD = 27;
	public static final short DIST_IDX_TPH = 28;
	public static final short DIST_IDX_SVM = 29;

	/*
	 * Backup de Logs
	 */
	public static final String TOMCAT_LOGS_DIRECTORY = "AO_TOMCAT_LOGS_DIRECTORY";
	public static final int PROPERTY_INITIAL_TOMCAT_LOGS = 0;
	public static final int PROPERTY_SLEEP_TOMCAT_LOGS = 60 * 1; //60 * 60 * 12;
	public static final int TOMCAT_LOGS_BACKUP_DAY = 1;
        
        /*
         * Complemento de Preparo
         */
        public final static int MAX_CMP_ARTICLE_CHARS = 50;

        /*
         * Chave de Encriptacao/Desencriptacao
         */
        public static final String ENC_KEY = "VEokHi6pMev62D88";
        
        /*
         * Endereços de acesso ao Automovel Online com base de dados IMS
         */
        public static final String AO_IMS = "AO_IMS_URL";
        public static final String AO_IMS_CERTIFICADOS = "AO_IMS_URL_CERTIFICADOS";
        public static final String AO_IMS_CONSERVATORIAS = "AO_IMS_URL_CONSERVATORIAS";
        public static final String AO_IMS_CONTRIBUINTES = "AO_IMS_URL_CONTRIBUINTES";
        /*
         * Endereços de acesso ao Automovel Online com base de dados PR
         */
        public static final String AO_PR = "AO_PR_URL";
        public static final String AO_PR_CERTIFICADOS = "AO_PR_URL_CERTIFICADOS";
        public static final String AO_PR_CONSERVATORIAS = "AO_PR_URL_CONSERVATORIAS";
        public static final String AO_PR_CONTRIBUINTES = "AO_PR_URL_CONTRIBUINTES";
        
	public static final String PROP_WS_UTILIZADOR_ENDPOINT = "WS_UTILIZADOR_ENDPOINT";
	public static final String PROP_WS_DOMINIO_ENDPOINT = "WS_DOMINIO_ENDPOINT";
	public static final String PROP_WS_TIPODOC_ENDPOINT = "WS_TIPODOC_ENDPOINT";
	public static final String PROP_WS_PEDIDO_ENDPOINT = "WS_PEDIDO_ENDPOINT";
	public static final String PROP_WS_VALORESPAGAR_ENDPOINT = "WS_VALORESPAGAR_ENDPOINT";
	public static final String PROP_WS_CONTEUDO_ENDPOINT = "WS_CONTEUDO_ENDPOINT";
	public static final String PROP_WS_REQUISICAO_ENDPOINT = "WS_REQUISICAO_ENDPOINT";
	public static final String PROP_WS_REQUISICAOFECHO_ENDPOINT = "WS_REQUISICAOFECHO_ENDPOINT";
	public static final String PROP_WS_CODIGO_POSTAL_ENDPOINT = "WS_CODIGO_POSTAL_ENDPOINT";
	public static final String PROP_WS_DOCUMENTO_FILENET_ENDPOINT = "WS_DOCUMENTO_FILENET_ENDPOINT";
	public static final String PROP_WS_ATO_ENDPOINT = "WS_ATO_ENDPOINT";
	public static final String PROP_WS_DOCUMENTO_CONTABILISTICO_ENDPOINT = "WS_DOCUMENTO_CONTABILISTICO_ENDPOINT";
	public static final String PROP_WS_ADVOGADO_ENDPOINT = "WS_ADVOGADO_ENDPOINT";
	public static final String PROP_WS_CERTIDAO_PERMANENTE_ENDPOINT = "WS_CERTIDAO_PERMANENTE_ENDPOINT";
	public static final String PROP_WS_ESTADO_EMISSAO_ENDPOINT = "WS_ESTADO_EMISSAO_ENDPOINT";
    public static final String PROP_WS_REFMULTIBANCO_ENDPOINT = "WS_REFMULTIBANCO_ENDPOINT";

	
	/*
	 * Tipos de Pedido PR
	 */
	
	public static final long TIPO_APREENSAO_PR = 30L;
	public static final long TIPO_ALTERACAOLOCACAO_PR = 23L;
	public static final long TIPO_ALTERACAOMORADA_PR = 201L;
	public static final long TIPO_ALTERACAONOME_PR = 201L;
	public static final long TIPO_ALTERACAONOME_MORADA_PR = 201L;
	public static final long TIPO_CERTIDAOONLINE_PR = 118L;
	public static final long TIPO_CANCELAMENTOHIPOTECA_PR = 26L;
	public static final long TIPO_CANCELAMENTOMATRICULA_PR = 26L;
	public static final long TIPO_CANCELAMENTOPENHORA_PR = 26L;
	public static final long TIPO_CANCELAMENTOREGISTOACCAO_PR = 26L;
	public static final long TIPO_DECISAOJUDICIAL_PR = 69L;
	public static final long TIPO_EXTINCAOLOCACAO_PR = 26L;
	public static final long TIPO_EXTINCAORESERVA_PR = 26L;
	public static final long TIPO_HIPOTECAJUDICIAL_PR = 39L;
	public static final long TIPO_HIPOTECALEGAL_PR = 38L;
	public static final long TIPO_HIPOTECAVOLUNTARIA_PR = 37L;
	public static final long TIPO_LOCACAO_PR = 31L;
	public static final long TIPO_PENHORA_PR = 44L;
	public static final long TIPO_COMPRAVENDA_PR = 21L;
	public static final long TIPO_REGISTOACCAO_PR = 68L;
	public static final long TIPO_RENTACAR_PR = 205L;
	public static final long TIPO_RESERVA_PR = 27L;
	public static final long TIPO_REGISTOINICIAL_PR = 20L;
	public static final long TIPO_SEGUNDAVIAMATRICULA_PR = 119L;
	public static final long TIPO_TRANSITORIO_PR = 21L;
	public static final long TIPO_TRANSMISSAODOACAO_PR = 21L;
	public static final long TIPO_TRANSMISSAOFUSAO_PR = 21L;
	public static final long TIPO_TRANSMISSAOLOCACAO_LOCADOR_PR = 21L;
	public static final long TIPO_TRANSMISSAOLOCACAO_LOCATARIO_PR = 33L;
	public static final long TIPO_TRANSMISSAOPARTILHADIVORCIO_PR = 21L;
	public static final long TIPO_TRANSMISSAOPARTILHAHERANCA_PR = 21L;
        public static final long TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL_PR = 233L;
        public static final long TIPO_CMP_PR = 240L;
        public static final long TIPO_COMPRAVENDA_ALDESPECIAL_PR = 21L;
        public static final long TIPO_COMPRAVENDAALDESPECIAL_PR = 21L;
        public static final long TIPO_CERTIFICADOMATRICULAESPECIAL_PR = 232L;
	
	/*
	 * Tipo de Autenticação
	 */
	public static final String TIPO_AUT_ADVOGADO = "CA";
	public static final String TIPO_AUT_NOTARIO = "CN";
	public static final String TIPO_AUT_SOLICITADOR = "CS";
	public static final String TIPO_AUT_REVENDEDOR = "CR";
	public static final String TIPO_AUT_CIDADAO = "CC";
	
	/*
	 * Qualidade do Apresentante na PR
	 */
	public static final String QUALIDADE_ADVOGADO = "ADV";
	public static final String QUALIDADE_NOTARIO = "NT";
	public static final String QUALIDADE_REVENDEDOR = "RVD";
	public static final String QUALIDADE_SOLICITADOR = "SLC";
	public static final String QUALIDADE_CIDADAO = "CDD";
	
	/*
	 * Estados de Pedido PR
	 */
	public static final String PENDENTE_PR = "PAO";
	public static final String REQUERIDO_PR = "PPG";
	public static final String RECUSADO_PR = "REC";
	public static final String CONCLUIDO_PR = "CC";//antes este estado estava como CNF, mas isso era errado, pois, concluido e confirmado são 2 estados diferentes
	public static final String CANCELADO_PR = "ARQ";
	public static final String CORRECTIVO_PR = "PSD";
	public static final String APRESENTADO_PR = "PCF";
	public static final String APRESENTADO_PR_2 = "PEL";
	public static final String REJEITADO_PR = "REJ";
	public static final String PENDENTE_EDICAO_ONLINE_PR = "POSD";
        public static final String CONFIRMADO_PR = "CNF";
        public static final String PENDENTE_AVALIACAO_PR = "PAV";
        public static final String NOTIFICADO_PR = "NOTI";
	
	//public static final int DOC_CEDULA_PROF_DEPRECATED = -1;
	
	public static final int DOC_CEDULA_PROF_ADVOGADO = 2;
	public static final int DOC_CEDULA_PROF_SOLICITADOR = 3;
	public static final int DOC_CEDULA_PROF_NOTARIO = 4;
	
	public static final String DOC_BI_DESC = "Bilhete de Identidade";
	public static final String DOC_PC_DESC = "Pessoa Colectiva";
	public static final String DOC_CEDULA_PROF_ADVOGADO_DESC = "Cédula Profissional de Advogado";
	public static final String DOC_CEDULA_PROF_SOLICITADOR_DESC = "Cédula Profissional de Solicitador";
	public static final String DOC_CEDULA_PROF_NOTARIO_DESC = "Cédula Profissional de Notário";
	public static final String DOC_OUTRO_PASSAPORTE_DESC = "Passaporte";
	public static final String DOC_OUTRO_RESIDENCIA_DESC = "Cartão de Residência";
	public static final String DOC_OUTRO_CARTACONDUCAO_DESC = "Carta de Condução";
	public static final String DOC_OUTRO_IDREVENDEDOR_DESC = "Identificação de Revendedor";
	
	/*
	 * Documentos de Identificacao PR
	 */
	
	//public static final String DOC_CEDULA_PROF_PR_DEPRECATED = "CEP";
	
	public static final String DOC_CEDULA_PROF_ADVOGADO_PR = "CEPA";
	public static final String DOC_CEDULA_PROF_SOLICITADOR_PR = "CEPS";
	public static final String DOC_CEDULA_PROF_NOTARIO_PR = "CEPN";

	public static final String DOC_OUTRO_PASSAPORTE_PR = "PASS";
	public static final String DOC_OUTRO_RESIDENCIA_PR = "CRES";
	public static final String DOC_OUTRO_CARTACONDUCAO_PR = "CCON";
	public static final String DOC_OUTRO_IDREVENDEDOR_PR = "IDREV";
	public static final String DOC_CARTAO_CIDADAO_PR = "CC";
	
	public static final String DOC_CIDEU_PR = "CIDEU";

	// Validação Matrícula
	public static final String MATRICULA_ACTIVA = "A";
	public static final String MATRICULA_CANCELADA = "C";
	
	public static final String ORIGEM_ONLINE = "O";
	
	public static final String PESSOA_SINGULAR = "PS";
	public static final String PESSOA_COLECTIVA = "PC";
	
	public static final String MAIOR_IDADE = "M";
	public static final String MENOR_IDADE = "N";
	
	public static final String SIM = "S";
	public static final String NAO = "N";
	
	public static final String TRUE = "true";
	public static final String FALSE = "false";
	
	public static final String APROVACAO_COM = "V";
	public static final String APROVACAO_SEM = "S";
	
	public static final int SEM_CERTIFICADO = -1;
	
	public static final String DOC_TIPO_CERTIDAO = "CPRCM";
	public static final String DOC_RECEBIDO = "R";
	public static final String DOC_EMITIDO = "E";
	public static final String DOC_MODALIDADE = "ON";
	public static final long DOC_TIPO_DOCUMENTO_CERTIDAO = 12;
	
	public static final String AREA_FUNCIONAL = "RVC";
	
	public static final String CATEGORIA_PEDIDO_GERAL = "RFJ"; //imediato N
	public static final String CATEGORIA_PEDIDO_CERTIDAO_2VIA = "ECDOC"; //imediato S
	
	public static final String MORADA_NACIONAL = "N";
	
	public static final String PORTUGAL_COD = "PT";
	
	public static final String MODALIDADE_PAGAMENTO_REFMB = "REF";
	
	// Códigos de Informação Ato
	public static final String DATA_CONFIRMACAO = "";
	public static final String DATA_NEGOCIO = "DT_NEGOCIO";
	public static final String DESCRITIVO_TRIBUNAL = "NOME_TRIBUNAL";
	public static final String NOME_ENTIDADE = "NOME_ENTIDADE";
	public static final String N_PROCESSO = "NUM_PROCESSO";
	public static final String RENTACAR = "RENT_A_CAR";
	public static final String QUANTIA_RESERVA = "QUANTIA_RESERVA";
	public static final String CLAUSULAPENAL_RESERVA = "CLAUSULA_PENAL";
	public static final String DATA_INICIO_LOCACAO = "DT_INICIO";
	public static final String DATA_FIM_LOCACAO = "DT_FIM";
	public static final String DATA_CONTRATO = "DT_CONTRATO_LOC";
	public static final String NUM_APRESENTACAO_REGISTO = "NUM_AP";
	public static final String DATA_APRESENTACAO_REGISTO = "DATA_AP";
	public static final String NOME_ANTERIOR = "NOME_ANTERIOR";
	public static final String QUANTIA_HPA = "MONTANTE";
	public static final String MOTIVO_SEGUNDA_VIA = "MOTIVO_EMISSAO";
	public static final String DATA_AA = "DATA_AA";
	public static final String CAUSA_AQUISICAO = "CAUSA_AQUISICAO";
	public static final String OUTRA_CAUSA = "OUTRA_CAUSA";
	
	// Valores de Informação Ato
	public static final String MOTIVO_EMISSAO_EXTRAVIO = "EXT";
	public static final String MOTIVO_EMISSAO_DESTRUICAO = "DTC";
	public static final String CAUSA_AQUISICAO_COMPRAVENDA = "CV";
	public static final String CAUSA_AQUISICAO_OUTRA = "OT";
	public static final String CAUSA_AQUISICAO_DOACAO = "DO";
	public static final String CAUSA_AQUISICAO_FUSAO = "FS";
	public static final String CAUSA_AQUISICAO_DIVORCIO = "D";
	public static final String CAUSA_AQUISICAO_HERANCA = "H";
	public static final String CAUSA_AQUISICAO_TRANSITORIA = "Disposição Transitória";
		
	public static final String ESTADO_DOC_NOVO = "Novo";
	
	public static final String TIPO_DOC_CONTABILISTICO_FATURA = "FT";
	
	public static final String FATURAR_REQUERENTE = "FR";
	public static final String FATURAR_OUTRA = "FO";
        
        public static final String ATO_TRATAMENTO_URGENTE = "N";
        public static final String ATO_TRATAMENTO_IMEDIATO = "N";
        
        public static final String CANAL_E_MAIL = "E-Mail";
        public static final String CANAL_CTT = "CTT";
        public static final String CANAL_PRESENCIAL = "Presencial";
        
        public static final String TIPO_INTERVENIENTES_AMBITO = "F";
        public static final String TIPO_NOTIFICACAO_ESPECIAL = "NOTESP";
        
        public static final String EST_NOTIF_POR_EXPEDIR = "PE";
        public static final String EST_NOTIF_EXPEDIDA_AGUARDA_CONF = "EA";
        public static final String EST_NOTIF_EXPEDIDA_RECECAO_CONF = "ER";
        public static final String EST_NOTIF_EXPEDIDA = "EX";
        
        public static final String CANAL_COD_E_MAIL = "EM";
        public static final String CANAL_COD_CORR_NORM = "CN";
        public static final String CANAL_COD_CORR_REG = "CR";
}
