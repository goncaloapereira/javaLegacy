package autoonline.desencrypter;
//CIPHER / GENERATORS
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import java.security.spec.KeySpec;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEParameterSpec;

// EXCEPTIONS
import javax.crypto.IllegalBlockSizeException;

import java.io.UnsupportedEncodingException;

public class DesEncrypter {
    Cipher ecipher;
    Cipher dcipher;

    // 8-byte Salt
    byte[] salt = {
        (byte)0xA9, (byte)0x9B, (byte)0xC8, (byte)0x32,
        (byte)0x56, (byte)0x35, (byte)0xE3, (byte)0x03
    };

    // Iteration count
    int iterationCount = 19;

    String passPhrase="Esta_chave_pode_ter_qualquer_valor_desde_letras_maiusculas_minusculas_numeros_ou_underscore";
    
    public DesEncrypter() {
        try {
        	// Create the key
            KeySpec keySpec = new PBEKeySpec(passPhrase.toCharArray(), salt, iterationCount);
            SecretKey key = SecretKeyFactory.getInstance(
                "PBEWithMD5AndDES").generateSecret(keySpec);
            ecipher = Cipher.getInstance(key.getAlgorithm());
            dcipher = Cipher.getInstance(key.getAlgorithm());

            // Prepare the parameter to the ciphers
            AlgorithmParameterSpec paramSpec = new PBEParameterSpec(salt, iterationCount);

            // Create the ciphers
            ecipher.init(Cipher.ENCRYPT_MODE, key, paramSpec);
            dcipher.init(Cipher.DECRYPT_MODE, key, paramSpec);
        } catch (java.security.InvalidAlgorithmParameterException e) {
        } catch (java.security.spec.InvalidKeySpecException e) {
        } catch (javax.crypto.NoSuchPaddingException e) {
        } catch (java.security.NoSuchAlgorithmException e) {
        } catch (java.security.InvalidKeyException e) {
        }
    }

    public String encrypt(String str) {
        try {
            // Encode the string into bytes using utf-8
            byte[] utf8 = str.getBytes("UTF8");

            // Encrypt
            byte[] enc = ecipher.doFinal(utf8);

            // Encode bytes to base64 to get a string
            return new sun.misc.BASE64Encoder().encode(enc);
        } catch (javax.crypto.BadPaddingException e) {
        } catch (IllegalBlockSizeException e) {
        } catch (UnsupportedEncodingException e) {
        }
        return null;
    }

    public String decrypt(String str) {
        try {
            // Decode base64 to get bytes
            byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(str);

            // Decrypt
            byte[] utf8 = dcipher.doFinal(dec);

            // Decode using utf-8
            return new String(utf8, "UTF8");
        } catch (javax.crypto.BadPaddingException e) {
        } catch (IllegalBlockSizeException e) {
        } catch (UnsupportedEncodingException e) {
        } catch (java.io.IOException e) {
        }
        return null;
    }
    
    
    public static void main(String[] args) {
		
    	//if(args.length != 2) {
    		System.out.print("java autoonline.desencrypter.DesEncrypter [option] [password]");
    		System.out.print("\nonde [option]:");
    		System.out.print("\n\t-e -> encriptar");
    		System.out.print("\n\t-d -> desencriptar");
    		System.out.print("\ne [password] a passsword a encriptar/desencriptar, consoante a option especificada");
    		
    	//	System.exit(-1);
    	//}
    	
    	//String opcao = args[0];
    	//String pass = args[1];/APFyPkpp462GSkcv8HleQ==
    	
    	String opcao = "-d";
//    	String pass = "yjCWa06uqicSfgRrtzoNbg==";
        String pass = "Gmdaff8/y77dwKG7303CGQ==";
    	
    	DesEncrypter des = new DesEncrypter();
    	
    	if(opcao.equalsIgnoreCase("-e")) {
    		System.out.println("Password encriptada: " + des.encrypt(pass));
    	} else if(opcao.equalsIgnoreCase("-d")) {
    		System.out.println("Password desencriptada: " + des.decrypt(pass));
    	} else {
    		System.out.print("java autoonline.desencrypter.DesEncrypter [option] [password]");
    		System.out.print("\nonde [option]:");
    		System.out.print("\n\t-e -> encriptar");
    		System.out.print("\n\t-d -> desencriptar");
    		System.out.print("\ne [password] é a passsword a encriptar/desencriptar, consoante a option especificada");
    		
    		System.exit(-1);
    	}
 
	}
}