package com.yunke.helper.ui.databinding;
public final class LayoutFunctionSmallEditBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etSmall;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvSmallEditTitle;

    private LayoutFunctionSmallEditBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.etSmall = p2;
        this.tvSmallEditTitle = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionSmallEditBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionSmallEditBinding v0_0 = 2131363109;
        String v1_2 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363109));
        if (v1_2 != null) {
            v0_0 = 2131365911;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365911));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.LayoutFunctionSmallEditBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionSmallEditBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.LayoutFunctionSmallEditBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionSmallEditBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionSmallEditBinding v2_1 = p2.inflate(2131559767, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.LayoutFunctionSmallEditBinding.bind(v2_1);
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
