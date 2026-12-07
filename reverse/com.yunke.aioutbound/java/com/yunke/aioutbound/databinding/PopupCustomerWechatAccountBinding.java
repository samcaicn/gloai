package com.yunke.aioutbound.databinding;
public final class PopupCustomerWechatAccountBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvList;

    private PopupCustomerWechatAccountBinding(android.widget.LinearLayout p1, androidx.recyclerview.widget.RecyclerView p2)
    {
        this.rootView = p1;
        this.rvList = p2;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerWechatAccountBinding bind(android.view.View p2)
    {
        String v0_0 = jo3.rv_list;
        androidx.recyclerview.widget.RecyclerView v1_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p2));
        if (v1_1 == null) {
            mv4.b("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.PopupCustomerWechatAccountBinding(((android.widget.LinearLayout) p2), v1_1);
        }
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerWechatAccountBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupCustomerWechatAccountBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerWechatAccountBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupCustomerWechatAccountBinding v2_1 = p2.inflate(ap3.popup_customer_wechat_account, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupCustomerWechatAccountBinding.bind(v2_1);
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
