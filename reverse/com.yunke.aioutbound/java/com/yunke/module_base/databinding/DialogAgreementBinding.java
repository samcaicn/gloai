package com.yunke.module_base.databinding;
public final class DialogAgreementBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView dialogTvConfirm;
    public final androidx.core.widget.NestedScrollView messageLayout;
    public final android.widget.TextView messageTvContent;
    public final android.widget.TextView messageTvTitle;
    private final androidx.cardview.widget.CardView rootView;

    private DialogAgreementBinding(androidx.cardview.widget.CardView p1, android.widget.TextView p2, androidx.core.widget.NestedScrollView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.dialogTvConfirm = p2;
        this.messageLayout = p3;
        this.messageTvContent = p4;
        this.messageTvTitle = p5;
        return;
    }

    public static com.yunke.module_base.databinding.DialogAgreementBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.module_base.R$id.dialog_tv_confirm;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_base.R$id.message_layout;
            androidx.core.widget.NestedScrollView v5_0 = ((androidx.core.widget.NestedScrollView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_base.R$id.message_tv_content;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_base.R$id.message_tv_title;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.module_base.databinding.DialogAgreementBinding(((androidx.cardview.widget.CardView) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_base.databinding.DialogAgreementBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_base.databinding.DialogAgreementBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_base.databinding.DialogAgreementBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_base.databinding.DialogAgreementBinding v2_1 = p2.inflate(com.yunke.module_base.R$layout.dialog_agreement, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_base.databinding.DialogAgreementBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.cardview.widget.CardView getRoot()
    {
        return this.rootView;
    }
}
