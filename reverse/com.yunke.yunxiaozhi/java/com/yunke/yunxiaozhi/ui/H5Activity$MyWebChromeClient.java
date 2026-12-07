package com.yunke.yunxiaozhi.ui;
 class H5Activity$MyWebChromeClient extends com.just.agentweb.WebChromeClient {
    final synthetic com.yunke.yunxiaozhi.ui.H5Activity this$0;

    private H5Activity$MyWebChromeClient(com.yunke.yunxiaozhi.ui.H5Activity p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic H5Activity$MyWebChromeClient(com.yunke.yunxiaozhi.ui.H5Activity p1, com.yunke.yunxiaozhi.ui.H5Activity$1 p2)
    {
        this(p1);
        return;
    }

    static synthetic void lambda$onPermissionRequest$0(android.webkit.PermissionRequest p2)
    {
        com.yunke.yunxiaozhi.common.XzLog.i("H5", new StringBuilder("WebView 授予权限: ").append(java.util.Arrays.toString(p2.getResources())).toString());
        p2.grant(p2.getResources());
        return;
    }

    public boolean onConsoleMessage(android.webkit.ConsoleMessage p3)
    {
        com.yunke.yunxiaozhi.common.XzLog.i("H5", new StringBuilder("[H5]").append(p3.message()).toString());
        return 1;
    }

    public void onPermissionRequest(android.webkit.PermissionRequest p3)
    {
        this.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$MyWebChromeClient$$ExternalSyntheticLambda0(p3));
        return;
    }

    public void onProgressChanged(android.webkit.WebView p2, int p3)
    {
        int v0_1;
        android.widget.ProgressBar vtmp1 = com.yunke.yunxiaozhi.ui.H5Activity.access$1700(this.this$0);
        if (p3 < 100) {
            v0_1 = 0;
        } else {
            v0_1 = 8;
        }
        vtmp1.setVisibility(v0_1);
        com.yunke.yunxiaozhi.ui.H5Activity.access$1700(this.this$0).setProgress(p3);
        return;
    }
}
