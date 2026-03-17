package refaltor.easyuibuilder.test;

import refaltor.easyuibuilder.builder.Root;
import refaltor.easyuibuilder.colors.BasicColor;
import refaltor.easyuibuilder.elements.Image;
import refaltor.easyuibuilder.elements.Label;
import refaltor.easyuibuilder.elements.Panel;

import java.io.File;

/**
 * @author glorydark
 */
public class Example {

    public static void main(String[] args) {
        // 1️⃣ 创建 Root
        Root root = Root.create("common_test");

        // 2️⃣ 创建 Panel
        Panel panel = Panel.create("test_panel");
        panel.setSize(400, 200);

        // 3️⃣ 创建主标题 Label 并添加阴影 Label
        Label title = Label.create("title", "GoldRush")
                .setFontType(Label.TYPE_MINECRAFT_TEN)
                .setFontSize(Label.FONT_EXTRA_LARGE)
                .setAnchorTo(Label.ANCHOR_TOP_MIDDLE)
                .setAnchorFrom(Label.ANCHOR_TOP_MIDDLE)
                .setColor(BasicColor.yellow())
                .setOffset(0, -45)
                .setLayer(0);

        Label titleShadow = Label.create("title_shadow", "GoldRush")
                .setFontType(Label.TYPE_MINECRAFT_TEN)
                .setFontSize(Label.FONT_EXTRA_LARGE)
                .setAnchorTo(Label.ANCHOR_TOP_MIDDLE)
                .setAnchorFrom(Label.ANCHOR_TOP_MIDDLE)
                .setColor(BasicColor.black())
                .setOffset(4, 2)
                .setLayer(-1)
                .setAlpha(0.7f);

        title.addChild(titleShadow);
        panel.addChild(title);

        // 4️⃣ 添加背景 Image
        Image background = Image.create("background", "textures/ui/bg")
                .setSizePercentage(100, 100)
                .setAlpha(0.8f);

        panel.addChild(background);

        // 5️⃣ 将 Panel 添加到 Root
        root.addElement(panel);

        // 6️⃣ 生成 JSON

        root.generateAndSaveJson(new File("E:/common_test.json"));

        System.out.println("UI JSON generated at ui/common_test.json");
    }
}
