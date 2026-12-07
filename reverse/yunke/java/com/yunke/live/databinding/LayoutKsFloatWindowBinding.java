package com.yunke.live.databinding;
public final class LayoutKsFloatWindowBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout btnClose;
    public final android.widget.TextView btnCloseHelp;
    public final androidx.cardview.widget.CardView btnConfirmHelp;
    public final android.widget.LinearLayout btnHelp;
    public final androidx.cardview.widget.CardView cvClose;
    public final androidx.cardview.widget.CardView cvExpand;
    public final androidx.cardview.widget.CardView cvHelp;
    public final androidx.cardview.widget.CardView cvHelpPanel;
    public final androidx.cardview.widget.CardView cvRefresh;
    public final android.widget.LinearLayout ivExpand;
    public final android.widget.LinearLayout llButtonContainer;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvGetWss;
    public final android.widget.TextView tvRefresh;
    public final android.webkit.WebView webview;

    private LayoutKsFloatWindowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, androidx.cardview.widget.CardView p4, android.widget.LinearLayout p5, androidx.cardview.widget.CardView p6, androidx.cardview.widget.CardView p7, androidx.cardview.widget.CardView p8, androidx.cardview.widget.CardView p9, androidx.cardview.widget.CardView p10, android.widget.LinearLayout p11, android.widget.LinearLayout p12, android.widget.TextView p13, android.widget.TextView p14, android.webkit.WebView p15)
    {
        this.rootView = p1;
        this.btnClose = p2;
        this.btnCloseHelp = p3;
        this.btnConfirmHelp = p4;
        this.btnHelp = p5;
        this.cvClose = p6;
        this.cvExpand = p7;
        this.cvHelp = p8;
        this.cvHelpPanel = p9;
        this.cvRefresh = p10;
        this.ivExpand = p11;
        this.llButtonContainer = p12;
        this.tvGetWss = p13;
        this.tvRefresh = p14;
        this.webview = p15;
        return;
    }

    public static com.yunke.live.databinding.LayoutKsFloatWindowBinding bind(android.view.View p19)
    {
        int v1_0 = com.yunke.live.R$id.btnClose;
        android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.live.R$id.btnCloseHelp;
            android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.live.R$id.btnConfirmHelp;
                androidx.cardview.widget.CardView v7_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.live.R$id.btnHelp;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.live.R$id.cvClose;
                        androidx.cardview.widget.CardView v9_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.live.R$id.cvExpand;
                            androidx.cardview.widget.CardView v10_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.live.R$id.cvHelp;
                                androidx.cardview.widget.CardView v11_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.live.R$id.cvHelpPanel;
                                    androidx.cardview.widget.CardView v12_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.live.R$id.cvRefresh;
                                        androidx.cardview.widget.CardView v13_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.live.R$id.ivExpand;
                                            android.widget.LinearLayout v14_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.live.R$id.llButtonContainer;
                                                android.widget.LinearLayout v15_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.live.R$id.tvGetWss;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.live.R$id.tvRefresh;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.live.R$id.webview;
                                                            android.webkit.WebView v18_1 = ((android.webkit.WebView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                            if (v18_1 != null) {
                                                                return new com.yunke.live.databinding.LayoutKsFloatWindowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.live.databinding.LayoutKsFloatWindowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.live.databinding.LayoutKsFloatWindowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.live.databinding.LayoutKsFloatWindowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.live.databinding.LayoutKsFloatWindowBinding v2_1 = p2.inflate(com.yunke.live.R$layout.layout_ks_float_window, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.live.databinding.LayoutKsFloatWindowBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
