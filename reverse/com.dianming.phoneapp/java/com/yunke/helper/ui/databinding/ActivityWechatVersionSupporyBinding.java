package com.yunke.helper.ui.databinding;
public final class ActivityWechatVersionSupporyBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clWechat;
    public final androidx.constraintlayout.widget.ConstraintLayout clWework;
    public final android.widget.GridView gridView;
    public final android.widget.GridView gridView2;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvWechat;
    public final android.widget.TextView tvWework;

    private ActivityWechatVersionSupporyBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.GridView p4, android.widget.GridView p5, com.yunke.view.TitlebarUI p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clWechat = p2;
        this.clWework = p3;
        this.gridView = p4;
        this.gridView2 = p5;
        this.titlebar = p6;
        this.tvWechat = p7;
        this.tvWework = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityWechatVersionSupporyBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362751;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362751));
        if (v4_1 != null) {
            v0_0 = 2131362756;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362756));
            if (v5_0 != null) {
                v0_0 = 2131363255;
                android.widget.GridView v6_1 = ((android.widget.GridView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363255));
                if (v6_1 != null) {
                    v0_0 = 2131363256;
                    android.widget.GridView v7_1 = ((android.widget.GridView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363256));
                    if (v7_1 != null) {
                        v0_0 = 2131364893;
                        com.yunke.view.TitlebarUI v8_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364893));
                        if (v8_1 != null) {
                            v0_0 = 2131366143;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366143));
                            if (v9_1 != null) {
                                v0_0 = 2131366156;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366156));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ActivityWechatVersionSupporyBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityWechatVersionSupporyBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityWechatVersionSupporyBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityWechatVersionSupporyBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityWechatVersionSupporyBinding v2_1 = p2.inflate(2131558704, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityWechatVersionSupporyBinding.bind(v2_1);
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
