package com.yunke.auxiliary.databinding;
public final class DialogReplyRefineBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibDialogClose;
    public final android.widget.ImageView ivOptionRichCheck;
    public final android.widget.ImageView ivOptionSimpleCheck;
    public final android.widget.ImageView ivOptionStandardCheck;
    public final android.widget.LinearLayout layoutOptionRich;
    public final android.widget.LinearLayout layoutOptionSimple;
    public final android.widget.LinearLayout layoutOptionStandard;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvDialogTitle;
    public final android.widget.TextView tvOptionRich;
    public final android.widget.TextView tvOptionSimple;
    public final android.widget.TextView tvOptionStandard;

    private DialogReplyRefineBinding(android.widget.LinearLayout p1, android.widget.ImageButton p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.LinearLayout p6, android.widget.LinearLayout p7, android.widget.LinearLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.ibDialogClose = p2;
        this.ivOptionRichCheck = p3;
        this.ivOptionSimpleCheck = p4;
        this.ivOptionStandardCheck = p5;
        this.layoutOptionRich = p6;
        this.layoutOptionSimple = p7;
        this.layoutOptionStandard = p8;
        this.tvDialogTitle = p9;
        this.tvOptionRich = p10;
        this.tvOptionSimple = p11;
        this.tvOptionStandard = p12;
        return;
    }

    public static com.yunke.auxiliary.databinding.DialogReplyRefineBinding bind(android.view.View p15)
    {
        int v0_0 = com.yunke.auxiliary.R$id.ibDialogClose;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.auxiliary.R$id.ivOptionRichCheck;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.auxiliary.R$id.ivOptionSimpleCheck;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.auxiliary.R$id.ivOptionStandardCheck;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.auxiliary.R$id.layoutOptionRich;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.auxiliary.R$id.layoutOptionSimple;
                            android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.auxiliary.R$id.layoutOptionStandard;
                                android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.auxiliary.R$id.tvDialogTitle;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.auxiliary.R$id.tvOptionRich;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.auxiliary.R$id.tvOptionSimple;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                            if (v13_1 != null) {
                                                v0_0 = com.yunke.auxiliary.R$id.tvOptionStandard;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                                if (v14_1 != null) {
                                                    return new com.yunke.auxiliary.databinding.DialogReplyRefineBinding(((android.widget.LinearLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.auxiliary.databinding.DialogReplyRefineBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.auxiliary.databinding.DialogReplyRefineBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.auxiliary.databinding.DialogReplyRefineBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.auxiliary.databinding.DialogReplyRefineBinding v2_1 = p2.inflate(com.yunke.auxiliary.R$layout.dialog_reply_refine, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.auxiliary.databinding.DialogReplyRefineBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
