package com.yunke.aioutbound.databinding;
public final class ActivityFirmwareBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.RadioButton rbBlue;
    public final android.widget.RadioButton rbWifi;
    public final android.widget.RadioGroup rgSelect;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvStart;
    public final android.widget.TextView tvStatus;
    public final android.widget.TextView tvTips;

    private ActivityFirmwareBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.RadioButton p2, android.widget.RadioButton p3, android.widget.RadioGroup p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.rbBlue = p2;
        this.rbWifi = p3;
        this.rgSelect = p4;
        this.tvStart = p5;
        this.tvStatus = p6;
        this.tvTips = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityFirmwareBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.rbBlue;
        android.widget.RadioButton v4_1 = ((android.widget.RadioButton) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.rbWifi;
            android.widget.RadioButton v5_0 = ((android.widget.RadioButton) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.rgSelect;
                android.widget.RadioGroup v6_1 = ((android.widget.RadioGroup) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.tvStart;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvStatus;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvTips;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ActivityFirmwareBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityFirmwareBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityFirmwareBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityFirmwareBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityFirmwareBinding v2_1 = p2.inflate(ap3.activity_firmware, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityFirmwareBinding.bind(v2_1);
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
