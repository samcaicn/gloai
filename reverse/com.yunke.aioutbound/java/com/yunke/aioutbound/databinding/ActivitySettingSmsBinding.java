package com.yunke.aioutbound.databinding;
public final class ActivitySettingSmsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView cateRecyclerView;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.core.widget.NestedScrollView rootView;

    private ActivitySettingSmsBinding(androidx.core.widget.NestedScrollView p1, androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView p3)
    {
        this.rootView = p1;
        this.cateRecyclerView = p2;
        this.recyclerView = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivitySettingSmsBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.ActivitySettingSmsBinding v0_0 = jo3.cateRecyclerView;
        androidx.recyclerview.widget.RecyclerView v1_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.recyclerView;
            androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.ActivitySettingSmsBinding(((androidx.core.widget.NestedScrollView) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivitySettingSmsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivitySettingSmsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivitySettingSmsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivitySettingSmsBinding v2_1 = p2.inflate(ap3.activity_setting_sms, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivitySettingSmsBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.core.widget.NestedScrollView getRoot()
    {
        return this.rootView;
    }
}
