package com.yunke.aioutbound.databinding;
public final class PopupCustomerDeleteSeaBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View divider;
    public final android.widget.LinearLayout llTitle;
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvPublicSeaList;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvTitle;

    private PopupCustomerDeleteSeaBinding(android.widget.LinearLayout p1, android.view.View p2, android.widget.LinearLayout p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.divider = p2;
        this.llTitle = p3;
        this.rvPublicSeaList = p4;
        this.tvCancel = p5;
        this.tvConfirm = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerDeleteSeaBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.divider;
        android.view.View v3 = ww4.a(v0_0, p9);
        if (v3 != null) {
            v0_0 = jo3.ll_title;
            android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p9));
            if (v4_1 != null) {
                v0_0 = jo3.rv_public_sea_list;
                androidx.recyclerview.widget.RecyclerView v5_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
                if (v5_1 != null) {
                    v0_0 = jo3.tv_cancel;
                    android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v6_1 != null) {
                        v0_0 = jo3.tv_confirm;
                        android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v7_1 != null) {
                            v0_0 = jo3.tv_title;
                            android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                            if (v8_1 != null) {
                                return new com.yunke.aioutbound.databinding.PopupCustomerDeleteSeaBinding(((android.widget.LinearLayout) p9), v3, v4_1, v5_1, v6_1, v7_1, v8_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerDeleteSeaBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupCustomerDeleteSeaBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerDeleteSeaBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupCustomerDeleteSeaBinding v2_1 = p2.inflate(ap3.popup_customer_delete_sea, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupCustomerDeleteSeaBinding.bind(v2_1);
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
