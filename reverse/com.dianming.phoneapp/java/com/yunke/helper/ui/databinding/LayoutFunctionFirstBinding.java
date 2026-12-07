package com.yunke.helper.ui.databinding;
public final class LayoutFunctionFirstBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.switchButton.SwitchButton swFirstBtn;
    public final android.widget.TextView tvFirstTitle;

    private LayoutFunctionFirstBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.view.switchButton.SwitchButton p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.swFirstBtn = p2;
        this.tvFirstTitle = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionFirstBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionFirstBinding v0_0 = 2131364734;
        String v1_2 = ((com.yunke.view.switchButton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131364734));
        if (v1_2 != null) {
            v0_0 = 2131365338;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365338));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.LayoutFunctionFirstBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionFirstBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.LayoutFunctionFirstBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionFirstBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionFirstBinding v2_1 = p2.inflate(2131559763, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.LayoutFunctionFirstBinding.bind(v2_1);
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
