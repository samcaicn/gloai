package com.yunke.helper.ui;
public class WindowWebview extends android.widget.FrameLayout {
    private com.liuguangqiang.swipeback.SwipeBackLayout a;
    private com.yunke.material.MyWebView b;

    public WindowWebview(android.content.Context p1)
    {
        super(p1);
        super.e(p1);
        return;
    }

    public static synthetic void a(android.view.View p1)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_web_view");
        return;
    }

    public static synthetic boolean b(android.view.View p0, android.view.DragEvent p1)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_web_view");
        return 0;
    }

    public static synthetic void c(com.yunke.helper.ui.WindowWebview p1)
    {
        p1.setVisibility(0);
        return;
    }

    static synthetic void d(com.yunke.helper.ui.WindowWebview p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private void e(android.content.Context p4)
    {
        android.view.LayoutInflater.from(p4).inflate(2131560566, this);
        this.findViewById(2131364358).setOnClickListener(new com.yunke.helper.ui.na());
        android.webkit.WebSettings v4_4 = ((com.liuguangqiang.swipeback.SwipeBackLayout) this.findViewById(2131362831));
        this.a = v4_4;
        v4_4.setDragEdge(com.liuguangqiang.swipeback.SwipeBackLayout$d.a);
        this.a.setOnLayoutDismissListener(new com.yunke.helper.ui.oa());
        android.webkit.WebSettings v4_8 = ((android.view.ViewGroup$MarginLayoutParams) this.a.getLayoutParams());
        v4_8.leftMargin = com.yunke.helper.ui.DpUtil.c(this.getContext());
        v4_8.width = com.yunke.helper.ui.DpUtil.c(this.getContext());
        this.a.setLayoutParams(v4_8);
        android.webkit.WebSettings v4_12 = ((com.yunke.material.MyWebView) this.findViewById(2131366376));
        this.b = v4_12;
        android.webkit.WebSettings v4_13 = v4_12.getSettings();
        v4_13.setJavaScriptEnabled(1);
        this.b.setWebViewClient(new android.webkit.WebViewClient());
        v4_13.setAllowContentAccess(1);
        v4_13.setDatabaseEnabled(1);
        v4_13.setDomStorageEnabled(1);
        v4_13.setSavePassword(0);
        v4_13.setSaveFormData(0);
        v4_13.setUseWideViewPort(1);
        v4_13.setLoadWithOverviewMode(1);
        v4_13.setCacheMode(2);
        return;
    }

    public void f(String p2)
    {
        this.b.loadUrl(p2);
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.pa(this), 200);
        return;
    }

    protected void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        return;
    }

    public void setVisibility(int p3)
    {
        if (p3 == null) {
            super.setVisibility(p3);
        }
        com.liuguangqiang.swipeback.SwipeBackLayout v3_2;
        android.view.ViewGroup$MarginLayoutParams v0_3 = new android.transition.AutoTransition();
        v0_3.addListener(new com.yunke.helper.ui.WindowWebview$1(this, p3));
        android.transition.TransitionManager.beginDelayedTransition(this, v0_3);
        android.view.ViewGroup$MarginLayoutParams v0_1 = ((android.view.ViewGroup$MarginLayoutParams) this.a.getLayoutParams());
        if (p3 != null) {
            v3_2 = com.yunke.helper.ui.DpUtil.c(this.getContext());
        } else {
            v3_2 = 0;
        }
        v0_1.leftMargin = v3_2;
        this.a.setLayoutParams(v0_1);
        return;
    }
}
