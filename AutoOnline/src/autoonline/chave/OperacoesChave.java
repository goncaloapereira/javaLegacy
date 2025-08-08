package autoonline.chave;

import java.util.Random;

import autoonline.desencrypter.DesEncrypter;

public class OperacoesChave {

	private char chave[]="Esta_chave_pode_ter_qualquer_valor_desde_letras_maiusculas_minusculas_numeros_ou_underscore".toCharArray();
	
	public OperacoesChave() {
	}

	public String encryptString(String InputStr){
		String caracterDummy="";
		char letraAleatoria;
		char letraCorrente;
		String textoCodificado="";
		char temp[]=InputStr.toCharArray();
		int i = 0;	
		int r = 0;
		int r1 = 0;
		int asciiCode=0;
		String signal="";

		Random rnd = new Random();
		r = rnd.nextInt(2) + 1; 
		
		//Poe caracteres dummy A-Z, a-z ou 0-9
		for (i=1;i<=r;i++){
			rnd = new Random();
			r1 = rnd.nextInt(61);
			if(r1<=9)
				caracterDummy="_"+caracterDummy+(char)(r1+48);
			else if(r1<=35)
				caracterDummy="_"+caracterDummy+(char)(r1+55);
			else
				caracterDummy="_"+caracterDummy+(char)(r1+61);
		}
		
		rnd = new Random();
		r1 = rnd.nextInt(61);
		if(r1<=9)
			letraAleatoria=(char)(r1+48);
		else if(r1<=35)
			letraAleatoria=(char)(r1+55);
		else
			letraAleatoria=(char)(r1+61);

		textoCodificado=caracterDummy+letraAleatoria;
		
		for(i=0;i<temp.length;i++){
			signal="";
			letraCorrente=temp[i];
			asciiCode=(int)letraCorrente+(int)letraAleatoria-(int)chave[i];
			
			while (asciiCode<0 || asciiCode>61){
				if(asciiCode<0){
					asciiCode=asciiCode+61+1;
					signal+="-";
				}else{
					asciiCode=asciiCode-61-1;
					signal+="/";
				}
			}
			
			
			if(asciiCode<=9)
				textoCodificado+=signal+(char)(asciiCode+48);
			else if(asciiCode<=35)
				textoCodificado+=signal+(char)(asciiCode+55);
			else
				textoCodificado+=signal+(char)(asciiCode+61);
		}
		return textoCodificado;
	}

	public String dencryptString(String InputStr){
		char temp[]=InputStr.toCharArray();
		int i=0;
		int numCaracteresLixo=0;
		char letraAleatoria;
		char letraCorrente;
		int asciiCode=0;
		int j=0;
		String textoDescodificado="";
		int factor=0;
		
		for(i=0;i<temp.length;i++){
			if((int)temp[i]==95){
				numCaracteresLixo+=2;
			}else{
				i=temp.length;
			}
		}
		
		letraAleatoria=temp[numCaracteresLixo];
		
		for(i=numCaracteresLixo+1;i<temp.length;i++){
			letraCorrente=temp[i];
			if((int)letraCorrente==47){///
				factor+=62;
			}else if((int)letraCorrente==45){//-
				factor-=62;
			}else{
				asciiCode=(int)letraCorrente;
				if(asciiCode>=97)
					asciiCode-=61;
				else if(asciiCode>=65)
					asciiCode-=55;
				else
					asciiCode-=48;

				asciiCode=factor+asciiCode-(int)letraAleatoria+(int)chave[j];
				factor=0;
				j+=1;
				textoDescodificado+=(char)asciiCode;
			}
		}
		return textoDescodificado;
	}
	
	public String geraChave(int keySize){
		String chave = "";
		int i = 0;
		int r = 0;
		Random rnd;
		
		//O ultimo caracter tem que ser uma letra
		for(i=1;i<keySize;i++){
			rnd = new Random();
			r = rnd.nextInt(61);
			if(r<=9)
				chave+=(char)(r+48);
			else if(r<=35)
				chave+=(char)(r+55);
			else
				chave+=(char)(r+61);
		}
		
		while (chave.length()<keySize){
			rnd = new Random();
			r = rnd.nextInt(51);
			if(r<=25)
				chave+=(char)(r+65);
			else
				chave+=(char)(r+71);
		}
		
		return chave;
	}

	
	public String encryptDES(String str){
		try {
	        // Create encrypter/decrypter class
	        DesEncrypter encrypter = new DesEncrypter();
	        // Encrypt
	        String encrypted = encrypter.encrypt(str);
	        return encrypted;
	        
	    } catch (Exception e) {
	    	return "";
	    }
	}

	
	
	public String decryptDES(String str){
		try {
	        // Create encrypter/decrypter class
	        DesEncrypter encrypter = new DesEncrypter();
	        // Decrypt
	        String decrypted = encrypter.decrypt(str);
	        return decrypted;
	        
	    } catch (Exception e) {
	    	return "";
	    }
	}
	
	public static void main(String[] args) {
		OperacoesChave op = new OperacoesChave();
		DesEncrypter des = new DesEncrypter();
                            //System.out.println(op.decryptDES("xilMgl/FzFWe8TD2syT2TA=="));
                //System.out.println(op.decryptDES("xilMgl/FzFWe8TD2syT2TA=="));
                //System.out.println(op.decryptDES("Ste0j4kyVkBOrappJ75BYQ=="));
                System.out.println(op.decryptDES("MaWrOQc3HXyxKTZjmkEW7g=="));
		/*for(int i=0; i < 63; i++) {
			String pass = op.geraChave(6);
			System.out.println(pass + "," + des.encrypt(pass)); 
		}*/
	}
	
}
