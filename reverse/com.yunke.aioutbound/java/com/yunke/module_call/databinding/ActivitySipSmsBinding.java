package com.yunke.module_call.databinding;
public final class ActivitySipSmsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnCompose;
    public final android.widget.LinearLayout emptyView;
    public final android.widget.ImageView ivBack;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvSipTag;

    private ActivitySipSmsBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.LinearLayout p3, android.widget.ImageView p4, androidx.recyclerview.widget.RecyclerView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.btnCompose = p2;
        this.emptyView = p3;
        this.ivBack = p4;
        this.recyclerView = p5;
        this.tvSipTag = p6;
        return;
    }

    public static com.yunke.module_call.databinding.ActivitySipSmsBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.module_call.R$id.btnCompose;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.emptyView;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.ivBack;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.recyclerView;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_call.R$id.tvSipTag;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.module_call.databinding.ActivitySipSmsBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.ActivitySipSmsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ActivitySipSmsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ActivitySipSmsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ActivitySipSmsBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.activity_sip_sms, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ActivitySipSmsBinding.bind(v2_1);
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
