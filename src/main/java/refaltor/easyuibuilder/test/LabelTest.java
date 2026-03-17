package refaltor.easyuibuilder.test;

import refaltor.easyuibuilder.builder.Root;
import refaltor.easyuibuilder.builder.RootBuild;
import refaltor.easyuibuilder.elements.Label;

/**
 * @author glorydark
 */
public class LabelTest implements RootBuild {

    @Override
    public Root root() {
        Root root = Root.create();

        Label label = Label.create("label_test", "Hello EasyUIBuilder !");
        label.setFontSize(Label.FONT_EXTRA_LARGE).setShadow(true);

        root.addElement(label);
        return root;
    }

    @Override
    public String getNamespace() {
        return "ui_test";
    }

    @Override
    public String getPathName() {
        return "E:/pack/";
    }

    @Override
    public String titleCondition() {
        return "Custom Form";
    }
}
