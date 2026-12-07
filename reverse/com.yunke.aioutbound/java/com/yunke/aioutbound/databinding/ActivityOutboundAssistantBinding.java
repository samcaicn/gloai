package com.yunke.aioutbound.databinding;
public final class ActivityOutboundAssistantBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View dividerBeforeDefaultCall;
    public final android.view.View dividerTwoWayAxb;
    private final androidx.core.widget.NestedScrollView rootView;
    public final android.widget.LinearLayout rowAxb;
    public final android.widget.LinearLayout rowDefaultCall;
    public final android.widget.LinearLayout rowTwoWay;
    public final android.widget.TextView tvAxbStatus;
    public final android.widget.TextView tvDefaultCall;
    public final android.widget.TextView tvHint;
    public final android.widget.TextView tvTwoWayStatus;

    private ActivityOutboundAssistantBinding(androidx.core.widget.NestedScrollView p1, android.view.View p2, android.view.View p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5, android.widget.LinearLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.dividerBeforeDefaultCall = p2;
        this.dividerTwoWayAxb = p3;
        this.rowAxb = p4;
        this.rowDefaultCall = p5;
        this.rowTwoWay = p6;
        this.tvAxbStatus = p7;
        this.tvDefaultCall = p8;
        this.tvHint = p9;
        this.tvTwoWayStatus = p10;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityOutboundAssistantBinding bind(android.view.View p12)
    {
        int v0_0 = jo3.dividerBeforeDefaultCall;
        android.view.View v3 = ww4.a(v0_0, p12);
        if (v3 != null) {
            v0_0 = jo3.dividerTwoWayAxb;
            android.view.View v4 = ww4.a(v0_0, p12);
            if (v4 != null) {
                v0_0 = jo3.rowAxb;
                android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p12));
                if (v5_1 != null) {
                    v0_0 = jo3.rowDefaultCall;
                    android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p12));
                    if (v6_1 != null) {
                        v0_0 = jo3.rowTwoWay;
                        android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p12));
                        if (v7_1 != null) {
                            v0_0 = jo3.tvAxbStatus;
                            android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                            if (v8_1 != null) {
                                v0_0 = jo3.tvDefaultCall;
                                android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                if (v9_1 != null) {
                                    v0_0 = jo3.tvHint;
                                    android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                    if (v10_1 != null) {
                                        v0_0 = jo3.tvTwoWayStatus;
                                        android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                        if (v11_1 != null) {
                                            return new com.yunke.aioutbound.databinding.ActivityOutboundAssistantBinding(((androidx.core.widget.NestedScrollView) p12), v3, v4, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityOutboundAssistantBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityOutboundAssistantBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityOutboundAssistantBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityOutboundAssistantBinding v2_1 = p2.inflate(ap3.activity_outbound_assistant, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityOutboundAssistantBinding.bind(v2_1);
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
