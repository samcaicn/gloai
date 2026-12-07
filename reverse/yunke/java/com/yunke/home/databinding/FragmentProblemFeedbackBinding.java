package com.yunke.home.databinding;
public final class FragmentProblemFeedbackBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatButton btn;
    public final android.widget.EditText etContent;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titlebar;
    public final android.widget.TextView tvContent;

    private FragmentProblemFeedbackBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatButton p2, android.widget.EditText p3, com.hjq.bar.TitleBar p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.btn = p2;
        this.etContent = p3;
        this.titlebar = p4;
        this.tvContent = p5;
        return;
    }

    public static com.yunke.home.databinding.FragmentProblemFeedbackBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.btn;
        androidx.appcompat.widget.AppCompatButton v4_1 = ((androidx.appcompat.widget.AppCompatButton) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.et_content;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.titlebar;
                com.hjq.bar.TitleBar v6_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_content;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.FragmentProblemFeedbackBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentProblemFeedbackBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentProblemFeedbackBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentProblemFeedbackBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentProblemFeedbackBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_problem_feedback, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentProblemFeedbackBinding.bind(v2_1);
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
