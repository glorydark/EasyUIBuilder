package refaltor.easyuibuilder.builder;

/**
 * @author glorydark
 */

public interface RootBuild {

    Root root();               // 返回 Root 对象
    String getNamespace();     // 返回命名空间
    String getPathName();      // 返回路径名
    String titleCondition();   // 返回 title 条件
}
