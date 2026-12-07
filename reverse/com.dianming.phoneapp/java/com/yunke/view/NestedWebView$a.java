package com.yunke.view;
 class NestedWebView$a extends android.os.Handler {
    final synthetic com.yunke.view.NestedWebView a;

    NestedWebView$a(com.yunke.view.NestedWebView p1)
    {
        this.a = p1;
        return;
    }

    public void handleMessage(android.os.Message p2)
    {
        if ((p2.what == 1) && (com.yunke.view.NestedWebView.a(this.a) != null)) {
            com.yunke.view.NestedWebView.a(this.a).a();
        }
        return;
    }
}
