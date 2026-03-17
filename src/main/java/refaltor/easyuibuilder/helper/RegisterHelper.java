package refaltor.easyuibuilder.helper;

import refaltor.easyuibuilder.builder.Root;
import refaltor.easyuibuilder.builder.RootBuild;
import com.google.gson.*;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class RegisterHelper {

    private static final Gson gson = new GsonBuilder().disableHtmlEscaping().setPrettyPrinting().create();

    public static void register(RootBuild rootBuild) throws IOException {
        String namespace = rootBuild.getNamespace();
        Root root = rootBuild.root();
        root.setNamespace(namespace);
        root.setTitleCondition(rootBuild.titleCondition());

        Path basePath = Paths.get(rootBuild.getPathName());
        Path uiPath = basePath.resolve("ui");
        Path customUiPath = uiPath.resolve("custom_ui");

        // 创建目录
        if (!Files.exists(basePath)) Files.createDirectories(basePath);
        if (!Files.exists(uiPath)) Files.createDirectories(uiPath);
        if (!Files.exists(customUiPath)) Files.createDirectories(customUiPath);

        sendLog("===== Début de la création de " + namespace + " =====", "info");

        // 生成 _ui_defs.json
        JsonObject uiDefs = buildUiDefsFile(rootBuild);
        saveJsonToFile(uiPath.resolve("_ui_defs.json"), uiDefs);

        // 生成 server_form.json
        saveJsonToFile(uiPath.resolve("server_form.json"), gson.toJson(buildServerFormFile(rootBuild)));

        // 保存自定义 UI 文件
        Map<String, Object> customUi = root.asMap();
        saveJsonToFile(customUiPath.resolve(namespace + ".json"), gson.toJson(customUi));

        sendLog("Ressource-pack créé pour " + namespace, "info");
    }

    private static JsonObject buildUiDefsFile(RootBuild rootBuild) throws IOException {
        Path uiDefsFile = Paths.get(rootBuild.getPathName(), "ui", "_ui_defs.json");
        JsonObject data;
        if (Files.exists(uiDefsFile)) {
            data = JsonParser.parseString(Files.readString(uiDefsFile)).getAsJsonObject();
        } else {
            data = new JsonObject();
            data.add("ui_defs", new JsonArray());
        }

        String customUiFile = "ui/custom_ui/" + rootBuild.getNamespace() + ".json";
        JsonArray uiDefsArray = data.getAsJsonArray("ui_defs");
        if (!uiDefsArray.toString().contains(customUiFile)) {
            uiDefsArray.add(customUiFile);
        }

        return data;
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> buildServerFormFile(RootBuild rootBuild) throws IOException {
        String namespace = rootBuild.getNamespace();
        String titleCondition = rootBuild.titleCondition();

        String path = rootBuild.getPathName();
        String data = path + "ui/server_form.json";

        Map<String, Object> jsonData = new HashMap<>();

        /*
        // 如果文件存在，则读取 JSON
        File file = new File(data);
        if (file.exists()) {
            String data1 = new String(Files.readAllBytes(Paths.get(data)));
            jsonData = new Gson().fromJson(data1, Map.class);
        }
         */

        Map<String, Object> longForm = new HashMap<>();
        jsonData.put("long_form@long_form", longForm);
                // (Map<String, Object>) jsonData.get("long_form@long_form");

        // (Map<String, Object>) longForm.getOrDefault("controls", new HashMap<>())

        List<Map<String, Object>> controllerList = new ArrayList<>();
        longForm.put("controls", controllerList);

        List<Map<String, Object>> bindingParents = new ArrayList<>();
        Map<String, Object> bindingParent = new HashMap<>();
        bindingParent.put("binding_name", "#title_text");
        bindingParents.add(bindingParent);

        longForm.put("bindings", bindingParents);
        // 新控件键
        String nouvelleCleControle = namespace + "@" + namespace + "." + namespace;

        Map<String, Object> nouveauControle = new HashMap<>();
        List<Map<String, Object>> bindings = new ArrayList<>();

        Map<String, Object> binding1 = new HashMap<>();
        binding1.put("binding_type", "global");
        binding1.put("binding_condition", "none");
        binding1.put("binding_name", "#title_text");
        binding1.put("binding_name_override", "#title_text");
        bindings.add(binding1);

        Map<String, Object> binding2 = new HashMap<>();
        binding2.put("source_property_name", "(#title_text = '" + titleCondition + "')");
        binding2.put("binding_type", "view");
        binding2.put("target_property_name", "#visible");
        bindings.add(binding2);

        nouveauControle.put("bindings", bindings);

        Map<String, Object> tempControllerPart = new HashMap<>();
        tempControllerPart.put(nouvelleCleControle, nouveauControle);
        controllerList.add(tempControllerPart);

        // 基础控件键
        String cleControleBase = rootBuild.getNamespace() + "_long_form@common_dialogs.main_panel_no_buttons";
        Map<String, Object> baseControl = new HashMap<>();
        baseControl.put("$title_panel", "common_dialogs.standard_title_label");
        baseControl.put("$title_size", Arrays.asList("100% - 14px", 10));
        baseControl.put("$size", Arrays.asList("fill", "fill"));
        baseControl.put("$text_name", "#title_text");
        baseControl.put("$title_text_binding_type", "none");
        baseControl.put("child_control", "server_form.long_form_panel");
        baseControl.put("layer", 2);

        List<Map<String, Object>> baseBindings = new ArrayList<>();
        Map<String, Object> baseBinding1 = new HashMap<>();
        baseBinding1.put("binding_type", "global");
        baseBinding1.put("binding_condition", "none");
        baseBinding1.put("binding_name", "#title_text");
        baseBinding1.put("binding_name_override", "#title_text");
        baseBindings.add(baseBinding1);

        Map<String, Object> baseBinding2 = new HashMap<>();
        baseBinding2.put("source_property_name", "(not(#title_text = ''))");
        baseBinding2.put("binding_type", "view");
        baseBinding2.put("target_property_name", "#visible");
        baseBindings.add(baseBinding2);

        baseControl.put("bindings", baseBindings);
        tempControllerPart = new HashMap<>();
        tempControllerPart.put(cleControleBase, baseControl);
        controllerList.add(tempControllerPart);
        /*
        if (!controles.containsKey(cleControleBase)) {
            controles.put(cleControleBase, baseControl);
        }
         */

        // 修改条件
        for (Map<String, Object> controles : controllerList) {
            for (Map.Entry<String, Object> entry : controles.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof Map) {
                    Map<String, Object> control = (Map<String, Object>) value;
                    if (control.containsKey("$title_panel")) {
                        List<Map<String, Object>> bindinds = (List<Map<String, Object>>) control.get("bindings");
                        String condition = (String) bindinds.get(1).get("source_property_name");
                        if (condition.length() >= 2) {
                            condition = condition.substring(0, condition.length() - 1);
                            condition += "not(#title_text = '" + titleCondition + "'))";
                        }
                        bindinds.get(1).put("source_property_name", condition);

                        // 更新 main_panel_no_buttons
                        Map<String, Object> mainPanel = (Map<String, Object>) controles.get(cleControleBase);
                        List<Map<String, Object>> mainBindings = (List<Map<String, Object>>) mainPanel.get("bindings");
                        mainBindings.get(1).put("source_property_name", condition);
                    }
                }
            }
        }

        return jsonData;
    }

    private static void saveJsonToFile(Path path, String data) throws IOException {
        Files.writeString(path, data, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        sendLog("Saved in " + path, "info");
    }

    private static void saveJsonToFile(Path path, JsonObject data) throws IOException {
        Files.writeString(path, gson.toJson(data), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        sendLog("Saved in " + path, "info");
    }

    private static void sendLog(String text, String level) {
        switch (level) {
            case "info":
                System.out.println("\u001B[32m[INFO] " + text + "\u001B[0m");
                break;
            case "notice":
                System.out.println("\u001B[34m[NOTICE] " + text + "\u001B[0m");
                break;
            case "warning":
                System.out.println("\u001B[33m[AVERTISSEMENT] " + text + "\u001B[0m");
                break;
            case "error":
                System.out.println("\u001B[31m[ERREUR] " + text + "\u001B[0m");
                break;
            default:
                System.out.println(text);
        }
    }
}