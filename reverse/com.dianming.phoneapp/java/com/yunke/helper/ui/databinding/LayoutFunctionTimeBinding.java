package com.yunke.helper.ui.databinding;
public final class LayoutFunctionTimeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText editTime;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTimeLeft;
    public final android.widget.TextView tvTimeRight;
    public final android.widget.TextView tvTimeSetting;
    public final android.widget.TextView tvTimeTitle;

    private LayoutFunctionTimeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.editTime = p2;
        this.tvTimeLeft = p3;
        this.tvTimeRight = p4;
        this.tvTimeSetting = p5;
        this.tvTimeTitle = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362995;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362995));
        if (v4_1 != null) {
            v0_0 = 2131366037;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366037));
            if (v5_0 != null) {
                v0_0 = 2131366040;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366040));
                if (v6_1 != null) {
                    v0_0 = 2131366041;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366041));
                    if (v7_1 != null) {
                        v0_0 = 2131366044;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366044));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding v2_1 = p2.inflate(2131559770, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding.bind(v2_1);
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
