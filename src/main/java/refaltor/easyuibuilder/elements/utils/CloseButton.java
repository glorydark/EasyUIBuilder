package refaltor.easyuibuilder.elements.utils;

/**
 * @author glorydark
 */

import refaltor.easyuibuilder.elements.Element;
import com.google.gson.JsonArray;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CloseButton extends Element {

    private String defaultTextureButton = "";
    private String hoverTextureButton = "";
    private String pressedTextureButton = "";

    public CloseButton(String name) {
        super(name, "common_dialogs.common_close_button_holder");
    }

    public static CloseButton create(String name) {
        return new CloseButton(name);
    }

    // 链式 setter
    public CloseButton setDefaultTextureButton(String defaultTextureButton) {
        this.defaultTextureButton = defaultTextureButton;
        return this;
    }

    public CloseButton setHoverTextureButton(String hoverTextureButton) {
        this.hoverTextureButton = hoverTextureButton;
        return this;
    }

    public CloseButton setPressedTextureButton(String pressedTextureButton) {
        this.pressedTextureButton = pressedTextureButton;
        return this;
    }

    public String getDefaultTextureButton() {
        return defaultTextureButton;
    }

    public String getHoverTextureButton() {
        return hoverTextureButton;
    }

    public String getPressedTextureButton() {
        return pressedTextureButton;
    }

    /**
     * 转成 JSON 对象，类似 PHP 的 jsonSerialize
     */
    public Map<String, Object> asMap() {
        Map<String, Object> element = new HashMap<>();

        // 拼接完整名称
        String name = (getExtend() != null) ? getName() + "@" + getExtend() : getName();

        // 默认/hover/pressed 状态
        Map<String, Object> defaultState = new HashMap<>();
        defaultState.put("$close_button_texture", defaultTextureButton);
        element.put(name + "/default@common.close_button_panel", defaultState);

        Map<String, Object> hoverState = new HashMap<>();
        hoverState.put("$close_button_texture", hoverTextureButton);
        element.put(name + "/hover@common.close_button_panel", hoverState);

        Map<String, Object> pressedState = new HashMap<>();
        pressedState.put("$close_button_texture", pressedTextureButton);
        element.put(name + "/pressed@common.close_button_panel", pressedState);

        // properties_extra
        element.putAll(getProperties());

        // controls
        List<Element> controls = getControls();
        if (!controls.isEmpty()) {
            List<Map<String, Object>> controlsList = new ArrayList<>();
            for (Element control : controls) {
                controlsList.add(control.asMap());
            }
            element.put("controls", controlsList);
        }

        return element;
    }

    // override
    public CloseButton setOffset(float x, float y) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(y);
        properties.put("offset", arr);
        return this;
    }

    public CloseButton setLayer(int layer) {
        properties.put("layer", layer);
        return this;
    }

    public CloseButton setAlpha(float alpha) {
        properties.put("alpha", alpha);
        return this;
    }

    public CloseButton setSizePercentage(int xPercent, int yPercent) {
        properties.put("size", new String[]{xPercent + "%", yPercent + "%"});
        return this;
    }

    public CloseButton setSizePixel(int xPixel, int yPixel) {
        properties.put("size", new String[]{xPixel + "px", yPixel + "px"});
        return this;
    }

    public CloseButton setCustomSize(String[] size) {
        properties.put("size", size);
        return this;
    }

    public CloseButton setAnchorFrom(String anchorFrom) {
        properties.put("anchor_from", anchorFrom);
        return this;
    }

    public CloseButton setAnchorTo(String anchorTo) {
        properties.put("anchor_to", anchorTo);
        return this;
    }

    public CloseButton setSize(int x, int z) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(z);
        properties.put("size", arr);
        return this;
    }

    public CloseButton addChild(Element element) {
        controls.add(element);
        return this;
    }

    public CloseButton addChildren(List<Element> elements) {
        controls.addAll(elements);
        return this;
    }
}