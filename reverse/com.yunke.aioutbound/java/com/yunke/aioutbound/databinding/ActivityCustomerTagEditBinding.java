package com.yunke.aioutbound.databinding;
public final class ActivityCustomerTagEditBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llQingkongyiyou;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final android.widget.RelativeLayout rootView;

    private ActivityCustomerTagEditBinding(android.widget.RelativeLayout p1, android.widget.LinearLayout p2, androidx.recyclerview.widget.RecyclerView p3)
    {
        this.rootView = p1;
        this.llQingkongyiyou = p2;
        this.recyclerView = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding v0_0 = jo3.ll_qingkongyiyou;
        android.widget.LinearLayout v1_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.recycler_view;
            androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding(((android.widget.RelativeLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding v2_1 = p2.inflate(ap3.activity_customer_tag_edit, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding.bind(v2_1);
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
