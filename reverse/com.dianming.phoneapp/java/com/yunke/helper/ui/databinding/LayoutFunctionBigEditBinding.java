package com.yunke.helper.ui.databinding;
public final class LayoutFunctionBigEditBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etBigMessage;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvBigEditHint;
    public final android.widget.TextView tvBigEditTitle;

    private LayoutFunctionBigEditBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.etBigMessage = p2;
        this.tvBigEditHint = p3;
        this.tvBigEditTitle = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding v0_0 = 2131363043;
        String v1_2 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363043));
        if (v1_2 != null) {
            v0_0 = 2131365092;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365092));
            if (v2_1 != null) {
                v0_0 = 2131365093;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365093));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding v2_1 = p2.inflate(2131559760, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding.bind(v2_1);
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
