package com.yunke.module_base.view.activity.web;
public final class BaseWebActivity$setListener$2 extends android.webkit.WebChromeClient {
    final synthetic com.yunke.module_base.view.activity.web.BaseWebActivity this$0;

    public BaseWebActivity$setListener$2(com.yunke.module_base.view.activity.web.BaseWebActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onProgressChanged(android.webkit.WebView p1, int p2)
    {
        p1.getClass();
        super.onProgressChanged(p1, p2);
        android.widget.ProgressBar v0_2 = this.this$0.getProgress();
        if (v0_2 != null) {
            v0_2.setProgress(p2);
        }
        return;
    }
}
