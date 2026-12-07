package com.yunke.aioutbound.databinding;
public final class ViewTaskCallSettingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout callNumLayout;
    public final androidx.constraintlayout.widget.ConstraintLayout callSetting;
    public final androidx.recyclerview.widget.RecyclerView numberRv;
    private final android.widget.LinearLayout rootView;
    public final android.widget.Switch switchCallSetting;
    public final android.widget.TextView tvCallNum;
    public final android.widget.TextView tvCallSetting;
    public final android.widget.TextView tvReplayRules;

    private ViewTaskCallSettingBinding(android.widget.LinearLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.Switch p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.callNumLayout = p2;
        this.callSetting = p3;
        this.numberRv = p4;
        this.switchCallSetting = p5;
        this.tvCallNum = p6;
        this.tvCallSetting = p7;
        this.tvReplayRules = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.callNumLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.callSetting;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.numberRv;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.switchCallSetting;
                    android.widget.Switch v7_1 = ((android.widget.Switch) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvCallNum;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvCallSetting;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvReplayRules;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding(((android.widget.LinearLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding v2_1 = p2.inflate(ap3.view_task_call_setting, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding.bind(v2_1);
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
