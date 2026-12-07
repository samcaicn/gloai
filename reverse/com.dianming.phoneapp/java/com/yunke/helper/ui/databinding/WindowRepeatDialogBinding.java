package com.yunke.helper.ui.databinding;
public final class WindowRepeatDialogBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clRemind;
    public final androidx.constraintlayout.widget.ConstraintLayout container;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvEnsure;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvTitle;

    private WindowRepeatDialogBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clRemind = p2;
        this.container = p3;
        this.tvCancel = p4;
        this.tvConfirm = p5;
        this.tvEnsure = p6;
        this.tvMessage = p7;
        this.tvTitle = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowRepeatDialogBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362582;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362582));
        if (v4_1 != null) {
            v0_0 = 2131362831;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362831));
            if (v5_0 != null) {
                v0_0 = 2131365114;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365114));
                if (v6_1 != null) {
                    v0_0 = 2131365199;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365199));
                    if (v7_1 != null) {
                        v0_0 = 2131365312;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365312));
                        if (v8_1 != null) {
                            v0_0 = 2131365517;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365517));
                            if (v9_1 != null) {
                                v0_0 = 2131366050;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366050));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.WindowRepeatDialogBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowRepeatDialogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowRepeatDialogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowRepeatDialogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowRepeatDialogBinding v2_1 = p2.inflate(2131560549, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowRepeatDialogBinding.bind(v2_1);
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
