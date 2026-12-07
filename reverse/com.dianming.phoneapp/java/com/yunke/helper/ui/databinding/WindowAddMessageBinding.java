package com.yunke.helper.ui.databinding;
public final class WindowAddMessageBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.ImageView delete;
    public final android.widget.EditText etVerify;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView textView;
    public final android.widget.TextView textView2;
    public final android.widget.TextView textView3;
    public final android.widget.TextView textView4;

    private WindowAddMessageBinding(android.widget.RelativeLayout p1, android.widget.Button p2, android.widget.ImageView p3, android.widget.EditText p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.btn = p2;
        this.delete = p3;
        this.etVerify = p4;
        this.textView = p5;
        this.textView2 = p6;
        this.textView3 = p7;
        this.textView4 = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowAddMessageBinding bind(android.view.View p11)
    {
        int v0_0 = 2131361952;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131362894;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362894));
            if (v5_0 != null) {
                v0_0 = 2131363120;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363120));
                if (v6_1 != null) {
                    v0_0 = 2131364822;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364822));
                    if (v7_1 != null) {
                        v0_0 = 2131364828;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364828));
                        if (v8_1 != null) {
                            v0_0 = 2131364835;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364835));
                            if (v9_1 != null) {
                                v0_0 = 2131364839;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364839));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.WindowAddMessageBinding(((android.widget.RelativeLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowAddMessageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowAddMessageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowAddMessageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowAddMessageBinding v2_1 = p2.inflate(2131560517, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowAddMessageBinding.bind(v2_1);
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
