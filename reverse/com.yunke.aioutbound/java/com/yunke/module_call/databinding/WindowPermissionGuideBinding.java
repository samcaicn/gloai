package com.yunke.module_call.databinding;
public final class WindowPermissionGuideBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnAccessibility;
    public final android.widget.TextView btnBluetooth;
    public final android.widget.TextView btnDefaultDialer;
    public final android.widget.TextView btnSkip;
    public final android.widget.LinearLayout layoutBluetoothHint;
    public final android.widget.FrameLayout rootView;
    private final android.widget.FrameLayout rootView_;
    public final android.widget.TextView tvBluetoothHint;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvTitle;

    private WindowPermissionGuideBinding(android.widget.FrameLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.LinearLayout p6, android.widget.FrameLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView_ = p1;
        this.btnAccessibility = p2;
        this.btnBluetooth = p3;
        this.btnDefaultDialer = p4;
        this.btnSkip = p5;
        this.layoutBluetoothHint = p6;
        this.rootView = p7;
        this.tvBluetoothHint = p8;
        this.tvContent = p9;
        this.tvTitle = p10;
        return;
    }

    public static com.yunke.module_call.databinding.WindowPermissionGuideBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.module_call.R$id.btnAccessibility;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.btnBluetooth;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p13));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.btnDefaultDialer;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.btnSkip;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_call.R$id.layoutBluetoothHint;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p13));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.module_call.R$id.tvBluetoothHint;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                            if (v10_1 != null) {
                                v0_0 = com.yunke.module_call.R$id.tvContent;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                if (v11_1 != null) {
                                    v0_0 = com.yunke.module_call.R$id.tvTitle;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p13));
                                    if (v12_1 != null) {
                                        return new com.yunke.module_call.databinding.WindowPermissionGuideBinding(((android.widget.FrameLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, ((android.widget.FrameLayout) p13), v10_1, v11_1, v12_1);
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

    public static com.yunke.module_call.databinding.WindowPermissionGuideBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.WindowPermissionGuideBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.WindowPermissionGuideBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.WindowPermissionGuideBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.window_permission_guide, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.WindowPermissionGuideBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView_;
    }
}
