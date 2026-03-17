package refaltor.easyuibuilder.elements;

import com.google.gson.JsonArray;

import java.util.List;
import java.util.Map;

public class StackPanel extends Panel {

    private String orientation;

    public StackPanel(String name, String orientation) {
        super(name);
        this.orientation = orientation;
    }

    public static StackPanel create(String name) {
        return new StackPanel(name, "horizontal"); // 默认值
    }

    @Override
    public Map<String, Object> asMap() {
        // 先获取父类的 Map
        Map<String, Object> data = super.asMap();

        String name = getExtend() != null ? getName() + "@" + getExtend() : getName();

        // 获取 panel 对象
        @SuppressWarnings("unchecked")
        Map<String, Object> panelObj = (Map<String, Object>) data.get(name);

        panelObj.put("type", "stack_panel");
        panelObj.put("orientation", orientation);

        return data;
    }

    public String getOrientation() {
        return orientation;
    }

    public StackPanel setOrientation(String orientation) {
        this.orientation = orientation;
        return this;
    }

    // override
    public StackPanel setOffset(float x, float y) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(y);
        properties.put("offset", arr);
        return this;
    }

    public StackPanel setLayer(int layer) {
        properties.put("layer", layer);
        return this;
    }

    public StackPanel setAlpha(float alpha) {
        properties.put("alpha", alpha);
        return this;
    }

    public StackPanel setSizePercentage(int xPercent, int yPercent) {
        properties.put("size", new String[]{xPercent + "%", yPercent + "%"});
        return this;
    }

    public StackPanel setSizePixel(int xPixel, int yPixel) {
        properties.put("size", new String[]{xPixel + "px", yPixel + "px"});
        return this;
    }

    public StackPanel setCustomSize(String[] size) {
        properties.put("size", size);
        return this;
    }

    public StackPanel setAnchorFrom(String anchorFrom) {
        properties.put("anchor_from", anchorFrom);
        return this;
    }

    public StackPanel setAnchorTo(String anchorTo) {
        properties.put("anchor_to", anchorTo);
        return this;
    }

    public StackPanel setSize(int x, int z) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(z);
        properties.put("size", arr);
        return this;
    }

    public StackPanel addChild(Element element) {
        controls.add(element);
        return this;
    }

    public StackPanel addChildren(List<Element> elements) {
        controls.addAll(elements);
        return this;
    }
}