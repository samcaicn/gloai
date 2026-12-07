package com.yunke.helper.ui.databinding;
public final class LayoutFunctionCountBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText editCount;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCountLeft;
    public final android.widget.TextView tvCountSetting;
    public final android.widget.TextView tvCountTitle;
    public final android.widget.TextView tvStartIndexRight;

    private LayoutFunctionCountBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.editCount = p2;
        this.tvCountLeft = p3;
        this.tvCountSetting = p4;
        this.tvCountTitle = p5;
        this.tvStartIndexRight = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionCountBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362969;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362969));
        if (v4_1 != null) {
            v0_0 = 2131365234;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365234));
            if (v5_0 != null) {
                v0_0 = 2131365236;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365236));
                if (v6_1 != null) {
                    v0_0 = 2131365238;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365238));
                    if (v7_1 != null) {
                        v0_0 = 2131365931;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365931));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.LayoutFunctionCountBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionCountBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.LayoutFunctionCountBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionCountBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionCountBinding v2_1 = p2.inflate(2131559762, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.LayoutFunctionCountBinding.bind(v2_1);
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
