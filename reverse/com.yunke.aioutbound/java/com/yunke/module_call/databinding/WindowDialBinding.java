package com.yunke.module_call.databinding;
public final class WindowDialBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.FrameLayout rootView;
    public final android.widget.TextView tvArea;
    public final android.widget.TextView tvBack;
    public final android.widget.TextView tvHangUp;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPhoneNum;
    public final android.widget.TextView tvRiskWarning;
    public final android.widget.TextView tvStatus;
    public final android.widget.TextView tvTips;

    private WindowDialBinding(android.widget.FrameLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.tvArea = p2;
        this.tvBack = p3;
        this.tvHangUp = p4;
        this.tvName = p5;
        this.tvPhoneNum = p6;
        this.tvRiskWarning = p7;
        this.tvStatus = p8;
        this.tvTips = p9;
        return;
    }

    public static com.yunke.module_call.databinding.WindowDialBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.module_call.R$id.tvArea;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.tvBack;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.tvHangUp;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.tvName;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_call.R$id.tvPhoneNum;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.module_call.R$id.tvRiskWarning;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.module_call.R$id.tvStatus;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.module_call.R$id.tvTips;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                    if (v11_1 != null) {
                                        return new com.yunke.module_call.databinding.WindowDialBinding(((android.widget.FrameLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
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

    public static com.yunke.module_call.databinding.WindowDialBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.WindowDialBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.WindowDialBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.WindowDialBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.window_dial, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.WindowDialBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
