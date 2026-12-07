package com.yunke.view;
public class NestedWebView extends android.webkit.WebView {
    private static final int d = 1;
    private int a;
    private com.yunke.view.NestedWebView$b b;
    private android.os.Handler c;

    public NestedWebView(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public NestedWebView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.a = 0;
        super.b = 0;
        super.c = new com.yunke.view.NestedWebView$a(super);
        return;
    }

    static bridge synthetic com.yunke.view.NestedWebView$b a(com.yunke.view.NestedWebView p0)
    {
        return p0.b;
    }

    protected void onDraw(android.graphics.Canvas p2)
    {
        super.onDraw(p2);
        if (this.getContentHeight() != this.a) {
            this.c.sendEmptyMessage(1);
            this.a = this.getContentHeight();
            this.getContentHeight();
        }
        return;
    }

    public void setOnContentChangeListener(com.yunke.view.NestedWebView$b p1)
    {
        this.b = p1;
        return;
    }
}
