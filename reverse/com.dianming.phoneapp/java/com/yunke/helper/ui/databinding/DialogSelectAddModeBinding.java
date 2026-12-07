package com.yunke.helper.ui.databinding;
public final class DialogSelectAddModeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView iv1;
    public final android.widget.ImageView iv2;
    public final android.widget.RelativeLayout llAll;
    public final android.widget.RelativeLayout llNoNews;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView textView;
    public final android.widget.TextView textView2;
    public final android.widget.TextView tv2;
    public final android.widget.TextView tvAll;

    private DialogSelectAddModeBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.RelativeLayout p4, android.widget.RelativeLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.iv1 = p2;
        this.iv2 = p3;
        this.llAll = p4;
        this.llNoNews = p5;
        this.textView = p6;
        this.textView2 = p7;
        this.tv2 = p8;
        this.tvAll = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogSelectAddModeBinding bind(android.view.View p12)
    {
        int v0_0 = 2131363396;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363396));
        if (v4_1 != null) {
            v0_0 = 2131363397;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363397));
            if (v5_0 != null) {
                v0_0 = 2131363932;
                android.widget.RelativeLayout v6_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363932));
                if (v6_1 != null) {
                    v0_0 = 2131363995;
                    android.widget.RelativeLayout v7_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363995));
                    if (v7_1 != null) {
                        v0_0 = 2131364822;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364822));
                        if (v8_1 != null) {
                            v0_0 = 2131364828;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364828));
                            if (v9_1 != null) {
                                v0_0 = 2131364950;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131364950));
                                if (v10_1 != null) {
                                    v0_0 = 2131365037;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365037));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.DialogSelectAddModeBinding(((android.widget.RelativeLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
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

    public static com.yunke.helper.ui.databinding.DialogSelectAddModeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogSelectAddModeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogSelectAddModeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogSelectAddModeBinding v2_1 = p2.inflate(2131559130, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogSelectAddModeBinding.bind(v2_1);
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
