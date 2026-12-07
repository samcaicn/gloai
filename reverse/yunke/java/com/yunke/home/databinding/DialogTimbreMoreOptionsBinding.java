package com.yunke.home.databinding;
public final class DialogTimbreMoreOptionsBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvClone;
    public final android.widget.TextView tvModifyName;
    public final android.view.View vLine01;

    private DialogTimbreMoreOptionsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.view.View p4)
    {
        this.rootView = p1;
        this.tvClone = p2;
        this.tvModifyName = p3;
        this.vLine01 = p4;
        return;
    }

    public static com.yunke.home.databinding.DialogTimbreMoreOptionsBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.DialogTimbreMoreOptionsBinding v0_0 = com.yunke.home.R$id.tv_clone;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tv_modify_name;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.v_line_01;
                android.view.View v3 = androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0);
                if (v3 != null) {
                    return new com.yunke.home.databinding.DialogTimbreMoreOptionsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogTimbreMoreOptionsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogTimbreMoreOptionsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogTimbreMoreOptionsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogTimbreMoreOptionsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_timbre_more_options, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogTimbreMoreOptionsBinding.bind(v2_1);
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
