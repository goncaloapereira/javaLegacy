package novabase.itij.autoonline.data;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import novabase.itij.autoonline.data.auto._VoIntervenientes;

public class VoIntervenientes extends _VoIntervenientes {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7938924401283028867L;
        
        private boolean remover;

	public String getDocIdApr() {
		int i = (super.getDocId()==null)?-1:super.getDocId();
		if(i==0) return "Bilhete de Identidade";
		else if(i==1) return "Pessoa Colectiva";
		else if(i==2) return "Cédula Profissional";
		else if(i==3) return "Outro: "+getOutroDocIdApr();
		else return "----";
	}
	
	public String getOutroDocIdApr() {
		int i = (super.getOutroDocId()==null)?-1:super.getOutroDocId();
		if(i==0) return "Passaporte";
		else if(i==1) return "Autorização de Residência";
		else if(i==2) return "Carta de Condução";
		else if(i==3) return "Identificação Revendedor";
		else return "----";
	}

	public void setDataEmissao(String dataEmissao) {	
		SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
		Date parsedDate = new Date();
		
		try {
			parsedDate = formater.parse(dataEmissao);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		super.setDataEmissao(parsedDate);
	}

        public boolean isRemover() {
                return remover;
        }

        public void setRemover(boolean remover) {
                this.remover = remover;
        }
              
        public static class VoIntervenientesList extends ArrayList<VoIntervenientes>{
            
            public enum IntervenienteType{
                RP,
                SP
            }

            public VoIntervenientesList() {
                super(0);
            }

            public VoIntervenientesList(Collection<? extends VoIntervenientes> c) {                
                super(c);
            }
            
            public VoIntervenientes getInterveniente(IntervenienteType type){
                for (VoIntervenientes interv : this){                    
                        if(type.toString().equals(interv.getQualidade())){
                            return interv;
                        }                    
                }
                return null;
            }
            
        }
        
}