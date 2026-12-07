package com.yunke.aioutbound.databinding;
public final class ActivityProvisioningBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout btnScan;
    public final android.widget.LinearLayout llEmpty;
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvDevices;
    public final android.widget.TextView tvEmptyHint;
    public final android.widget.TextView tvState;

    private ActivityProvisioningBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.LinearLayout p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.btnScan = p2;
        this.llEmpty = p3;
        this.rvDevices = p4;
        this.tvEmptyHint = p5;
        this.tvState = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityProvisioningBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.btnScan;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.llEmpty;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.rvDevices;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvEmptyHint;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvState;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ActivityProvisioningBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityProvisioningBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityProvisioningBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityProvisioningBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityProvisioningBinding v2_1 = p2.inflate(ap3.activity_provisioning, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityProvisioningBinding.bind(v2_1);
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
