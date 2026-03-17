package refaltor.easyuibuilder.elements;

import refaltor.easyuibuilder.builder.Root;

import com.google.gson.JsonArray;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Element {
    protected Map<String, Object> properties = new HashMap<>();
    protected List<Element> controls = new ArrayList<>();

    private String name;
    private String extend;

    // 常用锚点
    public static final String ANCHOR_TOP_LEFT = "top_left";
    public static final String ANCHOR_TOP_MIDDLE = "top_middle";
    public static final String ANCHOR_TOP_RIGHT = "top_right";
    public static final String ANCHOR_LEFT_MIDDLE = "left_middle";
    public static final String ANCHOR_CENTER = "center";
    public static final String ANCHOR_RIGHT_MIDDLE = "right_middle";
    public static final String ANCHOR_BOTTOM_LEFT = "bottom_left";
    public static final String ANCHOR_BOTTOM_MIDDLE = "bottom_middle";
    public static final String ANCHOR_BOTTOM_RIGHT = "bottom_right";

    public Element(String name, String extend) {
        this.name = name;
        this.extend = extend;
    }

    // ---------------- 链式方法 ----------------

    public Element setOffset(float x, float y) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(y);
        properties.put("offset", arr);
        return this;
    }

    public Element setLayer(int layer) {
        properties.put("layer", layer);
        return this;
    }

    public Element setAlpha(float alpha) {
        properties.put("alpha", alpha);
        return this;
    }

    public Element setSizePercentage(int xPercent, int yPercent) {
        properties.put("size", new String[]{xPercent + "%", yPercent + "%"});
        return this;
    }

    public Element setSizePixel(int xPixel, int yPixel) {
        properties.put("size", new String[]{xPixel + "px", yPixel + "px"});
        return this;
    }

    public Element setCustomSize(String[] size) {
        properties.put("size", size);
        return this;
    }

    public Element setAnchorFrom(String anchorFrom) {
        properties.put("anchor_from", anchorFrom);
        return this;
    }

    public Element setAnchorTo(String anchorTo) {
        properties.put("anchor_to", anchorTo);
        return this;
    }

    public Element setSize(int x, int z) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(z);
        properties.put("size", arr);
        return this;
    }

    public Element addChild(Element element) {
        controls.add(element);
        return this;
    }

    public Element addChildren(List<Element> elements) {
        controls.addAll(elements);
        return this;
    }

    // ---------------- Getters & Setters ----------------

    public Map<String, Object> getProperties() {
        return properties;
    }

    public List<Element> getControls() {
        return controls;
    }

    public String getName() {
        return name;
    }

    public String getExtend() {
        return extend;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setExtend(String extend) {
        this.extend = extend;
    }

    // ---------------- Factory Button 示例 ----------------
    public Element enableFactoryButton(Root root) {
        // 按钮模板
        Map<String, Object> buttonTemplate = new HashMap<>();
        buttonTemplate.put("pressed_button_name", "button.form_button_click");
        buttonTemplate.put("$size|default", new String[]{"100%", "100%"});
        buttonTemplate.put("size", "$size");
        buttonTemplate.put("$condition|default", true);
        buttonTemplate.put("$button_text", "");
        buttonTemplate.put("button_text", "$button_text");
        buttonTemplate.put("button_text_binding_type", "collection");
        buttonTemplate.put("button_text_grid_collection_name", "form_buttons");
        buttonTemplate.put("button_text_max_size", new Object[]{"100%", 20});
        buttonTemplate.put("$border_visible", false);

        List<Map<String, Object>> bindings = new ArrayList<>();
        Map<String, Object> binding1 = new HashMap<>();
        binding1.put("binding_type", "collection_details");
        binding1.put("binding_collection_name", "form_buttons");
        bindings.add(binding1);

        Map<String, Object> binding2 = new HashMap<>();
        binding2.put("binding_name", "#form_button_text");
        binding2.put("binding_type", "collection");
        binding2.put("binding_collection_name", "form_buttons");
        bindings.add(binding2);

        Map<String, Object> binding3 = new HashMap<>();
        binding3.put("binding_type", "view");
        binding3.put("source_property_name", "$condition");
        binding3.put("target_property_name", "#visible");
        bindings.add(binding3);

        buttonTemplate.put("bindings", bindings);

        root.getElements().put(root.getNamespace() + ".template_button_easy_ui_builder", buttonTemplate);

        // StackPanel 工厂
        Map<String, Object> stackPanelFactory = new HashMap<>();
        stackPanelFactory.put("type", "stack_panel");
        stackPanelFactory.put("orientation", "horizontal");

        Map<String, String> factory = new HashMap<>();
        factory.put("name", "buttons");
        factory.put("control_name", root.getNamespace() + ".template_button_easy_ui_builder");
        stackPanelFactory.put("factory", factory);

        stackPanelFactory.put("collection_name", "form_buttons");

        List<Map<String, String>> stackBindings = new ArrayList<>();
        Map<String, String> stackBinding = new HashMap<>();
        stackBinding.put("binding_name", "#form_button_length");
        stackBinding.put("binding_name_override", "#collection_length");
        stackBindings.add(stackBinding);

        stackPanelFactory.put("bindings", stackBindings);

        root.getElements().put(root.getNamespace() + ".template_button_easy_ui_builder_stack_panel", stackPanelFactory);

        return this;
    }

    // ---------------- JSON 序列化 ----------------
    public Map<String, Object> asMap() {
        Map<String, Object> obj = new HashMap<>();

        // properties_extra
        obj.put("properties_extra", new HashMap<>(properties));

        // controls
        List<Map<String, Object>> controlsArray = new ArrayList<>();
        for (Element c : controls) {
            controlsArray.add(c.asMap());
        }
        obj.put("controls", controlsArray);

        return obj;
    }
}
