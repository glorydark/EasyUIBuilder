package refaltor.easyuibuilder.elements;

import com.google.gson.JsonArray;

import java.util.*;

public class Image extends Element {

    private String texture;
    private boolean allowDebugMissingTexture = true;
    private float[] uv = {0f, 0f};
    private float[] uvSize = {0f, 0f};
    private String textureFileSystem = "InUserPackage";
    private float[] ninesliceSize;
    private boolean tiled = false;
    private float[] tiledScale = {1.0f, 1.0f};
    private String clipDirection = "left";
    private float clipRatio = 0f;
    private boolean clipPixelPerfect = false;
    private boolean keepRatio = true;
    private boolean bilinear = false;
    private boolean fill = false;
    private Float fitToWidth;
    private String zipFolder = "";
    private boolean grayscale = false;
    private boolean forceTextureReload = false;
    private float[] baseSize = {0f, 0f};

    public Image(String name, String texture) {
        super(name, null);
        this.texture = texture;
    }

    public static Image create(String name, String texture) {
        return new Image(name, texture);
    }

    public Image setTexture(String texture) { this.texture = texture; return this; }
    public Image setAllowDebugMissingTexture(boolean allow) { this.allowDebugMissingTexture = allow; return this; }
    public Image setUv(float[] uv) { this.uv = uv; return this; }
    public Image setUvSize(float[] uvSize) { this.uvSize = uvSize; return this; }
    public Image setTextureFileSystem(String fs) { this.textureFileSystem = fs; return this; }
    public Image setNinesliceSize(float[] size) { this.ninesliceSize = size; return this; }
    public Image setTiled(boolean tiled) { this.tiled = tiled; return this; }
    public Image setTiledScale(float[] scale) { this.tiledScale = scale; return this; }
    public Image setClipDirection(String dir) { this.clipDirection = dir; return this; }
    public Image setClipRatio(float ratio) { this.clipRatio = ratio; return this; }
    public Image setClipPixelPerfect(boolean clipPixelPerfect) { this.clipPixelPerfect = clipPixelPerfect; return this; }
    public Image setKeepRatio(boolean keepRatio) { this.keepRatio = keepRatio; return this; }
    public Image setBilinear(boolean bilinear) { this.bilinear = bilinear; return this; }
    public Image setFill(boolean fill) { this.fill = fill; return this; }
    public Image setFitToWidth(Float width) { this.fitToWidth = width; return this; }
    public Image setZipFolder(String folder) { this.zipFolder = folder; return this; }
    public Image setGrayscale(boolean grayscale) { this.grayscale = grayscale; return this; }
    public Image setForceTextureReload(boolean reload) { this.forceTextureReload = reload; return this; }
    public Image setBaseSize(float[] size) { this.baseSize = size; return this; }

    @Override
    public Map<String, Object> asMap() {
        Map<String, Object> element = new HashMap<>();
        String name = getExtend() != null ? getName() + "@" + getExtend() : getName();

        Map<String, Object> imgObj = new HashMap<>();
        imgObj.put("type", "image");
        imgObj.put("texture", texture);
        imgObj.put("allow_debug_missing_texture", allowDebugMissingTexture);
        imgObj.put("uv", Arrays.asList(uv[0], uv[1]));
        imgObj.put("uv_size", Arrays.asList(uvSize[0], uvSize[1]));
        imgObj.put("texture_file_system", textureFileSystem);
        imgObj.put("nineslice_size", ninesliceSize != null ? Arrays.asList(ninesliceSize[0], ninesliceSize[1]) : null);
        imgObj.put("tiled", tiled);
        imgObj.put("tiled_scale", Arrays.asList(tiledScale[0], tiledScale[1]));
        imgObj.put("clip_direction", clipDirection);
        imgObj.put("clip_ratio", clipRatio);
        imgObj.put("clip_pixelperfect", clipPixelPerfect);
        imgObj.put("keep_ratio", keepRatio);
        imgObj.put("bilinear", bilinear);
        imgObj.put("fill", fill);
        imgObj.put("fit_to_width", fitToWidth);
        imgObj.put("zip_folder", zipFolder);
        imgObj.put("grayscale", grayscale);
        imgObj.put("force_texture_reload", forceTextureReload);
        imgObj.put("base_size", Arrays.asList(baseSize[0], baseSize[1]));

        // properties_extra
        imgObj.putAll(getProperties());

        // controls
        if (!getControls().isEmpty()) {
            List<Map<String, Object>> controlsList = new ArrayList<>();
            for (Element c : getControls()) {
                controlsList.add(c.asMap());
            }
            imgObj.put("controls", controlsList);
        }

        element.put(name, imgObj);
        return element;
    }

    private JsonArray arrayToJsonArray(float[] arr) {
        JsonArray jsonArray = new JsonArray();
        for (float f : arr) jsonArray.add(f);
        return jsonArray;
    }

    // override
    public Image setOffset(float x, float y) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(y);
        properties.put("offset", arr);
        return this;
    }

    public Image setLayer(int layer) {
        properties.put("layer", layer);
        return this;
    }

    public Image setAlpha(float alpha) {
        properties.put("alpha", alpha);
        return this;
    }

    public Image setSizePercentage(int xPercent, int yPercent) {
        properties.put("size", new String[]{xPercent + "%", yPercent + "%"});
        return this;
    }

    public Image setSizePixel(int xPixel, int yPixel) {
        properties.put("size", new String[]{xPixel + "px", yPixel + "px"});
        return this;
    }

    public Image setCustomSize(String[] size) {
        properties.put("size", size);
        return this;
    }

    public Image setAnchorFrom(String anchorFrom) {
        properties.put("anchor_from", anchorFrom);
        return this;
    }

    public Image setAnchorTo(String anchorTo) {
        properties.put("anchor_to", anchorTo);
        return this;
    }

    public Image setSize(int x, int z) {
        JsonArray arr = new JsonArray();
        arr.add(x);
        arr.add(z);
        properties.put("size", arr);
        return this;
    }

    public Image addChild(Element element) {
        controls.add(element);
        return this;
    }

    public Image addChildren(List<Element> elements) {
        controls.addAll(elements);
        return this;
    }
}