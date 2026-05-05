package util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class DatosHash {
	
	
	public static byte[] generarHash(String input) {
        try {
            // Cambiamos "MD5" por "SHA-256"
            MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
            
            // Es mejor especificar StandardCharsets.UTF_8 para evitar problemas con tildes o eñes
            return sha256.digest(input.getBytes(StandardCharsets.UTF_8));

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error: El algoritmo SHA-256 no está disponible", e);
        }
    }
	

	

	public static byte[] HashContraseña(String contraseña) {
		return generarHash(contraseña);
    }

	public static byte[] HashCVV(String CVV) {
		return generarHash(CVV);
	}

}
