package com.yunke.module_call.databinding;
public final class ActivityInfoExtractSettingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout emptyLayout;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvTip;

    private ActivityInfoExtractSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.emptyLayout = p2;
        this.recyclerView = p3;
        this.tvAdd = p4;
        this.tvTip = p5;
        return;
    }

    public static com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.module_call.R$id.emptyLayout;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.recyclerView;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.tvAdd;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.tvTip;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.activity_info_extract_setting, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ActivityInfoExtractSettingBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
