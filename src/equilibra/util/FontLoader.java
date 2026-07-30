package equilibra.util;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class FontLoader {

    private static final Logger LOGGER = Logger.getLogger(FontLoader.class.getName());

    private static Font outfitBold;
    private static Font soraRegular;
    private static Font soraLight;
    private static boolean inicializado;

    private FontLoader() {
    }

    public static synchronized void inicializar() {
        if (inicializado) {
            return;
        }

        outfitBold = carregarFonte("/equilibra/resources/fonts/Outfit-Bold.ttf", Font.BOLD);
        soraRegular = carregarFonte("/equilibra/resources/fonts/Sora-Regular.ttf", Font.PLAIN);
        soraLight = carregarFonte("/equilibra/resources/fonts/Sora-Light.ttf", Font.PLAIN);
        inicializado = true;
    }

    private static Font carregarFonte(String caminho, int estiloFallback) {
        try (InputStream stream = FontLoader.class.getResourceAsStream(caminho)) {
            if (stream == null) {
                LOGGER.log(Level.WARNING, "Fonte nao encontrada: {0}", caminho);
                return new Font(Font.SANS_SERIF, estiloFallback, 12);
            }

            Font fonte = Font.createFont(Font.TRUETYPE_FONT, stream);
            if (!GraphicsEnvironment.isHeadless()) {
                try {
                    GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(fonte);
                } catch (Throwable ex) {
                    LOGGER.log(Level.WARNING, "Falha ao registrar fonte: " + caminho, ex);
                }
            }
            return fonte;
        } catch (IOException | FontFormatException ex) {
            LOGGER.log(Level.WARNING, "Falha ao carregar fonte: " + caminho, ex);
            return new Font(Font.SANS_SERIF, estiloFallback, 12);
        }
    }

    public static Font getOutfitBold(float tamanho) {
        inicializar();
        return outfitBold.deriveFont(tamanho);
    }

    public static Font getSoraRegular(float tamanho) {
        inicializar();
        return soraRegular.deriveFont(tamanho);
    }

    public static Font getSoraLight(float tamanho) {
        inicializar();
        return soraLight.deriveFont(tamanho);
    }
}
