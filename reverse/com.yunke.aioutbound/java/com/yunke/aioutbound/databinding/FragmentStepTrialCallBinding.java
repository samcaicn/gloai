package com.yunke.aioutbound.databinding;
public final class FragmentStepTrialCallBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnCall;
    public final android.widget.TextView btnConnectBle;
    public final android.widget.LinearLayout connectedLayout;
    public final android.widget.LinearLayout disconnectedLayout;
    public final android.widget.EditText etPhone;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvSubtitle;

    private FragmentStepTrialCallBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5, android.widget.EditText p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.btnCall = p2;
        this.btnConnectBle = p3;
        this.connectedLayout = p4;
        this.disconnectedLayout = p5;
        this.etPhone = p6;
        this.tvSubtitle = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.FragmentStepTrialCallBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.btnCall;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.btnConnectBle;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.connectedLayout;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.disconnectedLayout;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.etPhone;
                        android.widget.EditText v8_1 = ((android.widget.EditText) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvSubtitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.FragmentStepTrialCallBinding(((android.widget.LinearLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.FragmentStepTrialCallBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.FragmentStepTrialCallBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.FragmentStepTrialCallBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.FragmentStepTrialCallBinding v2_1 = p2.inflate(ap3.fragment_step_trial_call, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.FragmentStepTrialCallBinding.bind(v2_1);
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
