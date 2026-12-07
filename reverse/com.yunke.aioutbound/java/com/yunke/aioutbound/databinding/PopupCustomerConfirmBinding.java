package com.yunke.aioutbound.databinding;
public final class PopupCustomerConfirmBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llCancel;
    public final android.widget.LinearLayout llConfirm;
    public final android.widget.LinearLayout llNowe;
    public final android.widget.TextView llWcancel;
    public final android.widget.LinearLayout llWeichat;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvFuWechat;
    public final android.widget.TextView tvMainWechat;
    public final android.widget.TextView tvTitle;

    private PopupCustomerConfirmBinding(android.widget.RelativeLayout p1, android.widget.LinearLayout p2, android.widget.LinearLayout p3, android.widget.LinearLayout p4, android.widget.TextView p5, android.widget.LinearLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.llCancel = p2;
        this.llConfirm = p3;
        this.llNowe = p4;
        this.llWcancel = p5;
        this.llWeichat = p6;
        this.tvCancel = p7;
        this.tvConfirm = p8;
        this.tvContent = p9;
        this.tvFuWechat = p10;
        this.tvMainWechat = p11;
        this.tvTitle = p12;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerConfirmBinding bind(android.view.View p15)
    {
        int v0_0 = jo3.ll_cancel;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p15));
        if (v4_1 != null) {
            v0_0 = jo3.ll_confirm;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) ww4.a(v0_0, p15));
            if (v5_0 != null) {
                v0_0 = jo3.ll_nowe;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p15));
                if (v6_1 != null) {
                    v0_0 = jo3.ll_wcancel;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                    if (v7_1 != null) {
                        v0_0 = jo3.ll_weichat;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p15));
                        if (v8_1 != null) {
                            v0_0 = jo3.tv_cancel;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                            if (v9_1 != null) {
                                v0_0 = jo3.tv_confirm;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tv_content;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tv_fuWechat;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                        if (v12_1 != null) {
                                            v0_0 = jo3.tv_mainWechat;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                            if (v13_1 != null) {
                                                v0_0 = jo3.tv_title;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                                if (v14_1 != null) {
                                                    return new com.yunke.aioutbound.databinding.PopupCustomerConfirmBinding(((android.widget.RelativeLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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
        mv4.b("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerConfirmBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupCustomerConfirmBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerConfirmBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupCustomerConfirmBinding v2_1 = p2.inflate(ap3.popup_customer_confirm, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupCustomerConfirmBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
