package com.yunke.helper.ui.databinding;
public final class ActivityRelateCustomerBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.LinearLayout container;
    public final android.widget.ImageView image2;
    public final android.widget.LinearLayout llAddCount;
    public final android.widget.LinearLayout llTop;
    public final android.widget.ImageView rlBg;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView textView26;
    public final android.widget.TextView titleBar;
    public final android.view.View view;

    private ActivityRelateCustomerBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.LinearLayout p3, android.widget.ImageView p4, android.widget.LinearLayout p5, android.widget.LinearLayout p6, android.widget.ImageView p7, android.widget.TextView p8, android.widget.TextView p9, android.view.View p10)
    {
        this.rootView = p1;
        this.btn = p2;
        this.container = p3;
        this.image2 = p4;
        this.llAddCount = p5;
        this.llTop = p6;
        this.rlBg = p7;
        this.textView26 = p8;
        this.titleBar = p9;
        this.view = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityRelateCustomerBinding bind(android.view.View p13)
    {
        int v0_0 = 2131361952;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131363353;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363353));
            if (v6_1 != null) {
                v0_0 = 2131363928;
                android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363928));
                if (v7_1 != null) {
                    v0_0 = 2131364021;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364021));
                    if (v8_1 != null) {
                        v0_0 = 2131364353;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364353));
                        if (v9_1 != null) {
                            v0_0 = 2131364832;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364832));
                            if (v10_1 != null) {
                                v0_0 = 2131364887;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364887));
                                if (v11_1 != null) {
                                    v0_0 = 2131366294;
                                    android.view.View v12 = androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366294);
                                    if (v12 != null) {
                                        return new com.yunke.helper.ui.databinding.ActivityRelateCustomerBinding(((android.widget.LinearLayout) p13), v4_1, ((android.widget.LinearLayout) p13), v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityRelateCustomerBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityRelateCustomerBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityRelateCustomerBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityRelateCustomerBinding v2_1 = p2.inflate(2131558648, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityRelateCustomerBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
