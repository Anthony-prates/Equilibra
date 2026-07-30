package equilibra.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public final class SenhaUtil {

    private static final String ALGORITMO = "SHA-256";
    private static final int TAMANHO_SALT = 16;
    private static final String SEPARADOR = ":";

    private SenhaUtil() {
    }

    public static String hash(String senha) {
        if (senha == null || senha.isEmpty()) {
            throw new IllegalArgumentException("Senha inválida.");
        }

        byte[] salt = gerarSalt();
        return codificarSalt(salt) + SEPARADOR + calcularHash(senha, salt);
    }

    public static boolean verificar(String senhaInformada, String senhaArmazenada) {
        if (senhaInformada == null || senhaArmazenada == null) {
            return false;
        }

        if (!senhaArmazenada.contains(SEPARADOR)) {
            return senhaInformada.equals(senhaArmazenada);
        }

        String[] partes = senhaArmazenada.split(SEPARADOR, 2);
        if (partes.length != 2) {
            return false;
        }

        byte[] salt = Base64.getDecoder().decode(partes[0]);
        String hashEsperado = calcularHash(senhaInformada, salt);
        return hashEsperado.equals(partes[1]);
    }

    private static byte[] gerarSalt() {
        byte[] salt = new byte[TAMANHO_SALT];
        new SecureRandom().nextBytes(salt);
        return salt;
    }

    private static String codificarSalt(byte[] salt) {
        return Base64.getEncoder().encodeToString(salt);
    }

    private static String calcularHash(String senha, byte[] salt) {
        try {
            MessageDigest digest = MessageDigest.getInstance(ALGORITMO);
            digest.update(salt);
            byte[] hash = digest.digest(senha.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException ex) {
            throw new RuntimeException("Algoritmo de hash indisponível.", ex);
        }
    }
}
