package com.yunke.yunxiaozhi.ui;
 class H5Activity$MyWebViewClient extends com.just.agentweb.WebViewClient {
    final synthetic com.yunke.yunxiaozhi.ui.H5Activity this$0;

    private H5Activity$MyWebViewClient(com.yunke.yunxiaozhi.ui.H5Activity p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic H5Activity$MyWebViewClient(com.yunke.yunxiaozhi.ui.H5Activity p1, com.yunke.yunxiaozhi.ui.H5Activity$1 p2)
    {
        this(p1);
        return;
    }

    public void onPageCommitVisible(android.webkit.WebView p2, String p3)
    {
        super.onPageCommitVisible(p2, p3);
        com.yunke.yunxiaozhi.common.XzLog.i("H5", new StringBuilder("H5 页面可见: ").append(com.yunke.yunxiaozhi.common.XzLog.sanitizeUrl(p3)).toString());
        com.yunke.yunxiaozhi.ui.H5Activity.access$1800(this.this$0);
        com.yunke.yunxiaozhi.ui.H5Activity.access$1900(this.this$0);
        com.yunke.yunxiaozhi.ui.H5Activity.access$2000(this.this$0);
        com.yunke.yunxiaozhi.ui.H5Activity.access$2100(this.this$0);
        com.yunke.yunxiaozhi.ui.H5Activity.access$2200(this.this$0);
        return;
    }

    public void onPageFinished(android.webkit.WebView p2, String p3)
    {
        super.onPageFinished(p2, p3);
        com.yunke.yunxiaozhi.common.XzLog.i("H5", new StringBuilder("H5 页面加载完成: ").append(com.yunke.yunxiaozhi.common.XzLog.sanitizeUrl(p3)).toString());
        com.yunke.yunxiaozhi.ui.H5Activity.access$1800(this.this$0);
        com.yunke.yunxiaozhi.ui.H5Activity.access$1900(this.this$0);
        com.yunke.yunxiaozhi.ui.H5Activity.access$2000(this.this$0);
        com.yunke.yunxiaozhi.ui.H5Activity.access$2100(this.this$0);
        com.yunke.yunxiaozhi.ui.H5Activity.access$2200(this.this$0);
        com.yunke.yunxiaozhi.ui.H5Activity.access$2302(this.this$0, 1);
        com.yunke.yunxiaozhi.ui.H5Activity.access$2400(this.this$0);
        return;
    }

    public void onReceivedError(android.webkit.WebView p4, android.webkit.WebResourceRequest p5, android.webkit.WebResourceError p6)
    {
        String v0_0;
        super.onReceivedError(p4, p5, p6);
        com.yunke.yunxiaozhi.ui.H5Activity v4_1 = "";
        if ((p5 == null) || (p5.getUrl() == null)) {
            v0_0 = "";
        } else {
            v0_0 = p5.getUrl().toString();
        }
        String v2_2;
        StringBuilder v1_1 = new StringBuilder("H5 加载失败 mainFrame=");
        if ((p5 == null) || (!p5.isForMainFrame())) {
            v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        String v2_4;
        StringBuilder v1_3 = v1_1.append(v2_2).append(" code=");
        if (p6 == null) {
            v2_4 = -1;
        } else {
            v2_4 = p6.getErrorCode();
        }
        StringBuilder v1_5 = v1_3.append(v2_4).append(" desc=");
        if (p6 != null) {
            v4_1 = p6.getDescription();
        }
        com.yunke.yunxiaozhi.common.XzLog.e("H5", v1_5.append(v4_1).append(" url=").append(com.yunke.yunxiaozhi.common.XzLog.sanitizeUrl(v0_0)).toString());
        if ((p5 != null) && (p5.isForMainFrame())) {
            com.yunke.yunxiaozhi.ui.H5Activity.access$2500(this.this$0);
        }
        return;
    }

    public void onReceivedSslError(android.webkit.WebView p2, android.webkit.SslErrorHandler p3, android.net.http.SslError p4)
    {
        String v2_8;
        if ((this.this$0.getApplicationInfo().flags & 2) == 0) {
            v2_8 = 0;
        } else {
            v2_8 = 1;
        }
        if (v2_8 == null) {
            p3.cancel();
        } else {
            com.yunke.yunxiaozhi.common.XzLog.i("H5", new StringBuilder("debug 包放行测试证书: ").append(p4.getPrimaryError()).toString());
            p3.proceed();
        }
        return;
    }

    public boolean shouldOverrideUrlLoading(android.webkit.WebView p5, android.webkit.WebResourceRequest p6)
    {
        String v0_0;
        if (p6 == null) {
            v0_0 = 0;
        } else {
            v0_0 = p6.getUrl();
        }
        if (v0_0 != null) {
            String v1 = v0_0.getScheme();
            if (("tel".equalsIgnoreCase(v1)) || (("mailto".equalsIgnoreCase(v1)) || ("sms".equalsIgnoreCase(v1)))) {
                try {
                    int v5_3;
                    if (!"tel".equalsIgnoreCase(v1)) {
                        v5_3 = "android.intent.action.VIEW";
                        this.this$0.startActivity(new android.content.Intent(v5_3, v0_0));
                    } else {
                        v5_3 = "android.intent.action.DIAL";
                    }
                } catch (int v5_4) {
                    com.yunke.yunxiaozhi.common.XzLog.e("H5", new StringBuilder("无法打开外部链接: ").append(v1).toString(), v5_4);
                }
                return 1;
            }
        }
        return super.shouldOverrideUrlLoading(p5, p6);
    }
}
