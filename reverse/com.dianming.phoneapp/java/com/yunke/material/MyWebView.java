package com.yunke.material;
public class MyWebView extends android.webkit.WebView {
    private java.util.HashMap a;

    public MyWebView(android.content.Context p1)
    {
        super(p1);
        super.a = new java.util.HashMap();
        return;
    }

    public MyWebView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.a = new java.util.HashMap();
        return;
    }

    public MyWebView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.a = new java.util.HashMap();
        return;
    }

    public void loadUrl(String p2)
    {
        super.loadUrl(p2, this.a);
        return;
    }

    public void setHeaders(java.util.HashMap p2)
    {
        this.a.clear();
        this.a.putAll(p2);
        return;
    }
}
