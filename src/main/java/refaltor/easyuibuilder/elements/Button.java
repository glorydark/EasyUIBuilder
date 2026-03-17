package refaltor.easyuibuilder.elements;

import refaltor.easyuibuilder.builder.Root;
import com.google.gson.JsonArray;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @author glorydark
 */
public class Button extends Element {
    private String buttonText = "";
    private String defaultButtonTexture = "";
    private String hoverButtonTexture = "";
    private String pressedButtonTexture = "";
    private String lockedButtonTexture = "";
    private String titleConditionVisible = "";

    public Button(String name, Root root) {
        super(name, root.getNamespace() + ".template_button_easy_ui_builder_stack_panel");
    }

    public static Button create(String name, Root root) {
        return new Button(name, root);
    }

    public Button setButtonText(String text) {
        this.buttonText = text;
        return this;
    }

    public Button setDefaultButtonTexture(String texture) {
        this.defaultButtonTexture = texture;
        return this;
    }

    public Button setHoverButtonTexture(String texture) {
        this.hoverButtonTexture = texture;
        return this;
    }

    public Button setPressedButtonTexture(String texture) {
        this.pressedButtonTexture = texture;
        return this;
    }

    public Button setLockedButtonTexture(String texture) {
        this.lockedButtonTexture = texture;
        return this;
    }

    public Button setVisibleIfTitle(String text) {
        this.titleConditionVisible = text;
        return this;
    }

    @Override
    public Map<String, Object> asMap() {
        Map<String, Object> element = new LinkedHashMap<>();
        String name = getExtend() != null ? getName() + "@" + getExtend() : getName();

        element.put("$pressed_button_name", "button.form_button_click");
        element.put("$button_text", buttonText);
        element.put("$button_text_binding_type", "collection");
        element.put("$button_state_panel|default", "common_buttons.new_ui_button_panel");
        element.put("$button_text_grid_collection_name", "form_buttons");
        element.put("$default_button_texture", defaultButtonTexture);
        element.put("$hover_button_texture", hoverButtonTexture);
        element.put("$pressed_button_texture", pressedButtonTexture);
        element.put("$locked_button_texture", lockedButtonTexture);
        element.put("$focus_enabled", false);
        element.put("$focus_wrap_enabled", false);
        element.put("$condition", "(#form_button_text = '" + titleConditionVisible + "')");

        // properties_extra
        getProperties().forEach((k, v) -> {
            if ("size".equals(k)) {
                element.put("$size", v); // 这里可以做类型转换或包装成 List/Map，根据 toJsonElement 实现
            } else {
                element.put(k, v);
            }
        });

        // controls
        if (!getControls().isEmpty()) {
            List<Map<String, Object>> controlsList = new ArrayList<>();
            for (Element c : getControls()) {
                controlsList.add(c.asMap());
            }
            element.put("controls", controlsList);
        }

        Map<String, Object> wrapped = new LinkedHashMap<>();
        wrapped.put(name, element);

        return wrapped;
    }

    // override
    public Button setOffset(float x, float y) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(y);
        properties.put("offset", arr);
        return this;
    }

    public Button setLayer(int layer) {
        properties.put("layer", layer);
        return this;
    }

    public Button setAlpha(float alpha) {
        properties.put("alpha", alpha);
        return this;
    }

    public Button setSizePercentage(int xPercent, int yPercent) {
        properties.put("size", new String[]{xPercent + "%", yPercent + "%"});
        return this;
    }

    public Button setSizePixel(int xPixel, int yPixel) {
        properties.put("size", new String[]{xPixel + "px", yPixel + "px"});
        return this;
    }

    public Button setCustomSize(String[] size) {
        properties.put("size", size);
        return this;
    }

    public Button setAnchorFrom(String anchorFrom) {
        properties.put("anchor_from", anchorFrom);
        return this;
    }

    public Button setAnchorTo(String anchorTo) {
        properties.put("anchor_to", anchorTo);
        return this;
    }

    public Button setSize(int x, int z) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(z);
        properties.put("size", arr);
        return this;
    }

    public Button addChild(Element element) {
        controls.add(element);
        return this;
    }

    public Button addChildren(List<Element> elements) {
        controls.addAll(elements);
        return this;
    }
}