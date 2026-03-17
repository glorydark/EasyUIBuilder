package refaltor.easyuibuilder.elements.utils;

import refaltor.easyuibuilder.elements.Element;
import com.google.gson.JsonArray;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PlayerRender extends Element {

    public PlayerRender(String name) {
        super(name, "start.skin_viewer_panel");
    }

    public static PlayerRender create(String name) {
        return new PlayerRender(name);
    }

    @Override
    public Map<String, Object> asMap() {
        Map<String, Object> dataParent = super.asMap();
        String name = getExtend() != null ? getName() + "@" + getExtend() : getName();

        Map<String, Object> element = new HashMap<>();

        // 复制 properties_extra 和其他父级属性
        Object parentObj = dataParent.get(name);
        if (parentObj instanceof Map<?, ?>) {
            Map<?, ?> parentProps = (Map<?, ?>) parentObj;
            for (Map.Entry<?, ?> entry : parentProps.entrySet()) {
                element.put(entry.getKey().toString(), entry.getValue());
            }
        }

        // controls 直接复制
        List<Element> controls = getControls();
        if (controls != null && !controls.isEmpty()) {
            List<Map<String, Object>> controlsList = new ArrayList<>();
            for (Element c : controls) {
                controlsList.add(c.asMap());
            }
            element.put("controls", controlsList);
        }

        Map<String, Object> result = new HashMap<>();
        result.put(name, element);
        return result;
    }

    // override
    public PlayerRender setOffset(float x, float y) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(y);
        properties.put("offset", arr);
        return this;
    }

    public PlayerRender setLayer(int layer) {
        properties.put("layer", layer);
        return this;
    }

    public PlayerRender setAlpha(float alpha) {
        properties.put("alpha", alpha);
        return this;
    }

    public PlayerRender setSizePercentage(int xPercent, int yPercent) {
        properties.put("size", new String[]{xPercent + "%", yPercent + "%"});
        return this;
    }

    public PlayerRender setSizePixel(int xPixel, int yPixel) {
        properties.put("size", new String[]{xPixel + "px", yPixel + "px"});
        return this;
    }

    public PlayerRender setCustomSize(String[] size) {
        properties.put("size", size);
        return this;
    }

    public PlayerRender setAnchorFrom(String anchorFrom) {
        properties.put("anchor_from", anchorFrom);
        return this;
    }

    public PlayerRender setAnchorTo(String anchorTo) {
        properties.put("anchor_to", anchorTo);
        return this;
    }

    public PlayerRender setSize(int x, int z) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(z);
        properties.put("size", arr);
        return this;
    }

    public PlayerRender addChild(Element element) {
        controls.add(element);
        return this;
    }

    public PlayerRender addChildren(List<Element> elements) {
        controls.addAll(elements);
        return this;
    }
}