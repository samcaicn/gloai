package com.yunke.aioutbound.databinding;
public final class FragmentJingWebBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.RelativeLayout emptyLayout;
    public final android.widget.ImageView ivBtnquanyi;
    public final android.widget.ImageView ivEmptyIcon;
    public final android.widget.ImageView ivWebBack;
    private final android.widget.RelativeLayout rootView;
    public final android.webkit.WebView webView;

    private FragmentJingWebBinding(android.widget.RelativeLayout p1, android.widget.RelativeLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.webkit.WebView p6)
    {
        this.rootView = p1;
        this.emptyLayout = p2;
        this.ivBtnquanyi = p3;
        this.ivEmptyIcon = p4;
        this.ivWebBack = p5;
        this.webView = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.FragmentJingWebBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.emptyLayout;
        android.widget.RelativeLayout v4_1 = ((android.widget.RelativeLayout) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.ivBtnquanyi;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.ivEmptyIcon;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.ivWebBack;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.webView;
                        android.webkit.WebView v8_1 = ((android.webkit.WebView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.FragmentJingWebBinding(((android.widget.RelativeLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.FragmentJingWebBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.FragmentJingWebBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.FragmentJingWebBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.FragmentJingWebBinding v2_1 = p2.inflate(ap3.fragment_jing_web, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.FragmentJingWebBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
