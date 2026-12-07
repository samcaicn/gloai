package com.yunke.helper.ui.databinding;
public final class ItemNewTaskLabelBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;

    private ItemNewTaskLabelBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.tvName = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemNewTaskLabelBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ItemNewTaskLabelBinding v0_0 = 2131362078;
        String v1_2 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131362078));
        if (v1_2 != null) {
            v0_0 = 2131365595;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131365595));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ItemNewTaskLabelBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemNewTaskLabelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemNewTaskLabelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemNewTaskLabelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemNewTaskLabelBinding v2_1 = p2.inflate(2131559684, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemNewTaskLabelBinding.bind(v2_1);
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
