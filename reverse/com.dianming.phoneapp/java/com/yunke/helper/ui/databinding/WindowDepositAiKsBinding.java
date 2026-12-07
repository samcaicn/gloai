package com.yunke.helper.ui.databinding;
public final class WindowDepositAiKsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.Guideline guideline20;
    public final android.widget.ImageView ivTopBg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvSuspendClosed;

    private WindowDepositAiKsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.Guideline p2, android.widget.ImageView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.guideline20 = p2;
        this.ivTopBg = p3;
        this.tvSuspendClosed = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowDepositAiKsBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.WindowDepositAiKsBinding v0_0 = 2131363316;
        String v1_2 = ((androidx.constraintlayout.widget.Guideline) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363316));
        if (v1_2 != null) {
            v0_0 = 2131363809;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363809));
            if (v2_1 != null) {
                v0_0 = 2131365951;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365951));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.WindowDepositAiKsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowDepositAiKsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowDepositAiKsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowDepositAiKsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowDepositAiKsBinding v2_1 = p2.inflate(2131560526, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowDepositAiKsBinding.bind(v2_1);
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
