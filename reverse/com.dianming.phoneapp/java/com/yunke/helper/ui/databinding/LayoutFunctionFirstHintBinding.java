package com.yunke.helper.ui.databinding;
public final class LayoutFunctionFirstHintBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.switchButton.SwitchButton swFirst;
    public final android.widget.TextView tvFirstHint;
    public final android.widget.TextView tvFirstTitle;

    private LayoutFunctionFirstHintBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.view.switchButton.SwitchButton p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.swFirst = p2;
        this.tvFirstHint = p3;
        this.tvFirstTitle = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionFirstHintBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionFirstHintBinding v0_0 = 2131364733;
        String v1_2 = ((com.yunke.view.switchButton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364733));
        if (v1_2 != null) {
            v0_0 = 2131365337;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365337));
            if (v2_1 != null) {
                v0_0 = 2131365338;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365338));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.LayoutFunctionFirstHintBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionFirstHintBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.LayoutFunctionFirstHintBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionFirstHintBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionFirstHintBinding v2_1 = p2.inflate(2131559764, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.LayoutFunctionFirstHintBinding.bind(v2_1);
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
