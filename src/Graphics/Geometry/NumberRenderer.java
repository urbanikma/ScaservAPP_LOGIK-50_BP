package Graphics.Geometry;

import Graphics.Shared.V_RAM;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import javax.imageio.ImageIO;

public class NumberRenderer {

    // Rozměry jedné číslice
    private static final int DIGIT_WIDTH = 5;
    private static final int DIGIT_HEIGHT = 7;

    // Mezera mezi číslicemi
    private static final int SPACING = 1;

    // Mapa číslic 0-9
    private HashMap<Integer, V_RAM> digits = new HashMap<>();

    public NumberRenderer(String imagePath) throws IOException {

        // Načtení PNG
        BufferedImage image = ImageIO.read(new File(imagePath));

        if (image == null) {
            throw new IOException("Nepodařilo se načíst PNG.");
        }

        // Kontrola rozměrů sprite sheetu
        if (image.getWidth() != DIGIT_WIDTH * 5 ||
                image.getHeight() != DIGIT_HEIGHT * 2) {

            throw new IOException("Nesprávné rozměry sprite sheetu.");
        }

        // Rozdělení PNG na jednotlivé číslice
        for (int i = 0; i < 10; i++) {

            // Výpočet pozice číslice v PNG
            int x = (i % 5) * DIGIT_WIDTH;
            int y = (i / 5) * DIGIT_HEIGHT;

            // Vyříznutí číslice
            BufferedImage digitImage = image.getSubimage(
                    x,
                    y,
                    DIGIT_WIDTH,
                    DIGIT_HEIGHT
            );

            // Uložení číslice do VRAM a HashMap
            digits.put(i, new V_RAM(digitImage));
        }
    }

    // Vrátí V_RAM obsahující vykreslené číslo
    public V_RAM render(int number) {

        if (number < 0) {
            throw new IllegalArgumentException(
                    "Záporná čísla nejsou podporována."
            );
        }

        String value = String.valueOf(number);

        // Výpočet rozměrů výsledného obrázku
        int width = value.length() * DIGIT_WIDTH
                + (value.length() - 1) * SPACING;

        V_RAM result = new V_RAM(width, DIGIT_HEIGHT);

        int offsetX = 0;

        // Postupné vykreslení jednotlivých číslic
        for (int i = 0; i < value.length(); i++) {

            int digit = Character.getNumericValue(value.charAt(i));

            V_RAM digitVRAM = digits.get(digit);

            // Překopírování pixelů číslice
            for (int y = 0; y < DIGIT_HEIGHT; y++) {

                for (int x = 0; x < DIGIT_WIDTH; x++) {

                    int pixel = digitVRAM.getPixel(x, y);

                    // Kontrola průhlednosti pixelu PNG
                    int alpha = (pixel >>> 24) & 0xFF;

                    if (alpha > 0) {

                        int red   = (pixel >> 16) & 0xFF;
                        int green = (pixel >> 8) & 0xFF;
                        int blue  = pixel & 0xFF;

                        result.setPixel(
                                offsetX + x,
                                y,
                                red,
                                green,
                                blue
                        );
                    }
                }
            }

            // Posun na další číslici
            offsetX += DIGIT_WIDTH + SPACING;
        }

        return result;
    }

    // Zpřístupnění uložené číslice
    public V_RAM getDigit(int digit) {
        return digits.get(digit);
    }
}