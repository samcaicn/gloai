package com.yunke.aioutbound.databinding;
public final class PopupCustomerProgressBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView lvList;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvDuoxuanid;
    public final android.widget.TextView tvPopBiaoti;

    private PopupCustomerProgressBinding(android.widget.LinearLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.lvList = p2;
        this.tvDuoxuanid = p3;
        this.tvPopBiaoti = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerProgressBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.PopupCustomerProgressBinding v0_0 = jo3.lv_list;
        androidx.recyclerview.widget.RecyclerView v1_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.tv_duoxuanid;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.tv_pop_biaoti;
                android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.PopupCustomerProgressBinding(((android.widget.LinearLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerProgressBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupCustomerProgressBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerProgressBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupCustomerProgressBinding v2_1 = p2.inflate(ap3.popup_customer_progress, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupCustomerProgressBinding.bind(v2_1);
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
