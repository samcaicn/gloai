package com.yunke.aioutbound.databinding;
public final class DialogDefaultOutboundCallBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llItems;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvTitle;

    private DialogDefaultOutboundCallBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.llItems = p2;
        this.tvCancel = p3;
        this.tvConfirm = p4;
        this.tvTitle = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogDefaultOutboundCallBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.ll_items;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.tv_cancel;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tv_confirm;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tv_title;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.DialogDefaultOutboundCallBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogDefaultOutboundCallBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogDefaultOutboundCallBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogDefaultOutboundCallBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogDefaultOutboundCallBinding v2_1 = p2.inflate(ap3.dialog_default_outbound_call, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogDefaultOutboundCallBinding.bind(v2_1);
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
