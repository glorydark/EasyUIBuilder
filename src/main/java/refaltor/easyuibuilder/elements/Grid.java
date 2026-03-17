package refaltor.easyuibuilder.elements;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;

import java.util.*;

public class Grid extends Element {

    private int[] gridDimensions = {0, 0};
    private int maximumGridItems;
    private String gridDimensionBinding = "";
    private String gridRescalingType = "none";
    private String gridFillDirection = "none";
    private String gridItemTemplate = "";
    private int precachedGridItemCount;

    public Grid(String name) {
        super(name, null);
    }

    public static Grid create(String name) {
        return new Grid(name);
    }

    public Grid setGridDimensions(int[] dimensions) { this.gridDimensions = dimensions; return this; }
    public Grid setMaximumGridItems(int maxItems) { this.maximumGridItems = maxItems; return this; }
    public Grid setGridDimensionBinding(String binding) { this.gridDimensionBinding = binding; return this; }
    public Grid setGridRescalingType(String type) { this.gridRescalingType = type; return this; }
    public Grid setGridFillDirection(String direction) { this.gridFillDirection = direction; return this; }
    public Grid setGridItemTemplate(String template) { this.gridItemTemplate = template; return this; }
    public Grid setPrecachedGridItemCount(int count) { this.precachedGridItemCount = count; return this; }

    @Override
    public Map<String, Object> asMap() {
        Map<String, Object> element = new HashMap<>();
        String name = getExtend() != null ? getName() + "@" + getExtend() : getName();

        Map<String, Object> gridObj = new HashMap<>();
        gridObj.put("type", "grid");
        gridObj.put("grid_dimensions", Arrays.asList(gridDimensions[0], gridDimensions[1]));
        gridObj.put("maximum_grid_items", maximumGridItems);
        gridObj.put("grid_dimension_binding", gridDimensionBinding);
        gridObj.put("grid_rescaling_type", gridRescalingType);
        gridObj.put("grid_fill_direction", gridFillDirection);
        gridObj.put("grid_item_template", gridItemTemplate);
        gridObj.put("precached_grid_item_count", precachedGridItemCount);

        // properties_extra
        gridObj.putAll(getProperties());

        // controls
        List<Element> controls = getControls();
        if (!controls.isEmpty()) {
            List<Map<String, Object>> controlsList = new ArrayList<>();
            for (Element c : controls) {
                controlsList.add(c.asMap());
            }
            gridObj.put("controls", controlsList);
        }

        element.put(name, gridObj);
        return element;
    }

    private JsonArray arrayToJsonArray(int[] arr) {
        JsonArray jsonArray = new JsonArray();
        for (int i : arr) jsonArray.add(i);
        return jsonArray;
    }

    private JsonElement toJsonElement(Object value) {
        if (value instanceof Number) return new com.google.gson.JsonPrimitive((Number) value);
        if (value instanceof Boolean) return new com.google.gson.JsonPrimitive((Boolean) value);
        if (value instanceof String) return new com.google.gson.JsonPrimitive((String) value);
        return new com.google.gson.JsonPrimitive(value.toString());
    }

    // override
    public Grid setOffset(float x, float y) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(y);
        properties.put("offset", arr);
        return this;
    }

    public Grid setLayer(int layer) {
        properties.put("layer", layer);
        return this;
    }

    public Grid setAlpha(float alpha) {
        properties.put("alpha", alpha);
        return this;
    }

    public Grid setSizePercentage(int xPercent, int yPercent) {
        properties.put("size", new String[]{xPercent + "%", yPercent + "%"});
        return this;
    }

    public Grid setSizePixel(int xPixel, int yPixel) {
        properties.put("size", new String[]{xPixel + "px", yPixel + "px"});
        return this;
    }

    public Grid setCustomSize(String[] size) {
        properties.put("size", size);
        return this;
    }

    public Grid setAnchorFrom(String anchorFrom) {
        properties.put("anchor_from", anchorFrom);
        return this;
    }

    public Grid setAnchorTo(String anchorTo) {
        properties.put("anchor_to", anchorTo);
        return this;
    }

    public Grid setSize(int x, int z) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(z);
        properties.put("size", arr);
        return this;
    }

    public Grid addChild(Element element) {
        controls.add(element);
        return this;
    }

    public Grid addChildren(List<Element> elements) {
        controls.addAll(elements);
        return this;
    }
}