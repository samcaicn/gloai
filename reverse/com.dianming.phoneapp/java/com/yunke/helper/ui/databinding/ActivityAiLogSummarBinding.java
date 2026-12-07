package com.yunke.helper.ui.databinding;
public final class ActivityAiLogSummarBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.fragment.app.FragmentContainerView fragmentContainer;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;

    private ActivityAiLogSummarBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.fragment.app.FragmentContainerView p2, com.hjq.bar.TitleBar p3)
    {
        this.rootView = p1;
        this.fragmentContainer = p2;
        this.titleBar = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAiLogSummarBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ActivityAiLogSummarBinding v0_0 = 2131363228;
        String v1_2 = ((androidx.fragment.app.FragmentContainerView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363228));
        if (v1_2 != null) {
            v0_0 = 2131364887;
            com.hjq.bar.TitleBar v2_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364887));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ActivityAiLogSummarBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAiLogSummarBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAiLogSummarBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAiLogSummarBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAiLogSummarBinding v2_1 = p2.inflate(2131558473, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAiLogSummarBinding.bind(v2_1);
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
