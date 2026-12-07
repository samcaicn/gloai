package com.yunke.aioutbound.databinding;
public final class ActivityContactGroupBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout layoutBottomAdd;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvAddGroup;

    private ActivityContactGroupBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.layoutBottomAdd = p2;
        this.recyclerView = p3;
        this.tvAddGroup = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityContactGroupBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.ActivityContactGroupBinding v0_0 = jo3.layoutBottomAdd;
        android.widget.LinearLayout v1_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.recyclerView;
            androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.tvAddGroup;
                android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ActivityContactGroupBinding(((android.widget.LinearLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityContactGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityContactGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityContactGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityContactGroupBinding v2_1 = p2.inflate(ap3.activity_contact_group, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityContactGroupBinding.bind(v2_1);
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
