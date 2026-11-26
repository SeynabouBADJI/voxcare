package com.projet.voxcare.service;


import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class IpUtils {

    /**
     * Hache une adresse IP avec SHA-256.
     * Permet de stocker un identifiant unique sans conserver l'IP en clair (RGPD).
     */
    public static String hasherIP(String ip) {
        if (ip == null || ip.isEmpty()) {
            return null;
        }
        
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(ip.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            
            return hexString.toString();
            
        } catch (Exception e) {
            throw new RuntimeException("Erreur de hachage de l'IP", e);
        }
    }
}
