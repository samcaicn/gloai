package com.yunke.helper.ui.databinding;
public final class LayoutFunctionNoteBgBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etCommentMessage;
    public final androidx.constraintlayout.widget.Group notGroup;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCommentTitle;
    public final android.widget.TextView tvLoveNot;
    public final android.widget.TextView tvNot;
    public final android.widget.TextView tvNoteHint;

    private LayoutFunctionNoteBgBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, androidx.constraintlayout.widget.Group p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.etCommentMessage = p2;
        this.notGroup = p3;
        this.tvCommentTitle = p4;
        this.tvLoveNot = p5;
        this.tvNot = p6;
        this.tvNoteHint = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionNoteBgBinding bind(android.view.View p10)
    {
        int v0_0 = 2131363050;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363050));
        if (v4_1 != null) {
            v0_0 = 2131364183;
            androidx.constraintlayout.widget.Group v5_0 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364183));
            if (v5_0 != null) {
                v0_0 = 2131365172;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365172));
                if (v6_1 != null) {
                    v0_0 = 2131365503;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365503));
                    if (v7_1 != null) {
                        v0_0 = 2131365616;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365616));
                        if (v8_1 != null) {
                            v0_0 = 2131365625;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365625));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.LayoutFunctionNoteBgBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionNoteBgBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.LayoutFunctionNoteBgBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionNoteBgBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionNoteBgBinding v2_1 = p2.inflate(2131559766, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.LayoutFunctionNoteBgBinding.bind(v2_1);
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
