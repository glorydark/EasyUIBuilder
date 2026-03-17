package refaltor.easyuibuilder.elements;

import com.google.gson.JsonArray;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author glorydark
 */
public class Label extends Element {

    public static final String FONT_SMALL = "small";
    public static final String FONT_NORMAL = "normal";
    public static final String FONT_LARGE = "large";
    public static final String FONT_EXTRA_LARGE = "extra_large";

    public static final String TYPE_DEFAULT = "default";
    public static final String TYPE_RUNE = "rune";
    public static final String TYPE_UNICODE = "unicode";
    public static final String TYPE_SMOOTH = "smooth";
    public static final String TYPE_MINECRAFT_TEN = "MinecraftTen";

    private String text;
    private String fontSize;
    private float fontScaleFactor;
    private boolean shadow;
    private float[] color;
    private String fontType;

    public Label(String name, String text) {
        super(name, null);
        this.text = text;
        this.fontSize = FONT_NORMAL;
        this.fontScaleFactor = 1.0f;
        this.shadow = false;
        this.color = new float[]{1.0f, 1.0f, 1.0f}; // 默认白色
        this.fontType = TYPE_DEFAULT;
    }

    public static Label create(String name, String text) {
        return new Label(name, text);
    }

    public Label setText(String text) { this.text = text; return this; }
    public Label setFontSize(String fontSize) { this.fontSize = fontSize; return this; }
    public Label setFontScaleFactor(float factor) { this.fontScaleFactor = factor; return this; }
    public Label setShadow(boolean shadow) { this.shadow = shadow; return this; }
    public Label setColor(float[] color) { this.color = color; return this; }
    public Label setFontType(String fontType) { this.fontType = fontType; return this; }

    @Override
    public Map<String, Object> asMap() {
        Map<String, Object> element = new HashMap<>();
        String name = getExtend() != null ? getName() + "@" + getExtend() : getName();
        Map<String, Object> labelObj = new HashMap<>();
        labelObj.put("type", "label");
        labelObj.put("text", text);
        labelObj.put("font_size", fontSize);
        labelObj.put("font_type", fontType);
        labelObj.put("font_scale_factor", fontScaleFactor);
        labelObj.put("shadow", shadow);

        // color array
        List<Float> colorList = new ArrayList<>();
        for (float c : color) colorList.add(c);
        labelObj.put("color", colorList);

        // properties_extra
        labelObj.putAll(getProperties());

        // controls
        if (!getControls().isEmpty()) {
            List<Map<String, Object>> controlsList = new ArrayList<>();
            for (Element c : getControls()) {
                controlsList.add(c.asMap());
            }
            labelObj.put("controls", controlsList);
        }

        element.put(name, labelObj);
        return element;
    }

    // override
    public Label setOffset(float x, float y) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(y);
        properties.put("offset", arr);
        return this;
    }

    public Label setLayer(int layer) {
        properties.put("layer", layer);
        return this;
    }

    public Label setAlpha(float alpha) {
        properties.put("alpha", alpha);
        return this;
    }

    public Label setSizePercentage(int xPercent, int yPercent) {
        properties.put("size", new String[]{xPercent + "%", yPercent + "%"});
        return this;
    }

    public Label setSizePixel(int xPixel, int yPixel) {
        properties.put("size", new String[]{xPixel + "px", yPixel + "px"});
        return this;
    }

    public Label setCustomSize(String[] size) {
        properties.put("size", size);
        return this;
    }

    public Label setAnchorFrom(String anchorFrom) {
        properties.put("anchor_from", anchorFrom);
        return this;
    }

    public Label setAnchorTo(String anchorTo) {
        properties.put("anchor_to", anchorTo);
        return this;
    }

    public Label setSize(int x, int z) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(z);
        properties.put("size", arr);
        return this;
    }

    public Label addChild(Element element) {
        controls.add(element);
        return this;
    }

    public Label addChildren(List<Element> elements) {
        controls.addAll(elements);
        return this;
    }
}