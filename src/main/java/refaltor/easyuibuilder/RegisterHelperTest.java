package refaltor.easyuibuilder;

import refaltor.easyuibuilder.helper.RegisterHelper;
import refaltor.easyuibuilder.test.LabelTest;

import java.io.IOException;

/**
 * @author glorydark
 */
public class RegisterHelperTest extends RegisterHelper {

    public static void main(String[] args) {
        try {
            register(new LabelTest());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
