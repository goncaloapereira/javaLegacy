package novabase.itij.autoonline.bean;

import java.io.Serializable;

public class Validacoes implements Serializable {
    
               public enum Sujeitos{                   
                   ATIVO,
                   PASSIVO,
                   LOCATARIO,
                   UTILIZADOR;                   
               }
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 833139970104876308L;
	
	private boolean repA;
	private boolean repAcert;
	private boolean repADisabled;
	private boolean repP;
	private boolean repPcert;
	private boolean repPDisabled;
	private boolean repL;
	private boolean repLcert;
	private boolean repLDisabled;
	private boolean sujA;
	private boolean sujP;
	private boolean sujL;
	private boolean sujU;
	private boolean sujUDisabled;
	private boolean utilizador;
	private boolean compravenda;
	private boolean reserva;
	private boolean locacao;
	private boolean extincaoReserva;
	private boolean extincaoLocacao;
	private boolean alteracaoNomeMorada;
	private boolean alteracaoNome;
	private boolean alteracaoMorada;
	private boolean transmissaoLocatario;
	private boolean transmissaoLocador;
	private boolean alteracaoLocacao;
	private boolean cancelamentoMatricula;
	private boolean hipotecaLegal;
	private boolean hipotecaJudicial;
	private boolean hipotecaVoluntaria;
	private boolean cancelamentoHipoteca;
	private boolean transmissaoDoacao;
	private boolean transmissaoPartilhaHeranca;
	private boolean transmissaoPartilhaDivorcio;
	private boolean segundaViaMatricula;
	private boolean registoAccao;
	private boolean cancelamentoRegistoAccao;
	private boolean decisaoJudicial;
	private boolean penhora;
	private boolean cancelamentoPenhora;
	private boolean transmissaoFusao;
        private boolean transferenciaPropriedadeEspecial;  
        private boolean certificadoMatriculaEspecial;
        private boolean transferenciaPropriedadeALD;
              
	public boolean isCompravenda() {
		return compravenda;
	}
	public void setCompravenda(boolean compravenda) {
		this.compravenda = compravenda;
	}
	public boolean isReserva() {
		return reserva;
	}
	public void setReserva(boolean reserva) {
		this.reserva = reserva;
	}
	public boolean isLocacao() {
		return locacao;
	}
	public void setLocacao(boolean locacao) {
		this.locacao = locacao;
	}
	public boolean isExtincaoReserva() {
		return extincaoReserva;
	}
	public void setExtincaoReserva(boolean extincaoReserva) {
		this.extincaoReserva = extincaoReserva;
	}
	public boolean isExtincaoLocacao() {
		return extincaoLocacao;
	}
	public void setExtincaoLocacao(boolean extincaoLocacao) {
		this.extincaoLocacao = extincaoLocacao;
	}
	public boolean isAlteracaoNomeMorada() {
		return alteracaoNomeMorada;
	}
	public void setAlteracaoNomeMorada(boolean alteracaoNomeMorada) {
		this.alteracaoNomeMorada = alteracaoNomeMorada;
	}	
	public boolean isAlteracaoNome() {
		return alteracaoNome;
	}
	public void setAlteracaoNome(boolean alteracaoNome) {
		this.alteracaoNome = alteracaoNome;
	}
	public boolean isAlteracaoMorada() {
		return alteracaoMorada;
	}
	public void setAlteracaoMorada(boolean alteracaoMorada) {
		this.alteracaoMorada = alteracaoMorada;
	}
	public boolean isTransmissaoLocatario() {
		return transmissaoLocatario;
	}
	public void setTransmissaoLocatario(boolean transmissaoLocatario) {
		this.transmissaoLocatario = transmissaoLocatario;
	}
	public boolean isTransmissaoLocador() {
		return transmissaoLocador;
	}
	public void setTransmissaoLocador(boolean transmissaoLocador) {
		this.transmissaoLocador = transmissaoLocador;
	}
	public boolean isAlteracaoLocacao() {
		return alteracaoLocacao;
	}
	public void setAlteracaoLocacao(boolean alteracaoLocacao) {
		this.alteracaoLocacao = alteracaoLocacao;
	}	
	public boolean isCancelamentoMatricula() {
		return cancelamentoMatricula;
	}
	public void setCancelamentoMatricula(boolean cancelamentoMatricula) {
		this.cancelamentoMatricula = cancelamentoMatricula;
	}
	public boolean isHipotecaLegal() {
		return hipotecaLegal;
	}
	public void setHipotecaLegal(boolean hipotecaLegal) {
		this.hipotecaLegal = hipotecaLegal;
	}
	public boolean isHipotecaJudicial() {
		return hipotecaJudicial;
	}
	public void setHipotecaJudicial(boolean hipotecaJudicial) {
		this.hipotecaJudicial = hipotecaJudicial;
	}
	public boolean isHipotecaVoluntaria() {
		return hipotecaVoluntaria;
	}
	public void setHipotecaVoluntaria(boolean hipotecaVoluntaria) {
		this.hipotecaVoluntaria = hipotecaVoluntaria;
	}
	public boolean isCancelamentoHipoteca() {
		return cancelamentoHipoteca;
	}
	public void setCancelamentoHipoteca(boolean cancelamentoHipoteca) {
		this.cancelamentoHipoteca = cancelamentoHipoteca;
	}
	public boolean isTransmissaoDoacao() {
		return transmissaoDoacao;
	}
	public void setTransmissaoDoacao(boolean transmissaoDoacao) {
		this.transmissaoDoacao = transmissaoDoacao;
	}
	public boolean isTransmissaoPartilhaHeranca() {
		return transmissaoPartilhaHeranca;
	}
	public void setTransmissaoPartilhaHeranca(boolean transmissaoPartilhaHeranca) {
		this.transmissaoPartilhaHeranca = transmissaoPartilhaHeranca;
	}	
	public boolean isTransmissaoPartilhaDivorcio() {
		return transmissaoPartilhaDivorcio;
	}
	public void setTransmissaoPartilhaDivorcio(boolean transmissaoPartilhaDivorcio) {
		this.transmissaoPartilhaDivorcio = transmissaoPartilhaDivorcio;
	}
	public boolean isSegundaViaMatricula() {
		return segundaViaMatricula;
	}
	public void setSegundaViaMatricula(boolean segundaViaMatricula) {
		this.segundaViaMatricula = segundaViaMatricula;
	}
	public boolean isRegistoAccao() {
		return registoAccao;
	}
	public void setRegistoAccao(boolean registoAccao) {
		this.registoAccao = registoAccao;
	}
	public boolean isCancelamentoRegistoAccao() {
		return cancelamentoRegistoAccao;
	}
	public void setCancelamentoRegistoAccao(boolean cancelamentoRegistoAccao) {
		this.cancelamentoRegistoAccao = cancelamentoRegistoAccao;
	}
	public boolean isDecisaoJudicial() {
		return decisaoJudicial;
	}
	public void setDecisaoJudicial(boolean decisaoJudicial) {
		this.decisaoJudicial = decisaoJudicial;
	}
	public boolean isPenhora() {
		return penhora;
	}
	public void setPenhora(boolean penhora) {
		this.penhora = penhora;
	}
	public boolean isCancelamentoPenhora() {
		return cancelamentoPenhora;
	}
	public void setCancelamentoPenhora(boolean cancelamentoPenhora) {
		this.cancelamentoPenhora = cancelamentoPenhora;
	}
	public boolean isTransmissaoFusao() {
		return transmissaoFusao;
	}
	public void setTransmissaoFusao(boolean transmissaoFusao) {
		this.transmissaoFusao = transmissaoFusao;
	}

               public boolean isTransferenciaPropriedadeEspecial() {
                    return transferenciaPropriedadeEspecial;
               }

               public void setTransferenciaPropriedadeEspecial(boolean transferenciaPropriedadeEspecial) {
                    this.transferenciaPropriedadeEspecial = transferenciaPropriedadeEspecial;
               }      

               public boolean isCertificadoMatriculaEspecial() {
                    return certificadoMatriculaEspecial;
               }

               public void setCertificadoMatriculaEspecial(boolean certificadoMatriculaEspecial) {
                    this.certificadoMatriculaEspecial = certificadoMatriculaEspecial;
              }

              public boolean isTransferenciaPropriedadeALD() {
                    return transferenciaPropriedadeALD;
              }

              public void setTransferenciaPropriedadeALD(boolean transferenciaPropriedadeALD) {
                    this.transferenciaPropriedadeALD = transferenciaPropriedadeALD;
              }             
                              
              public String toStringPedido(String tipoCertificado) {
		StringBuilder sb = new StringBuilder();
		sb.append("'"+tipoCertificado+"'").append(",");
		sb.append(isCompravenda()).append(",");
		sb.append("'checkCompraVenda',");
		sb.append(isReserva()).append(",");
		sb.append("'checkReserva',");
		sb.append(isLocacao()).append(",");
		sb.append("'checkLocacao',");
		sb.append(isExtincaoReserva()).append(",");
		sb.append(isExtincaoLocacao()).append(",");
		sb.append("'checkExtincao',");
		sb.append(isAlteracaoNomeMorada()).append(",");
		sb.append(isAlteracaoMorada()).append(",");
		sb.append("'checkAlteracaoMorada',");
		sb.append(isAlteracaoNome()).append(",");
		sb.append("'checkAlteracaoNome',");
		sb.append(isTransmissaoLocatario()).append(",");
		sb.append(isTransmissaoLocador()).append(",");
		sb.append("'checkConversaoRegisto',");
		sb.append(isAlteracaoLocacao()).append(",");
		sb.append(isCancelamentoMatricula()).append(",");
		sb.append("'checkOutro'").append(",");
		sb.append(isHipotecaLegal()).append(",");
		sb.append("'checkHipoteca'").append(",");
		sb.append(isHipotecaJudicial()).append(",");
		sb.append(isHipotecaVoluntaria()).append(",");
		sb.append(isCancelamentoHipoteca()).append(",");
		sb.append(isTransmissaoDoacao()).append(",");
		sb.append("'checkOutrasCausas'").append(",");
		sb.append(isTransmissaoPartilhaHeranca()).append(",");
		sb.append(isTransmissaoPartilhaDivorcio()).append(",");
		sb.append(isSegundaViaMatricula()).append(",");
		sb.append("'checkSegundaViaMatricula'").append(",");                            
		sb.append(isRegistoAccao()).append(",");
		sb.append("'checkAccao'").append(",");
		sb.append(isCancelamentoRegistoAccao()).append(",");
		sb.append(isDecisaoJudicial()).append(",");
		sb.append(isPenhora()).append(",");
		sb.append(isCancelamentoPenhora()).append(",");	
		sb.append(isTransmissaoFusao()).append(",");
                sb.append(isTransferenciaPropriedadeEspecial()).append(",");                             
                sb.append(isCertificadoMatriculaEspecial()).append(",");
                sb.append("'checkCertificadoMatriculaEspecial'").append(",");
                sb.append(isTransferenciaPropriedadeALD());
		
		return sb.toString();
	}
	
	public boolean isRepA() {
		return repA;
	}
	public void setRepA(boolean repA) {
		this.repA = repA;
	}
	public boolean isRepAcert() {
		return repAcert;
	}
	public void setRepAcert(boolean repAcert) {
		this.repAcert = repAcert;
	}
	public boolean isRepP() {
		return repP;
	}
	public void setRepP(boolean repP) {
		this.repP = repP;
	}
	public boolean isRepPcert() {
		return repPcert;
	}
	public void setRepPcert(boolean repPcert) {
		this.repPcert = repPcert;
	}
	public boolean isRepL() {
		return repL;
	}
	public void setRepL(boolean repL) {
		this.repL = repL;
	}
	public boolean isRepLcert() {
		return repLcert;
	}
	public void setRepLcert(boolean repLcert) {
		this.repLcert = repLcert;
	}
	public void setRepPDisabled(boolean repPDisabled) {
		this.repPDisabled = repPDisabled;
	}
	public boolean isRepPDisabled() {
		return repPDisabled;
	}
	public boolean isRepADisabled() {
		return repADisabled;
	}
	public void setRepADisabled(boolean repADisabled) {
		this.repADisabled = repADisabled;
	}
	public boolean isRepLDisabled() {
		return repLDisabled;
	}
	public void setRepLDisabled(boolean repLDisabled) {
		this.repLDisabled = repLDisabled;
	}
	
	public String toStringRepresentantes() {
		StringBuilder sb = new StringBuilder();
		sb.append(isRepA()).append(",");
		sb.append("'checkRepSujA',");
		sb.append(isRepAcert()).append(",");
		sb.append("'checkConfirmoSujA',");
		sb.append(isRepADisabled()).append(",");
		sb.append(isRepP()).append(",");
		sb.append("'checkRepSujP',");
		sb.append(isRepPcert()).append(",");
		sb.append("'checkConfirmoSujP',");
		sb.append(isRepPDisabled()).append(",");
		sb.append(isRepL()).append(",");
		sb.append("'checkRepL',");
		sb.append(isRepLcert()).append(",");
		sb.append("'checkConfirmoSujL',");
		sb.append(isRepLDisabled()).append(",");		
		sb.append("'RepSujActivo',");
		sb.append("'RepSujPassivo',");
		sb.append("'RepLocatario'");
		
		return sb.toString();
	}
	
	public boolean isUtilizador() {
		return utilizador;
	}
	public void setUtilizador(boolean utilizador) {
		this.utilizador = utilizador;
	}
	public boolean isSujA() {
		return sujA;
	}
	public void setSujA(boolean sujA) {
		this.sujA = sujA;
	}
	public boolean isSujP() {
		return sujP;
	}
	public void setSujP(boolean sujP) {
		this.sujP = sujP;
	}
	public boolean isSujL() {
		return sujL;
	}
	public void setSujL(boolean sujL) {
		this.sujL = sujL;
	}
	public boolean isSujU() {
		return sujU;
	}
	public void setSujU(boolean sujU) {
		this.sujU = sujU;
	}
	public boolean isSujUDisabled() {
		return sujUDisabled;
	}
	public void setSujUDisabled(boolean sujUDisabled) {
		this.sujUDisabled = sujUDisabled;
	}	
		
	public String toStringSujeitos() {
		StringBuilder sb = new StringBuilder();
		sb.append(isSujA()).append(",");
		sb.append("'div_sujA',");
		sb.append(isSujP()).append(",");
		sb.append("'div_sujP',");
		sb.append(isSujL()).append(",");
		sb.append("'div_sujL',");
		sb.append(isSujUDisabled()).append(",");
		sb.append("'div_sujU',");
		sb.append(isSujU()).append(",");		
		sb.append("'checkSujU',");
		sb.append("'div_checkSujU'");
		
		return sb.toString();
	}		
}
