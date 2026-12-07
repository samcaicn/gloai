package com.yunke.helper.ui.databinding;
public final class ActivityProblemFeedbackBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.EditText etContent;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titlebar;
    public final android.widget.TextView tvContent;

    private ActivityProblemFeedbackBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.EditText p3, com.hjq.bar.TitleBar p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.btn = p2;
        this.etContent = p3;
        this.titlebar = p4;
        this.tvContent = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityProblemFeedbackBinding bind(android.view.View p8)
    {
        int v0_0 = 2131361952;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131363054;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363054));
            if (v5_0 != null) {
                v0_0 = 2131364893;
                com.hjq.bar.TitleBar v6_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364893));
                if (v6_1 != null) {
                    v0_0 = 2131365207;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365207));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ActivityProblemFeedbackBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityProblemFeedbackBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityProblemFeedbackBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityProblemFeedbackBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityProblemFeedbackBinding v2_1 = p2.inflate(2131558636, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityProblemFeedbackBinding.bind(v2_1);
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
