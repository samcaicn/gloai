package com.yunke.helper.ui.databinding;
public final class DialogAiNumberIcalEmploiyeesBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivTop;
    public final android.view.View line;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout slBtn;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvSuperiorClosed;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvTouch;

    private DialogAiNumberIcalEmploiyeesBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.view.View p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.ivTop = p2;
        this.line = p3;
        this.slBtn = p4;
        this.tvMessage = p5;
        this.tvSuperiorClosed = p6;
        this.tvTitle = p7;
        this.tvTouch = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogAiNumberIcalEmploiyeesBinding bind(android.view.View p11)
    {
        int v0_0 = 2131363808;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363808));
        if (v4_1 != null) {
            v0_0 = 2131363907;
            android.view.View v5 = androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363907);
            if (v5 != null) {
                v0_0 = 2131364582;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364582));
                if (v6_1 != null) {
                    v0_0 = 2131365517;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365517));
                    if (v7_1 != null) {
                        v0_0 = 2131365950;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365950));
                        if (v8_1 != null) {
                            v0_0 = 2131366050;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366050));
                            if (v9_1 != null) {
                                v0_0 = 2131366088;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366088));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.DialogAiNumberIcalEmploiyeesBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogAiNumberIcalEmploiyeesBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogAiNumberIcalEmploiyeesBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogAiNumberIcalEmploiyeesBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogAiNumberIcalEmploiyeesBinding v2_1 = p2.inflate(2131559081, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogAiNumberIcalEmploiyeesBinding.bind(v2_1);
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
