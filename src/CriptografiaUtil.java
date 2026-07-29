import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

public class CriptografiaUtil {

    private static final int SALT_LENGTH = 16;

    private CriptografiaUtil() {
    }

    public static String hashSenha(String senha) {
        byte[] salt = gerarSalt();
        String hash = aplicarHash(senha, salt);
        return bytesParaHex(salt) + ":" + hash;
    }

    public static boolean verificarSenha(String senha, String senhaArmazenada) {
        if (senha == null || senhaArmazenada == null || !senhaArmazenada.contains(":")) {
            return false;
        }

        String[] partes = senhaArmazenada.split(":", 2);
        byte[] salt = hexParaBytes(partes[0]);
        String hashEsperado = partes[1];
        String hashInformado = aplicarHash(senha, salt);

        return hashEsperado.equals(hashInformado);
    }

    private static byte[] gerarSalt() {
        byte[] salt = new byte[SALT_LENGTH];
        new SecureRandom().nextBytes(salt);
        return salt;
    }

    private static String aplicarHash(String senha, byte[] salt) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            digest.update(salt);
            byte[] hash = digest.digest(senha.getBytes());
            return bytesParaHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Algoritmo SHA-256 não disponível.", e);
        }
    }

    private static String bytesParaHex(byte[] bytes) {
        StringBuilder hex = new StringBuilder();
        for (byte b : bytes) {
            hex.append(String.format("%02x", b));
        }
        return hex.toString();
    }

    private static byte[] hexParaBytes(String hex) {
        int length = hex.length();
        byte[] bytes = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bytes[i / 2] = (byte) Integer.parseInt(hex.substring(i, i + 2), 16);
        }
        return bytes;
    }
}
