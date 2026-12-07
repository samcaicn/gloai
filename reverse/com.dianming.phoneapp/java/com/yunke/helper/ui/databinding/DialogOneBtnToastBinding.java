package com.yunke.helper.ui.databinding;
public final class DialogOneBtnToastBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivTop;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout slBtn;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvTouch;

    private DialogOneBtnToastBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ivTop = p2;
        this.slBtn = p3;
        this.tvMessage = p4;
        this.tvTitle = p5;
        this.tvTouch = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogOneBtnToastBinding bind(android.view.View p9)
    {
        int v0_0 = 2131363808;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363808));
        if (v4_1 != null) {
            v0_0 = 2131364582;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364582));
            if (v5_0 != null) {
                v0_0 = 2131365517;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365517));
                if (v6_1 != null) {
                    v0_0 = 2131366050;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366050));
                    if (v7_1 != null) {
                        v0_0 = 2131366088;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366088));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.DialogOneBtnToastBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogOneBtnToastBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogOneBtnToastBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogOneBtnToastBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogOneBtnToastBinding v2_1 = p2.inflate(2131559123, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogOneBtnToastBinding.bind(v2_1);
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
