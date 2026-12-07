package com.yunke.helper.ui.databinding;
public final class DialogPasswordSettingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText edit;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvSave;
    public final android.widget.TextView tvTitle;
    public final android.view.View viewLine;

    private DialogPasswordSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.view.View p6)
    {
        this.rootView = p1;
        this.edit = p2;
        this.tvCancel = p3;
        this.tvSave = p4;
        this.tvTitle = p5;
        this.viewLine = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogPasswordSettingBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362946;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362946));
        if (v4_1 != null) {
            v0_0 = 2131365114;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365114));
            if (v5_0 != null) {
                v0_0 = 2131365816;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365816));
                if (v6_1 != null) {
                    v0_0 = 2131366050;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366050));
                    if (v7_1 != null) {
                        v0_0 = 2131366316;
                        android.view.View v8 = androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366316);
                        if (v8 != null) {
                            return new com.yunke.helper.ui.databinding.DialogPasswordSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogPasswordSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogPasswordSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogPasswordSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogPasswordSettingBinding v2_1 = p2.inflate(2131559125, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogPasswordSettingBinding.bind(v2_1);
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
