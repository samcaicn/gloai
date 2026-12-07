package com.yunke.module_call.databinding;
public final class ItemSipSmsBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvDirection;
    public final android.widget.TextView tvPeer;
    public final android.widget.TextView tvState;
    public final android.widget.TextView tvTime;

    private ItemSipSmsBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.tvContent = p2;
        this.tvDirection = p3;
        this.tvPeer = p4;
        this.tvState = p5;
        this.tvTime = p6;
        return;
    }

    public static com.yunke.module_call.databinding.ItemSipSmsBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.module_call.R$id.tvContent;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.tvDirection;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.tvPeer;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.tvState;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_call.R$id.tvTime;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.module_call.databinding.ItemSipSmsBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.ItemSipSmsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ItemSipSmsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ItemSipSmsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ItemSipSmsBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.item_sip_sms, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ItemSipSmsBinding.bind(v2_1);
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
