package com.yunke.aioutbound.databinding;
public final class LayoutSipBridgeStatusBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.Switch switchFromCaller;
    public final android.widget.TextView tvBridgeAccount;
    public final android.widget.TextView tvBridgeAgent;
    public final android.widget.TextView tvBridgeDomain;
    public final android.widget.TextView tvBridgeHint;
    public final android.widget.TextView tvBridgeRegistration;
    public final android.widget.TextView tvBridgeServer;
    public final android.widget.TextView tvBridgeSession;
    public final android.widget.TextView tvBridgeTitle;

    private LayoutSipBridgeStatusBinding(android.widget.LinearLayout p1, android.widget.Switch p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.switchFromCaller = p2;
        this.tvBridgeAccount = p3;
        this.tvBridgeAgent = p4;
        this.tvBridgeDomain = p5;
        this.tvBridgeHint = p6;
        this.tvBridgeRegistration = p7;
        this.tvBridgeServer = p8;
        this.tvBridgeSession = p9;
        this.tvBridgeTitle = p10;
        return;
    }

    public static com.yunke.aioutbound.databinding.LayoutSipBridgeStatusBinding bind(android.view.View p13)
    {
        int v0_0 = jo3.switchFromCaller;
        android.widget.Switch v4_1 = ((android.widget.Switch) ww4.a(v0_0, p13));
        if (v4_1 != null) {
            v0_0 = jo3.tvBridgeAccount;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p13));
            if (v5_0 != null) {
                v0_0 = jo3.tvBridgeAgent;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                if (v6_1 != null) {
                    v0_0 = jo3.tvBridgeDomain;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvBridgeHint;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvBridgeRegistration;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvBridgeServer;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvBridgeSession;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tvBridgeTitle;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                        if (v12_1 != null) {
                                            return new com.yunke.aioutbound.databinding.LayoutSipBridgeStatusBinding(((android.widget.LinearLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.LayoutSipBridgeStatusBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.LayoutSipBridgeStatusBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.LayoutSipBridgeStatusBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.LayoutSipBridgeStatusBinding v2_1 = p2.inflate(ap3.layout_sip_bridge_status, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.LayoutSipBridgeStatusBinding.bind(v2_1);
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
