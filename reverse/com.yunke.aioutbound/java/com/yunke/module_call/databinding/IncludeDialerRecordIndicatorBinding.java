package com.yunke.module_call.databinding;
public final class IncludeDialerRecordIndicatorBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout dialerRecordIndicator;
    public final android.widget.TextView recordDuration;
    public final android.widget.TextView recordLabel;
    public final com.yunke.lib_call.dialer.widget.AudioLevelBar recordLevelDown;
    public final com.yunke.lib_call.dialer.widget.AudioLevelBar recordLevelUp;
    public final android.view.View recordPulseDot;
    private final android.widget.LinearLayout rootView;

    private IncludeDialerRecordIndicatorBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.widget.TextView p4, com.yunke.lib_call.dialer.widget.AudioLevelBar p5, com.yunke.lib_call.dialer.widget.AudioLevelBar p6, android.view.View p7)
    {
        this.rootView = p1;
        this.dialerRecordIndicator = p2;
        this.recordDuration = p3;
        this.recordLabel = p4;
        this.recordLevelDown = p5;
        this.recordLevelUp = p6;
        this.recordPulseDot = p7;
        return;
    }

    public static com.yunke.module_call.databinding.IncludeDialerRecordIndicatorBinding bind(android.view.View p8)
    {
        com.yunke.module_call.databinding.IncludeDialerRecordIndicatorBinding v0_0 = com.yunke.module_call.R$id.record_duration;
        android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
        if (v3_1 != null) {
            v0_0 = com.yunke.module_call.R$id.record_label;
            android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v4_1 != null) {
                v0_0 = com.yunke.module_call.R$id.record_level_down;
                com.yunke.lib_call.dialer.widget.AudioLevelBar v5_1 = ((com.yunke.lib_call.dialer.widget.AudioLevelBar) ww4.a(v0_0, p8));
                if (v5_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.record_level_up;
                    com.yunke.lib_call.dialer.widget.AudioLevelBar v6_1 = ((com.yunke.lib_call.dialer.widget.AudioLevelBar) ww4.a(v0_0, p8));
                    if (v6_1 != null) {
                        v0_0 = com.yunke.module_call.R$id.record_pulse_dot;
                        android.view.View v7 = ww4.a(v0_0, p8);
                        if (v7 != null) {
                            return new com.yunke.module_call.databinding.IncludeDialerRecordIndicatorBinding(((android.widget.LinearLayout) p8), ((android.widget.LinearLayout) p8), v3_1, v4_1, v5_1, v6_1, v7);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.IncludeDialerRecordIndicatorBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.IncludeDialerRecordIndicatorBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.IncludeDialerRecordIndicatorBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.IncludeDialerRecordIndicatorBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.include_dialer_record_indicator, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.IncludeDialerRecordIndicatorBinding.bind(v2_1);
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
