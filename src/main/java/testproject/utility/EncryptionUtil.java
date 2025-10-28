package testproject.utility;

import java.security.Key;
import java.security.spec.KeySpec;


import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;

import org.apache.commons.codec.binary.Base64;



public class EncryptionUtil {
	
	private static final String UNICODE_FORMAT = "UTF8";
    public static final String DESEDE_ENCRYPTION_SCHEME = "DESede";
    private KeySpec ks;
    private SecretKeyFactory skf;
    private Cipher cipher;
    byte[] arrayBytes;
   
    private String encryptionScheme;
    SecretKey key;
    
    public EncryptionUtil(String encryptionKey) throws Exception {
    	
    	encryptionScheme = DESEDE_ENCRYPTION_SCHEME;
        arrayBytes = encryptionKey.getBytes(UNICODE_FORMAT);
        ks = new DESedeKeySpec(arrayBytes);
        skf = SecretKeyFactory.getInstance(encryptionScheme);
        cipher = Cipher.getInstance(encryptionScheme);
        key = skf.generateSecret(ks);
    }


    public String decrypt(String encryptedString) {
        String decryptedText=null;
//        System.out.println("*** Encrypted String:" + encryptedString);
        try {
            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] encryptedText = Base64.decodeBase64(encryptedString);
            byte[] plainText = cipher.doFinal(encryptedText);
            decryptedText= new String(plainText);
//            System.out.println("*** decryptedText String:" + decryptedText);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return decryptedText;
    }

    public String encrypt(String unencryptedString) {
        String encryptedString = null;
        try {
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] plainText = unencryptedString.getBytes(UNICODE_FORMAT);
            byte[] encryptedText = cipher.doFinal(plainText);
            encryptedString = new String(Base64.encodeBase64(encryptedText));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return encryptedString;
    }

	    public static void main(String... args) throws Exception {
	    	EncryptionUtil td= new EncryptionUtil("TestKey");

	        String target="plaintext";
	        String encrypted=td.encrypt(target);
	        String decrypted=td.decrypt(encrypted);
 
	        System.out.println("Encrypted String:" + encrypted);

	       
	    }

}
