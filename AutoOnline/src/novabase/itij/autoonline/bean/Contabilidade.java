package novabase.itij.autoonline.bean;

import java.io.Serializable;

import novabase.itij.autoonline.Utils;

public class Contabilidade implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4199879292139154620L;
	private String nomeConservatoria;
	private int numCompraVenda;
	private int numTransitorio;
	private int numPenhora;
	private int numCertidao;
	private int numReserva;
	private int numLocacao;
	private int numExtincaoReserva;
	private int numExtincaoLocacao;
	private int numAlteracaoNome;
	private int numAlteracaoMorada;
	private int numTransLocacaoLocatario;
	private int numTransLocacaoLocador;
	private int numAlteracaoLocacao;
	private int numCancelaMatricula;
	private int numRegistoInicial;
	private int numHipotecaLegal;
	private int numHipotecaJudicial;
	private int numHipotecaVoluntaria;
	private int numCancelamentoHipoteca;
	private int numTransDoacao;
	private int numTransPartilhaHeranca;
	private int numTransPartilhaDivorcio;
	private int numSegundaViaMatricula;
	private int numRegistoAccao;
	private int numCancelaRegistoAccao;
	private int numDecisaoJudicial;
	private int numCancelamentoPenhora;
	private int numTransFusao;
	private int numSuprimentos;
        private int numTransferenciaPropriedadeEspecial;
        private int numCertificadoMatriculaEspecial;
        private int numTransferenciaALDEspecial;
        private int numCMP; //added @ 29/06/2016
	
	private int numTotal;
	
	private double valorCompraVenda;
	private double valorTransitorio;
	private double valorPenhora;
	private double valorReserva;
	private double valorLocacao;
	private double valorExtincaoReserva;
	private double valorExtincaoLocacao;
	private double valorAlteracaoNome;
	private double valorAlteracaoMorada;
	private double valorTransLocacaoLocatario;
	private double valorTransLocacaoLocador;
	private double valorAlteracaoLocacao;
	private double valorCancelaMatricula;
	private double valorRegistoInicial;
	private double valorHipotecaLegal;
	private double valorHipotecaJudicial;
	private double valorHipotecaVoluntaria;
	private double valorCancelamentoHipoteca;
	private double valorTransDoacao;
	private double valorTransPartilhaHeranca;
	private double valorTransPartilhaDivorcio;
	private double valorSegundaViaMatricula;
	private double valorRegistoAccao;
	private double valorCancelaRegistoAccao;
	private double valorDecisaoJudicial;
	private double valorCancelamentoPenhora;
	private double valorTransFusao;
	private double valorSuprimentos;
        private double valorTransferenciaPropriedadeEspecial;
        private double valorCertificadoMatriculaEspecial;
        private double valorTransferenciaALDEspecial;
        private double valorCMP;    //added @ 29/06/2016
	
	@SuppressWarnings("unused")
	private double valorTotalCons;
	
	public String getNomeConservatoria() {
		return nomeConservatoria;
	}
	public void setNomeConservatoria(String nomeConservatoria) {
		this.nomeConservatoria = nomeConservatoria;
	}
	public int getNumCompraVenda() {
		return numCompraVenda;
	}
	public void setNumCompraVenda(int numCompraVenda) {
		this.numCompraVenda = numCompraVenda;
	}
	public int getNumTransitorio() {
		return numTransitorio;
	}
	public void setNumTransitorio(int numTransitorio) {
		this.numTransitorio = numTransitorio;
	}
	public int getNumPenhora() {
		return numPenhora;
	}
	public void setNumPenhora(int numPenhora) {
		this.numPenhora = numPenhora;
	}
	public int getNumCertidao() {
		return numCertidao;
	}
	public void setNumCertidao(int numCertidao) {
		this.numCertidao = numCertidao;
	}
	public int getNumReserva() {
		return numReserva;
	}
	public void setNumReserva(int numReserva) {
		this.numReserva = numReserva;
	}
	public int getNumLocacao() {
		return numLocacao;
	}
	public void setNumLocacao(int numLocacao) {
		this.numLocacao = numLocacao;
	}
	public int getNumExtincaoReserva() {
		return numExtincaoReserva;
	}
	public void setNumExtincaoReserva(int numExtincaoReserva) {
		this.numExtincaoReserva = numExtincaoReserva;
	}
	public int getNumExtincaoLocacao() {
		return numExtincaoLocacao;
	}
	public void setNumExtincaoLocacao(int numExtincaoLocacao) {
		this.numExtincaoLocacao = numExtincaoLocacao;
	}
	public int getNumAlteracaoNome() {
		return numAlteracaoNome;
	}
	public void setNumAlteracaoNome(int numAlteracaoNome) {
		this.numAlteracaoNome = numAlteracaoNome;
	}
	public int getNumAlteracaoMorada() {
		return numAlteracaoMorada;
	}
	public void setNumAlteracaoMorada(int numAlteracaoMorada) {
		this.numAlteracaoMorada = numAlteracaoMorada;
	}
	public int getNumTransLocacaoLocatario() {
		return numTransLocacaoLocatario;
	}
	public void setNumTransLocacaoLocatario(int numTransLocacaoLocatario) {
		this.numTransLocacaoLocatario = numTransLocacaoLocatario;
	}
	public int getNumTransLocacaoLocador() {
		return numTransLocacaoLocador;
	}
	public void setNumTransLocacaoLocador(int numTransLocacaoLocador) {
		this.numTransLocacaoLocador = numTransLocacaoLocador;
	}
	public int getNumAlteracaoLocacao() {
		return numAlteracaoLocacao;
	}
	public void setNumAlteracaoLocacao(int numAlteracaoLocacao) {
		this.numAlteracaoLocacao = numAlteracaoLocacao;
	}
	public int getNumCancelaMatricula() {
		return numCancelaMatricula;
	}
	public void setNumCancelaMatricula(int numCancelaMatricula) {
		this.numCancelaMatricula = numCancelaMatricula;
	}
	public int getNumRegistoInicial() {
		return numRegistoInicial;
	}
	public void setNumRegistoInicial(int numRegistoInicial) {
		this.numRegistoInicial = numRegistoInicial;
	}
	public int getNumHipotecaLegal() {
		return numHipotecaLegal;
	}
	public void setNumHipotecaLegal(int numHipotecaLegal) {
		this.numHipotecaLegal = numHipotecaLegal;
	}
	public int getNumHipotecaJudicial() {
		return numHipotecaJudicial;
	}
	public void setNumHipotecaJudicial(int numHipotecaJudicial) {
		this.numHipotecaJudicial = numHipotecaJudicial;
	}
	public int getNumHipotecaVoluntaria() {
		return numHipotecaVoluntaria;
	}
	public void setNumHipotecaVoluntaria(int numHipotecaVoluntaria) {
		this.numHipotecaVoluntaria = numHipotecaVoluntaria;
	}
	public int getNumCancelamentoHipoteca() {
		return numCancelamentoHipoteca;
	}
	public void setNumCancelamentoHipoteca(int numCancelamentoHipoteca) {
		this.numCancelamentoHipoteca = numCancelamentoHipoteca;
	}
	public int getNumTransDoacao() {
		return numTransDoacao;
	}
	public void setNumTransDoacao(int numTransDoacao) {
		this.numTransDoacao = numTransDoacao;
	}
	public int getNumTransPartilhaHeranca() {
		return numTransPartilhaHeranca;
	}
	public void setNumTransPartilhaHeranca(int numTransPartilhaHeranca) {
		this.numTransPartilhaHeranca = numTransPartilhaHeranca;
	}
	public int getNumTransPartilhaDivorcio() {
		return numTransPartilhaDivorcio;
	}
	public void setNumTransPartilhaDivorcio(int numTransPartilhaDivorcio) {
		this.numTransPartilhaDivorcio = numTransPartilhaDivorcio;
	}
	public int getNumSegundaViaMatricula() {
		return numSegundaViaMatricula;
	}
	public void setNumSegundaViaMatricula(int numSegundaViaMatricula) {
		this.numSegundaViaMatricula = numSegundaViaMatricula;
	}
	public int getNumRegistoAccao() {
		return numRegistoAccao;
	}
	public void setNumRegistoAccao(int numRegistoAccao) {
		this.numRegistoAccao = numRegistoAccao;
	}
	public int getNumCancelaRegistoAccao() {
		return numCancelaRegistoAccao;
	}
	public void setNumCancelaRegistoAccao(int numCancelaRegistoAccao) {
		this.numCancelaRegistoAccao = numCancelaRegistoAccao;
	}
	public int getNumDecisaoJudicial() {
		return numDecisaoJudicial;
	}
	public void setNumDecisaoJudicial(int numDecisaoJudicial) {
		this.numDecisaoJudicial = numDecisaoJudicial;
	}
	public int getNumCancelamentoPenhora() {
		return numCancelamentoPenhora;
	}
	public void setNumCancelamentoPenhora(int numCancelamentoPenhora) {
		this.numCancelamentoPenhora = numCancelamentoPenhora;
	}
	public int getNumTransFusao() {
		return numTransFusao;
	}
	public void setNumTransFusao(int numTransFusao) {
		this.numTransFusao = numTransFusao;
	}
	public int getNumSuprimentos() {
		return numSuprimentos;
	}
	public void setNumSuprimentos(int numSuprimentos) {
		this.numSuprimentos = numSuprimentos;
	}
        public int getNumTransferenciaPropriedadeEspecial() {
                return numTransferenciaPropriedadeEspecial;
        }
        public void setNumTransferenciaPropriedadeEspecial(int numTransferenciaPropriedadeEspecial) {
                this.numTransferenciaPropriedadeEspecial = numTransferenciaPropriedadeEspecial;
        }
        public int getNumCertificadoMatriculaEspecial() {
                return numCertificadoMatriculaEspecial;
        }
        public void setNumCertificadoMatriculaEspecial(int numCertificadoMatriculaEspecial) {
                this.numCertificadoMatriculaEspecial = numCertificadoMatriculaEspecial;
        }
        public int getNumTransferenciaALDEspecial() {
                return numTransferenciaALDEspecial;
        }
        public void setNumTransferenciaALDEspecial(int numTransferenciaALDEspecial) {
                this.numTransferenciaALDEspecial = numTransferenciaALDEspecial;
        }
        public int getNumCMP() {
            return numCMP;
        }
        public void setNumCMP(int numCMP) {
            this.numCMP = numCMP;
        }
        public int getNumTotal() {
		return numTotal;
	}
	public void setNumTotal(int numTotal) {
		this.numTotal = numTotal;
	}	
	public double getValorCompraVenda() {
		return valorCompraVenda;
	}
	public String getValorCompraVenda(boolean gui) {
		if(getValorCompraVenda()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorCompraVenda);
	}
	public void setValorCompraVenda(double valorCompraVenda) {
		this.valorCompraVenda = valorCompraVenda;
	}
	public double getValorTransitorio() {
		return valorTransitorio;
	}
	public String getValorTransitorio(boolean gui) {
		if(getValorTransitorio()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorTransitorio);
	}
	public void setValorTransitorio(double valorTransitorio) {
		this.valorTransitorio = valorTransitorio;
	}
	public double getValorPenhora() {
		return valorPenhora;
	}
	public String getValorPenhora(boolean gui) {
		if(getValorPenhora()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorPenhora);
	}
	public void setValorPenhora(double valorPenhora) {
		this.valorPenhora = valorPenhora;
	}
	public double getValorReserva() {
		return valorReserva;
	}
	public String getValorReserva(boolean gui) {
		if(getValorReserva()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorReserva);
	}
	public void setValorReserva(double valorReserva) {
		this.valorReserva = valorReserva;
	}
	public double getValorLocacao() {
		return valorLocacao;
	}
	public String getValorLocacao(boolean gui) {
		if(getValorLocacao()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorLocacao);
	}
	public void setValorLocacao(double valorLocacao) {
		this.valorLocacao = valorLocacao;
	}
	public double getValorExtincaoReserva() {
		return valorExtincaoReserva;
	}
	public String getValorExtincaoReserva(boolean gui) {
		if(getValorExtincaoReserva()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorExtincaoReserva);
	}
	public void setValorExtincaoReserva(double valorExtincaoReserva) {
		this.valorExtincaoReserva = valorExtincaoReserva;
	}
	public double getValorExtincaoLocacao() {
		return valorExtincaoLocacao;
	}
	public String getValorExtincaoLocacao(boolean gui) {
		if(getValorExtincaoLocacao()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorExtincaoLocacao);
	}
	public void setValorExtincaoLocacao(double valorExtincaoLocacao) {
		this.valorExtincaoLocacao = valorExtincaoLocacao;
	}
	public double getValorAlteracaoNome() {
		return valorAlteracaoNome;
	}
	public String getValorAlteracaoNome(boolean gui) {
		if(getValorAlteracaoNome()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorAlteracaoNome);
	}
	public void setValorAlteracaoNome(double valorAlteracaoNome) {
		this.valorAlteracaoNome = valorAlteracaoNome;
	}
	public double getValorAlteracaoMorada() {
		return valorAlteracaoMorada;
	}
	public String getValorAlteracaoMorada(boolean gui) {
		if(getValorAlteracaoMorada()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorAlteracaoMorada);
	}
	public void setValorAlteracaoMorada(double valorAlteracaoMorada) {
		this.valorAlteracaoMorada = valorAlteracaoMorada;
	}
	public double getValorTransLocacaoLocatario() {
		return valorTransLocacaoLocatario;
	}
	public String getValorTransLocacaoLocatario(boolean gui) {
		if(getValorTransLocacaoLocatario()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorTransLocacaoLocatario);
	}
	public void setValorTransLocacaoLocatario(double valorTransLocacaoLocatario) {
		this.valorTransLocacaoLocatario = valorTransLocacaoLocatario;
	}
	public double getValorTransLocacaoLocador() {
		return valorTransLocacaoLocador;
	}
	public String getValorTransLocacaoLocador(boolean gui) {
		if(getValorTransLocacaoLocador()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorTransLocacaoLocador);
	}
	public void setValorTransLocacaoLocador(double valorTransLocacaoLocador) {
		this.valorTransLocacaoLocador = valorTransLocacaoLocador;
	}
	public double getValorAlteracaoLocacao() {
		return valorAlteracaoLocacao;
	}
	public String getValorAlteracaoLocacao(boolean gui) {
		if(getValorAlteracaoLocacao()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorAlteracaoLocacao);
	}
	public void setValorAlteracaoLocacao(double valorAlteracaoLocacao) {
		this.valorAlteracaoLocacao = valorAlteracaoLocacao;
	}
	public double getValorCancelaMatricula() {
		return valorCancelaMatricula;
	}
	public String getValorCancelaMatricula(boolean gui) {
		if(getValorCancelaMatricula()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorCancelaMatricula);
	}
	public void setValorCancelaMatricula(double valorCancelaMatricula) {
		this.valorCancelaMatricula = valorCancelaMatricula;
	}
	public double getValorRegistoInicial() {
		return valorRegistoInicial;
	}
	public String getValorRegistoInicial(boolean gui) {
		if(getValorRegistoInicial()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorRegistoInicial);
	}
	public void setValorRegistoInicial(double valorRegistoInicial) {
		this.valorRegistoInicial = valorRegistoInicial;
	}
	public double getValorHipotecaLegal() {
		return valorHipotecaLegal;
	}
	public String getValorHipotecaLegal(boolean gui) {
		if(getValorHipotecaLegal()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorHipotecaLegal);
	}
	public void setValorHipotecaLegal(double valorHipotecaLegal) {
		this.valorHipotecaLegal = valorHipotecaLegal;
	}
	public double getValorHipotecaJudicial() {
		return valorHipotecaJudicial;
	}
	public String getValorHipotecaJudicial(boolean gui) {
		if(getValorHipotecaJudicial()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorHipotecaJudicial);
	}
	public void setValorHipotecaJudicial(double valorHipotecaJudicial) {
		this.valorHipotecaJudicial = valorHipotecaJudicial;
	}	
	public double getValorHipotecaVoluntaria() {
		return valorHipotecaVoluntaria;
	}
	public String getValorHipotecaVoluntaria(boolean gui) {
		if(getValorHipotecaVoluntaria()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorHipotecaVoluntaria);
	}
	public void setValorHipotecaVoluntaria(double valorHipotecaVoluntaria) {
		this.valorHipotecaVoluntaria = valorHipotecaVoluntaria;
	}	
	public double getValorCancelamentoHipoteca() {
		return valorCancelamentoHipoteca;
	}
	public String getValorCancelamentoHipoteca(boolean gui) {
		if(getValorCancelamentoHipoteca()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorCancelamentoHipoteca);
	}
	public void setValorCancelamentoHipoteca(double valorCancelamentoHipoteca) {
		this.valorCancelamentoHipoteca = valorCancelamentoHipoteca;
	}
	public double getValorTransDoacao() {
		return valorTransDoacao;
	}
	public String getValorTransDoacao(boolean gui) {
		if(getValorTransDoacao()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorTransDoacao);
	}
	public void setValorTransDoacao(double valorTransDoacao) {
		this.valorTransDoacao = valorTransDoacao;
	}
	public double getValorTransPartilhaHeranca() {
		return valorTransPartilhaHeranca;
	}
	public String getValorTransPartilhaHeranca(boolean gui) {
		if(getValorTransPartilhaHeranca()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorTransPartilhaHeranca);
	}
	public void setValorTransPartilhaHeranca(double valorTransPartilhaHeranca) {
		this.valorTransPartilhaHeranca = valorTransPartilhaHeranca;
	}
	public double getValorTransPartilhaDivorcio() {
		return valorTransPartilhaDivorcio;
	}
	public String getValorTransPartilhaDivorcio(boolean gui) {
		if(getValorTransPartilhaDivorcio()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorTransPartilhaDivorcio);
	}
	public void setValorTransPartilhaDivorcio(double valorTransPartilhaDivorcio) {
		this.valorTransPartilhaDivorcio = valorTransPartilhaDivorcio;
	}
	public double getValorSegundaViaMatricula() {
		return valorSegundaViaMatricula;
	}
	public String getValorSegundaViaMatricula(boolean gui) {
		if(getValorSegundaViaMatricula()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorSegundaViaMatricula);
	}
	public void setValorSegundaViaMatricula(double valorSegundaViaMatricula) {
		this.valorSegundaViaMatricula = valorSegundaViaMatricula;
	}
	public double getValorRegistoAccao() {
		return valorRegistoAccao;
	}
	public String getValorRegistoAccao(boolean gui) {
		if(getValorRegistoAccao()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorRegistoAccao);
	}
	public void setValorRegistoAccao(double valorRegistoAccao) {
		this.valorRegistoAccao = valorRegistoAccao;
	}
	public double getValorCancelaRegistoAccao() {
		return valorCancelaRegistoAccao;
	}
	public String getValorCancelaRegistoAccao(boolean gui) {
		if(getValorCancelaRegistoAccao()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorCancelaRegistoAccao);
	}
	public void setValorCancelaRegistoAccao(double valorCancelaRegistoAccao) {
		this.valorCancelaRegistoAccao = valorCancelaRegistoAccao;
	}
	public double getValorDecisaoJudicial() {
		return valorDecisaoJudicial;
	}
	public String getValorDecisaoJudicial(boolean gui) {
		if(getValorDecisaoJudicial()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorDecisaoJudicial);
	}
	public void setValorDecisaoJudicial(double valorDecisaoJudicial) {
		this.valorDecisaoJudicial = valorDecisaoJudicial;
	}	
	public double getValorCancelamentoPenhora() {
		return valorCancelamentoPenhora;
	}
	public String getValorCancelamentoPenhora(boolean gui) {
		if(getValorCancelamentoPenhora()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorCancelamentoPenhora);
	}
	public void setValorCancelamentoPenhora(double valorCancelamentoPenhora) {
		this.valorCancelamentoPenhora = valorCancelamentoPenhora;
	}
	public double getValorTransFusao() {
		return valorTransFusao;
	}
	public String getValorTransFusao(boolean gui) {
		if(getValorTransFusao()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorTransFusao);
	}
	public void setValorTransFusao(double valorTransFusao) {
		this.valorTransFusao = valorTransFusao;
	}
	
	public double getValorSuprimentos() {
		return valorSuprimentos;
	}
	public String getValorSuprimentos(boolean gui) {
		if(getValorSuprimentos()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorSuprimentos);
	}
	public void setValorSuprimentos(double valorSuprimentos) {
		this.valorSuprimentos = valorSuprimentos;
	}
              public double getValorTransferenciaPropriedadeEspecial() {
                        return valorTransferenciaPropriedadeEspecial;
              }              
              public String getValorTransferenciaPropriedadeEspecial(boolean gui) {
                             if(getValorTransferenciaPropriedadeEspecial()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorTransferenciaPropriedadeEspecial);
              }
              public void setValorTransferenciaPropriedadeEspecial(double valorTransferenciaPropriedadeEspecial) {
                       this.valorTransferenciaPropriedadeEspecial = valorTransferenciaPropriedadeEspecial;
              }
              public double getValorCertificadoMatriculaEspecial() {
                       return valorCertificadoMatriculaEspecial;
              }
              public String getValorCertificadoMatriculaEspecial(boolean gui) {
                            if(getValorCertificadoMatriculaEspecial()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(valorCertificadoMatriculaEspecial);
              }
              public void setValorCertificadoMatriculaEspecial(double valorCertificadoMatriculaEspecial) {
                    this.valorCertificadoMatriculaEspecial = valorCertificadoMatriculaEspecial;
              }

               public double getValorTransferenciaALDEspecial() {
                  return valorTransferenciaALDEspecial;
               }
               public String getValorTransferenciaALDEspecial(boolean gui){
                   return getValorTransferenciaALDEspecial() == 0.0 ? "--" : Utils.formatMoneyValues(valorTransferenciaALDEspecial);                             
               }
               public void setValorTransferenciaALDEspecial(double valorTransferenciaALDEspecial) {
                   this.valorTransferenciaALDEspecial = valorTransferenciaALDEspecial;
               }
               
                public double getValorCMP() {
                    return valorCMP;
                }                
                public String getValorCMP(boolean gui) {                    
                    return valorCMP == 0.0 ? "--" : Utils.formatMoneyValues(valorCMP);  
                }
                public void setValorCMP(double valorCMP) {
                    this.valorCMP = valorCMP;
                }             
               
               public double getValorTotalCons() {
		return getValorCompraVenda()+getValorTransitorio()+getValorPenhora()+getValorReserva()+
				getValorLocacao()+getValorExtincaoReserva()+getValorExtincaoLocacao()+getValorAlteracaoNome()+getValorAlteracaoMorada()+
				getValorTransLocacaoLocatario()+getValorTransLocacaoLocador()+getValorAlteracaoLocacao()+getValorCancelaMatricula()+getValorRegistoInicial()+
				getValorHipotecaLegal()+getValorHipotecaJudicial()+getValorHipotecaVoluntaria()+getValorCancelamentoHipoteca()+getValorTransDoacao()+
				getValorTransPartilhaHeranca()+getValorTransPartilhaDivorcio()+getValorSegundaViaMatricula()+getValorRegistoAccao()+getValorCancelaRegistoAccao()+
				getValorDecisaoJudicial()+getValorCancelamentoPenhora()+getValorTransFusao()+getValorSuprimentos()+
                                getValorTransferenciaPropriedadeEspecial()+getValorCertificadoMatriculaEspecial()+
                                getValorTransferenciaALDEspecial()
                                + getValorCMP();
	}
	public String getValorTotalCons(boolean gui) {
		if(getValorTotalCons()==0.0)
			return "--";
		else
			return Utils.formatMoneyValues(getValorTotalCons());
	}
	public void setValorTotalCons(double valorTotalCons) {
		this.valorTotalCons = valorTotalCons;
	}



}
