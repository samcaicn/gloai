package com.yunke.helper.ui.databinding;
public final class DialogKeysReplySyncTipsBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slSync;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvTitle;

    private DialogKeysReplySyncTipsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.slSync = p2;
        this.tvCancel = p3;
        this.tvMessage = p4;
        this.tvTitle = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogKeysReplySyncTipsBinding bind(android.view.View p8)
    {
        int v0_0 = 2131364647;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364647));
        if (v4_1 != null) {
            v0_0 = 2131365114;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365114));
            if (v5_0 != null) {
                v0_0 = 2131365517;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365517));
                if (v6_1 != null) {
                    v0_0 = 2131366050;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366050));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.DialogKeysReplySyncTipsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogKeysReplySyncTipsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogKeysReplySyncTipsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogKeysReplySyncTipsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogKeysReplySyncTipsBinding v2_1 = p2.inflate(2131559109, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogKeysReplySyncTipsBinding.bind(v2_1);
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
