package com.yunke.module_base.view.activity.web;
public final class WebSettingManage {
    public static final com.yunke.module_base.view.activity.web.WebSettingManage INSTANCE;

    static WebSettingManage()
    {
        com.yunke.module_base.view.activity.web.WebSettingManage.INSTANCE = new com.yunke.module_base.view.activity.web.WebSettingManage();
        return;
    }

    private WebSettingManage()
    {
        return;
    }

    public final void init(android.content.Context p4, android.webkit.WebView p5, cr2 p6)
    {
        p4.getClass();
        p5.getClass();
        p6.getClass();
        dr2 v3_1 = p5.getSettings();
        v3_1.getClass();
        v3_1.setMixedContentMode(2);
        v3_1.setJavaScriptEnabled(1);
        v3_1.setUseWideViewPort(1);
        v3_1.setLoadWithOverviewMode(1);
        v3_1.setSupportZoom(0);
        v3_1.setBuiltInZoomControls(1);
        v3_1.setDisplayZoomControls(0);
        v3_1.setAllowFileAccess(1);
        v3_1.setJavaScriptCanOpenWindowsAutomatically(1);
        v3_1.setLoadsImagesAutomatically(1);
        v3_1.setDefaultTextEncodingName("utf-8");
        v3_1.setDomStorageEnabled(1);
        v3_1.setCacheMode(2);
        dr2 v3_0 = new dr2;
        v3_0();
        p4.getClass();
        v3_0.a = p6;
        com.yunke.lib_common.util.LogUtil.i("NativeJavascriptInterface", "init()------");
        p5.addJavascriptInterface(v3_0, "androidJs");
        return;
    }
}
