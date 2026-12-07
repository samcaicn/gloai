package com.yunke.helper.ui.databinding;
public final class WindowWebViewBinding implements androidx.viewbinding.ViewBinding {
    public final com.liuguangqiang.swipeback.SwipeBackLayout container;
    public final android.widget.LinearLayout llParent;
    public final android.widget.ImageView rlDismiss;
    private final com.liuguangqiang.swipeback.SwipeBackLayout rootView;
    public final com.yunke.material.MyWebView webview;

    private WindowWebViewBinding(com.liuguangqiang.swipeback.SwipeBackLayout p1, com.liuguangqiang.swipeback.SwipeBackLayout p2, android.widget.LinearLayout p3, android.widget.ImageView p4, com.yunke.material.MyWebView p5)
    {
        this.rootView = p1;
        this.container = p2;
        this.llParent = p3;
        this.rlDismiss = p4;
        this.webview = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowWebViewBinding bind(android.view.View p6)
    {
        com.yunke.helper.ui.databinding.WindowWebViewBinding v0_0 = 2131363998;
        android.widget.LinearLayout v3_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p6, 2131363998));
        if (v3_1 != null) {
            v0_0 = 2131364358;
            android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p6, 2131364358));
            if (v4_1 != null) {
                v0_0 = 2131366376;
                com.yunke.material.MyWebView v5_1 = ((com.yunke.material.MyWebView) androidx.viewbinding.ViewBindings.findChildViewById(p6, 2131366376));
                if (v5_1 != null) {
                    return new com.yunke.helper.ui.databinding.WindowWebViewBinding(((com.liuguangqiang.swipeback.SwipeBackLayout) p6), ((com.liuguangqiang.swipeback.SwipeBackLayout) p6), v3_1, v4_1, v5_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p6.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowWebViewBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowWebViewBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowWebViewBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowWebViewBinding v2_1 = p2.inflate(2131560566, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowWebViewBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.liuguangqiang.swipeback.SwipeBackLayout getRoot()
    {
        return this.rootView;
    }
}
