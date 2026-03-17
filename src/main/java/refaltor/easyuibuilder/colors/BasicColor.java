package refaltor.easyuibuilder.colors;

import java.util.Random;

public class BasicColor {
    private static final Random RANDOM = new Random();

    public static final float[] DEFAULT = {1.0f, 1.0f, 1.0f};

    public static float[] black() {
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    public static float[] white() {
        return new float[]{1.0f, 1.0f, 1.0f};
    }

    public static float[] red() {
        return new float[]{1.0f, 0.0f, 0.0f};
    }

    public static float[] green() {
        return new float[]{0.0f, 1.0f, 0.0f};
    }

    public static float[] blue() {
        return new float[]{0.0f, 0.0f, 1.0f};
    }

    public static float[] yellow() {
        return new float[]{1.0f, 1.0f, 0.0f};
    }

    public static float[] cyan() {
        return new float[]{0.0f, 1.0f, 1.0f};
    }

    public static float[] magenta() {
        return new float[]{1.0f, 0.0f, 1.0f};
    }

    public static float[] rgb(float r, float g, float b) {
        return new float[]{r, g, b};
    }

    public static float[] randomColor() {
        return new float[]{
                RANDOM.nextFloat(),
                RANDOM.nextFloat(),
                RANDOM.nextFloat()
        };
    }

    public static float[] randomShadeOfGray() {
        float shade = RANDOM.nextFloat();
        return new float[]{shade, shade, shade};
    }

    public static float[] randomPastelColor() {
        float red = (RANDOM.nextInt(106) + 150) / 255.0f;   // 150~255
        float green = (RANDOM.nextInt(106) + 150) / 255.0f;
        float blue = (RANDOM.nextInt(106) + 150) / 255.0f;
        return new float[]{red, green, blue};
    }

    public static float[] complementaryColor(float[] color) {
        return new float[]{1.0f - color[0], 1.0f - color[1], 1.0f - color[2]};
    }
}