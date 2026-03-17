package refaltor.easyuibuilder.builder;

/**
 * @author glorydark
 */
import refaltor.easyuibuilder.elements.Element;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Root {
    private String namespace;
    private String title = "";
    private Map<String, Map<String, Object>> elements = new LinkedHashMap<>();

    public Root(String namespace) {
        this.namespace = namespace;
    }

    public static Root create() {
        return new Root("");
    }

    public static Root create(String namespace) {
        return new Root(namespace);
    }

    public Root setTitleCondition(String title) {
        this.title = title;
        return this;
    }

    public Root setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }

    public Root addElement(Element element) {
        elements.put(element.getName(), element.asMap()); // 用 name 作为 key
        return this;
    }

    // 添加多个元素
    public Root addElements(List<Element> elementsList) {
        for (Element element : elementsList) {
            elements.put(element.getName(), element.asMap());
        }
        return this;
    }

    public Root addCustomElement(String name, Map<String, Object> element) {
        elements.put(name, element);
        return this;
    }

    public Map<String, Object> asMap() {
        Map<String, Object> root = new HashMap<>();
        root.put("namespace", this.namespace);

        for (Map.Entry<String, Map<String, Object>> entry : elements.entrySet()) {
            String name = entry.getKey();
            Map<String, Object> element = entry.getValue();

            if (name.equals("template_button_easy_ui_builder@common_buttons.light_text_button")
                    || name.equals("template_button_easy_ui_builder_stack_panel")) {
                root.put(name, element);
            } else {
                root.putAll(element);
            }
        }

        return root;
    }

    public String getTitle() {
        return title;
    }

    public String getNamespace() {
        return namespace;
    }

    public Map<String, Map<String, Object>> getElements() {
        return elements;
    }

    public void generateAndSaveJson(File file) {
        // 将整个 Root 对象或 elements 转为 Map
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(elements);

        try (FileWriter writer = new FileWriter(file)) {
            writer.write(json);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}