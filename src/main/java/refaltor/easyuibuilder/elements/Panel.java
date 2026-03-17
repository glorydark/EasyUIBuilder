package refaltor.easyuibuilder.elements;

import com.google.gson.JsonArray;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Panel extends Element {

    private boolean visible = true;
    private boolean enabled = true;
    private int layer = 0;
    private float alpha = 1.0f;
    private boolean propagateAlpha = false;
    private boolean clipsChildren = false;
    private boolean allowClipping = true;
    private int[] clipOffset = {0, 0};
    private String clipStateChangeEvent = "";
    private boolean enableScissorTest = false;
    private boolean selected = false;
    private boolean useChildAnchors = false;
    private boolean disableAnimFastForward = false;
    private String animationResetName = "";
    private Object[] anims = {};
    private Object[] variables = {};

    public Panel(String name) {
        super(name, null);
    }

    public static Panel create(String name) {
        return new Panel(name);
    }

    @Override
    public Map<String, Object> asMap() {
        Map<String, Object> element = new HashMap<>();
        String name = getExtend() != null ? getName() + "@" + getExtend() : getName();

        Map<String, Object> panelObj = new HashMap<>();
        panelObj.put("type", "panel");
        panelObj.put("visible", visible);
        panelObj.put("enabled", enabled);
        panelObj.put("layer", layer);
        panelObj.put("alpha", alpha);
        panelObj.put("propagate_alpha", propagateAlpha);
        panelObj.put("clips_children", clipsChildren);
        panelObj.put("allow_clipping", allowClipping);

        List<Integer> clipOffsetList = new ArrayList<>();
        for (int i : clipOffset) clipOffsetList.add(i);
        panelObj.put("clip_offset", clipOffsetList);

        panelObj.put("clip_state_change_event", clipStateChangeEvent);
        panelObj.put("enable_scissor_test", enableScissorTest);
        panelObj.put("selected", selected);
        panelObj.put("use_child_anchors", useChildAnchors);

        List<Object> animsList = new ArrayList<>(List.of(anims));
        panelObj.put("anims", animsList);

        panelObj.put("disable_anim_fast_forward", disableAnimFastForward);
        panelObj.put("animation_reset_name", animationResetName);

        List<Object> variablesList = new ArrayList<>(List.of(variables));
        panelObj.put("variables", variablesList);

        // properties_extra
        panelObj.putAll(getProperties());

        // controls
        List<Element> controls = getControls();
        if (!controls.isEmpty()) {
            List<Map<String, Object>> controlsList = new ArrayList<>();
            for (Element c : controls) {
                controlsList.add(c.asMap());
            }
            panelObj.put("controls", controlsList);
        }

        element.put(name, panelObj);
        return element;
    }

    private JsonArray arrayToJsonArray(Object[] arr) {
        JsonArray jsonArray = new JsonArray();
        for (Object o : arr) jsonArray.add(o.toString());
        return jsonArray;
    }

    private JsonArray arrayToJsonArray(int[] arr) {
        JsonArray jsonArray = new JsonArray();
        for (int i : arr) jsonArray.add(i);
        return jsonArray;
    }

    public Panel setVisible(boolean visible) {
        this.visible = visible;
        return this;
    }

    public Panel setEnabled(boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public Panel setLayer(int layer) {
        this.layer = layer;
        return this;
    }

    public Panel setAlpha(float alpha) {
        this.alpha = alpha;
        return this;
    }

    public Panel setPropagateAlpha(boolean propagateAlpha) {
        this.propagateAlpha = propagateAlpha;
        return this;
    }

    public Panel setClipsChildren(boolean clipsChildren) {
        this.clipsChildren = clipsChildren;
        return this;
    }

    public Panel setAllowClipping(boolean allowClipping) {
        this.allowClipping = allowClipping;
        return this;
    }

    public Panel setClipOffset(int[] clipOffset) {
        this.clipOffset = clipOffset;
        return this;
    }

    public Panel setClipStateChangeEvent(String clipStateChangeEvent) {
        this.clipStateChangeEvent = clipStateChangeEvent;
        return this;
    }

    public Panel setEnableScissorTest(boolean enableScissorTest) {
        this.enableScissorTest = enableScissorTest;
        return this;
    }

    public Panel setSelected(boolean selected) {
        this.selected = selected;
        return this;
    }

    public Panel setUseChildAnchors(boolean useChildAnchors) {
        this.useChildAnchors = useChildAnchors;
        return this;
    }

    public Panel setDisableAnimFastForward(boolean disableAnimFastForward) {
        this.disableAnimFastForward = disableAnimFastForward;
        return this;
    }

    public Panel setAnimationResetName(String animationResetName) {
        this.animationResetName = animationResetName;
        return this;
    }

    public Panel setAnims(Object[] anims) {
        this.anims = anims;
        return this;
    }

    public Panel setVariables(Object[] variables) {
        this.variables = variables;
        return this;
    }

    // Getter 返回 Panel 链式调用
    public Panel getVisible(boolean visible) {
        this.visible = visible;
        return this;
    }

    public Panel getEnabled(boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public Panel getLayer(int layer) {
        this.layer = layer;
        return this;
    }

    public Panel getAlpha(float alpha) {
        this.alpha = alpha;
        return this;
    }

    public Panel getPropagateAlpha(boolean propagateAlpha) {
        this.propagateAlpha = propagateAlpha;
        return this;
    }

    public Panel getClipsChildren(boolean clipsChildren) {
        this.clipsChildren = clipsChildren;
        return this;
    }

    public Panel getAllowClipping(boolean allowClipping) {
        this.allowClipping = allowClipping;
        return this;
    }

    public Panel getClipOffset(int[] clipOffset) {
        this.clipOffset = clipOffset;
        return this;
    }

    public Panel getClipStateChangeEvent(String clipStateChangeEvent) {
        this.clipStateChangeEvent = clipStateChangeEvent;
        return this;
    }

    public Panel getEnableScissorTest(boolean enableScissorTest) {
        this.enableScissorTest = enableScissorTest;
        return this;
    }

    public Panel getSelected(boolean selected) {
        this.selected = selected;
        return this;
    }

    public Panel getUseChildAnchors(boolean useChildAnchors) {
        this.useChildAnchors = useChildAnchors;
        return this;
    }

    public Panel getDisableAnimFastForward(boolean disableAnimFastForward) {
        this.disableAnimFastForward = disableAnimFastForward;
        return this;
    }

    public Panel getAnimationResetName(String animationResetName) {
        this.animationResetName = animationResetName;
        return this;
    }

    public Panel getAnims(Object[] anims) {
        this.anims = anims;
        return this;
    }

    public Panel getVariables(Object[] variables) {
        this.variables = variables;
        return this;
    }

    // override
    public Panel setOffset(float x, float y) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(y);
        properties.put("offset", arr);
        return this;
    }

    public Panel setSizePercentage(int xPercent, int yPercent) {
        properties.put("size", new String[]{xPercent + "%", yPercent + "%"});
        return this;
    }

    public Panel setSizePixel(int xPixel, int yPixel) {
        properties.put("size", new String[]{xPixel + "px", yPixel + "px"});
        return this;
    }

    public Panel setCustomSize(String[] size) {
        properties.put("size", size);
        return this;
    }

    public Panel setAnchorFrom(String anchorFrom) {
        properties.put("anchor_from", anchorFrom);
        return this;
    }

    public Panel setAnchorTo(String anchorTo) {
        properties.put("anchor_to", anchorTo);
        return this;
    }

    public Panel setSize(int x, int z) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(z);
        properties.put("size", arr);
        return this;
    }

    public Panel addChild(Element element) {
        controls.add(element);
        return this;
    }

    public Panel addChildren(List<Element> elements) {
        controls.addAll(elements);
        return this;
    }
}