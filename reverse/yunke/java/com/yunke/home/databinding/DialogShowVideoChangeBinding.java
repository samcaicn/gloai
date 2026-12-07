package com.yunke.home.databinding;
public final class DialogShowVideoChangeBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvChangeName;
    public final android.widget.TextView tvDel;
    public final android.view.View vLine01;
    public final android.view.View vLine02;

    private DialogShowVideoChangeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.view.View p5, android.view.View p6)
    {
        this.rootView = p1;
        this.tvCancel = p2;
        this.tvChangeName = p3;
        this.tvDel = p4;
        this.vLine01 = p5;
        this.vLine02 = p6;
        return;
    }

    public static com.yunke.home.databinding.DialogShowVideoChangeBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.home.R$id.tv_cancel;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.tv_change_name;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tv_del;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.v_line_01;
                    android.view.View v7 = androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0);
                    if (v7 != null) {
                        v0_0 = com.yunke.home.R$id.v_line_02;
                        android.view.View v8 = androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0);
                        if (v8 != null) {
                            return new com.yunke.home.databinding.DialogShowVideoChangeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7, v8);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogShowVideoChangeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogShowVideoChangeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogShowVideoChangeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogShowVideoChangeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_show_video_change, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogShowVideoChangeBinding.bind(v2_1);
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
