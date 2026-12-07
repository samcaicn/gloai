package com.yunke.aioutbound.databinding;
public final class ItemProvDeviceBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivSignal;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvAddr;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvRssi;

    private ItemProvDeviceBinding(android.widget.LinearLayout p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivSignal = p2;
        this.tvAddr = p3;
        this.tvName = p4;
        this.tvRssi = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemProvDeviceBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.ivSignal;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.tvAddr;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tvName;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvRssi;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemProvDeviceBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemProvDeviceBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemProvDeviceBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemProvDeviceBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemProvDeviceBinding v2_1 = p2.inflate(ap3.item_prov_device, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemProvDeviceBinding.bind(v2_1);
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
