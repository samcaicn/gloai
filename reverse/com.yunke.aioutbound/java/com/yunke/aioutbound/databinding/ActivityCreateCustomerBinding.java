package com.yunke.aioutbound.databinding;
public final class ActivityCreateCustomerBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout layoutCompanySection;
    public final android.widget.LinearLayout layoutPersonalSection;
    public final androidx.recyclerview.widget.RecyclerView recyclerCompany;
    public final androidx.recyclerview.widget.RecyclerView recyclerPersonal;
    private final android.widget.LinearLayout rootView;
    public final androidx.appcompat.widget.SwitchCompat switchRequired;

    private ActivityCreateCustomerBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.LinearLayout p3, androidx.recyclerview.widget.RecyclerView p4, androidx.recyclerview.widget.RecyclerView p5, androidx.appcompat.widget.SwitchCompat p6)
    {
        this.rootView = p1;
        this.layoutCompanySection = p2;
        this.layoutPersonalSection = p3;
        this.recyclerCompany = p4;
        this.recyclerPersonal = p5;
        this.switchRequired = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.layoutCompanySection;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.layoutPersonalSection;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.recyclerCompany;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.recyclerPersonal;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.switchRequired;
                        androidx.appcompat.widget.SwitchCompat v8_1 = ((androidx.appcompat.widget.SwitchCompat) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding v2_1 = p2.inflate(ap3.activity_create_customer, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityCreateCustomerBinding.bind(v2_1);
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
