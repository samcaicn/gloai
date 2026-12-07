package com.yunke.aioutbound.databinding;
public final class PopupCustomerFollowAddressBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnCancel;
    public final android.widget.TextView btnSave;
    public final android.widget.EditText etAddress;
    public final android.widget.LinearLayout llLocate;
    public final android.widget.ProgressBar pbLocate;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvLocate;

    private PopupCustomerFollowAddressBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.EditText p4, android.widget.LinearLayout p5, android.widget.ProgressBar p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.btnCancel = p2;
        this.btnSave = p3;
        this.etAddress = p4;
        this.llLocate = p5;
        this.pbLocate = p6;
        this.tvLocate = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerFollowAddressBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.btn_cancel;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.btn_save;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.et_address;
                android.widget.EditText v6_1 = ((android.widget.EditText) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.ll_locate;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.pb_locate;
                        android.widget.ProgressBar v8_1 = ((android.widget.ProgressBar) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tv_locate;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.PopupCustomerFollowAddressBinding(((android.widget.LinearLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerFollowAddressBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupCustomerFollowAddressBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerFollowAddressBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupCustomerFollowAddressBinding v2_1 = p2.inflate(ap3.popup_customer_follow_address, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupCustomerFollowAddressBinding.bind(v2_1);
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
