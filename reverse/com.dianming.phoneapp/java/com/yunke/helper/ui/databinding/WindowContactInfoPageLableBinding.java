package com.yunke.helper.ui.databinding;
public final class WindowContactInfoPageLableBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.FrameLayout flContainer;
    public final com.zhy.view.flowlayout.TagFlowLayout glLables;
    public final android.widget.LinearLayout llBottom;
    public final android.widget.RadioButton rbCoverToWx;
    public final android.widget.RadioButton rbSyncToWx;
    public final android.widget.RadioGroup rgLabel;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvReset;

    private WindowContactInfoPageLableBinding(android.widget.RelativeLayout p1, android.widget.FrameLayout p2, com.zhy.view.flowlayout.TagFlowLayout p3, android.widget.LinearLayout p4, android.widget.RadioButton p5, android.widget.RadioButton p6, android.widget.RadioGroup p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.flContainer = p2;
        this.glLables = p3;
        this.llBottom = p4;
        this.rbCoverToWx = p5;
        this.rbSyncToWx = p6;
        this.rgLabel = p7;
        this.tvConfirm = p8;
        this.tvReset = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowContactInfoPageLableBinding bind(android.view.View p12)
    {
        int v0_0 = 2131363202;
        android.widget.FrameLayout v4_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363202));
        if (v4_1 != null) {
            v0_0 = 2131363247;
            com.zhy.view.flowlayout.TagFlowLayout v5_0 = ((com.zhy.view.flowlayout.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363247));
            if (v5_0 != null) {
                v0_0 = 2131363941;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363941));
                if (v6_1 != null) {
                    v0_0 = 2131364305;
                    android.widget.RadioButton v7_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364305));
                    if (v7_1 != null) {
                        v0_0 = 2131364316;
                        android.widget.RadioButton v8_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364316));
                        if (v8_1 != null) {
                            v0_0 = 2131364334;
                            android.widget.RadioGroup v9_1 = ((android.widget.RadioGroup) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364334));
                            if (v9_1 != null) {
                                v0_0 = 2131365199;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365199));
                                if (v10_1 != null) {
                                    v0_0 = 2131365789;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365789));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.WindowContactInfoPageLableBinding(((android.widget.RelativeLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowContactInfoPageLableBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowContactInfoPageLableBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowContactInfoPageLableBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowContactInfoPageLableBinding v2_1 = p2.inflate(2131560523, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowContactInfoPageLableBinding.bind(v2_1);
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
