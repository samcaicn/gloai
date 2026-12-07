package com.yunke.module_base.view.activity.web;
public abstract class BaseWebActivity extends com.yunke.module_base.view.activity.ViewModelActivity implements cr2 {
    private String mUrl;

    public BaseWebActivity()
    {
        return;
    }

    public String getMUrl()
    {
        return this.mUrl;
    }

    public android.widget.ProgressBar getProgress()
    {
        return 0;
    }

    public android.view.ViewGroup getRootView()
    {
        return 0;
    }

    public abstract android.webkit.WebView getWebView();

    public void initData()
    {
        android.webkit.WebView v0 = this.getWebView();
        if (v0 != null) {
            String v2_3 = v0.getContext();
            v2_3.getClass();
            com.yunke.module_base.view.activity.web.WebSettingManage.INSTANCE.init(v2_3, v0, this);
            String v1_2 = this.getMUrl();
            String v2_1 = new StringBuilder("加载地址 url=");
            v2_1.append(v1_2);
            com.yunke.lib_common.util.LogUtil.w("BaseWebActivity", v2_1.toString());
            String v4_1 = this.getMUrl();
            if (v4_1 != null) {
                v0.loadUrl(v4_1);
            }
        }
        return;
    }

    public final void javascript(String p3)
    {
        p3.getClass();
        android.webkit.WebView v2_1 = this.getWebView();
        if (v2_1 != null) {
            StringBuilder v0_1 = new StringBuilder("javascript:");
            v0_1.append(p3);
            v2_1.loadUrl(v0_1.toString());
        }
        return;
    }

    public void onDestroy()
    {
        android.view.ViewGroup v0_0 = this.getWebView();
        if (v0_0 != null) {
            v0_0.clearCache(1);
        }
        android.view.ViewGroup v0_2 = this.getWebView();
        if (v0_2 != null) {
            v0_2.removeAllViews();
        }
        android.view.ViewGroup v0_1 = this.getRootView();
        if (v0_1 != null) {
            v0_1.removeView(this.getWebView());
        }
        super.onDestroy();
        return;
    }

    public abstract varargs synthetic void onJsInterface(String p0, String[] p1);

    public void onWebPageFinished(android.webkit.WebView p1, String p2)
    {
        return;
    }

    public void setListener()
    {
        android.webkit.WebView v0_0 = this.getWebView();
        if (v0_0 != null) {
            v0_0.setWebViewClient(new com.yunke.module_base.view.activity.web.BaseWebActivity$setListener$1(this));
        }
        android.webkit.WebView v0_1 = this.getWebView();
        if (v0_1 != null) {
            v0_1.setWebChromeClient(new com.yunke.module_base.view.activity.web.BaseWebActivity$setListener$2(this));
        }
        return;
    }

    public void setMUrl(String p1)
    {
        this.mUrl = p1;
        return;
    }
}
