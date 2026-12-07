package com.yunke.shenlanvoice.activity;
public abstract class BaseH5Activity extends androidx.appcompat.app.AppCompatActivity {
    public com.just.agentweb.AgentWeb mAgentWeb;

    public BaseH5Activity()
    {
        return;
    }

    static synthetic void lambda$callBack$0(android.webkit.WebView p2, String p3, String p4)
    {
        p2.evaluateJavascript(new StringBuilder().append("javascript:").append(p3).append("(\'").append(p4).append("\')").toString(), 0);
        return;
    }

    static synthetic void lambda$callBack$1(android.webkit.WebView p1, String p2, String p3)
    {
        p1.post(new com.yunke.shenlanvoice.activity.BaseH5Activity$$ExternalSyntheticLambda0(p1, p2, p3));
        return;
    }

    public void backToApp()
    {
        this.finish();
        return;
    }

    public void bindVoiceId(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        return;
    }

    public void callBack(String p5, String p6, String p7)
    {
        com.yunke.shenlanvoice.activity.BaseH5Activity$$ExternalSyntheticLambda1 v0_1 = new java.util.HashMap();
        if (android.text.TextUtils.isEmpty(p6)) {
            v0_1.put("data", "");
        } else {
            java.util.HashMap v1_2 = new java.util.HashMap();
            v1_2.put("callId", p6);
            v0_1.put("data", v1_2);
        }
        v0_1.put("msg", p5);
        v0_1.put("code", Integer.valueOf(0));
        String v5_3 = com.yunke.shenlanvoice.http.GsonUtils.toJson(v0_1);
        android.webkit.WebView v6_3 = this.mAgentWeb;
        if (v6_3 != null) {
            this.runOnUiThread(new com.yunke.shenlanvoice.activity.BaseH5Activity$$ExternalSyntheticLambda1(v6_3.getWebCreator().getWebView(), p7, v5_3));
        }
        return;
    }

    protected void initData()
    {
        return;
    }

    public void initImmersionBar()
    {
        com.gyf.immersionbar.ImmersionBar.with(this).fitsSystemWindows(1).statusBarColor(2131034278).statusBarDarkFont(1).init();
        return;
    }

    protected void initView()
    {
        return;
    }

    public void initWebViewSettingWithCache(com.ryan.github.view.FastWebView p3)
    {
        p3.setCacheMode(com.ryan.github.view.config.FastCacheMode.NORMAL);
        android.webkit.WebSettings v3_1 = p3.getSettings();
        com.ryan.github.view.FastWebView.setWebContentsDebuggingEnabled(1);
        v3_1.setRenderPriority(android.webkit.WebSettings$RenderPriority.HIGH);
        v3_1.setJavaScriptEnabled(1);
        v3_1.setDatabaseEnabled(1);
        v3_1.setDomStorageEnabled(1);
        v3_1.setAllowContentAccess(1);
        v3_1.setAllowFileAccess(1);
        v3_1.setLoadsImagesAutomatically(1);
        v3_1.setGeolocationEnabled(1);
        return;
    }

    public void onBackPressed()
    {
        boolean v0_0 = this.mAgentWeb;
        if (!v0_0) {
            this.finish();
        } else {
            if (!v0_0.back()) {
                this.finish();
            }
        }
        return;
    }

    protected void onCreate(android.os.Bundle p5)
    {
        String[] v1 = new String[2];
        v1[0] = "dd";
        String v0_2 = new Object[2];
        v0_2[0] = this.getClass().getSimpleName();
        v0_2[1] = this.getClass().getName();
        v1[1] = String.format("%s.onCreate()--%s", v0_2);
        com.yunke.shenlanvoice.http.YunKeLog.e(v1);
        super.onCreate(p5);
        this.setContentView(this.setContentView());
        this.initView();
        this.initData();
        this.setListener();
        this.initImmersionBar();
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.just.agentweb.WebLifeCycle v0_0 = this.mAgentWeb;
        if (v0_0 != null) {
            v0_0.getWebLifeCycle().onDestroy();
        }
        return;
    }

    protected void onPause()
    {
        super.onPause();
        com.just.agentweb.WebLifeCycle v0_0 = this.mAgentWeb;
        if (v0_0 != null) {
            v0_0.getWebLifeCycle().onPause();
        }
        return;
    }

    protected void onResume()
    {
        super.onResume();
        com.just.agentweb.WebLifeCycle v0_0 = this.mAgentWeb;
        if (v0_0 != null) {
            v0_0.getWebLifeCycle().onResume();
        }
        return;
    }

    protected abstract int setContentView();

    protected void setListener()
    {
        return;
    }
}
