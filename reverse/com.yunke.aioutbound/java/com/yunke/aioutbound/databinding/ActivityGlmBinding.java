package com.yunke.aioutbound.databinding;
public final class ActivityGlmBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btClear;
    public final android.widget.Button btSave;
    public final android.widget.EditText etContent;
    public final android.widget.Switch mSwitch;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvNoSpeakTimeOutSetting;
    public final android.widget.TextView tvNoSpeakTimeOutValue;
    public final android.widget.TextView tvSelect;
    public final android.widget.TextView tvSpeedSetting;
    public final android.widget.TextView tvSpeedValue;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvVoice;

    private ActivityGlmBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.Button p3, android.widget.EditText p4, android.widget.Switch p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.btClear = p2;
        this.btSave = p3;
        this.etContent = p4;
        this.mSwitch = p5;
        this.tvNoSpeakTimeOutSetting = p6;
        this.tvNoSpeakTimeOutValue = p7;
        this.tvSelect = p8;
        this.tvSpeedSetting = p9;
        this.tvSpeedValue = p10;
        this.tvTitle = p11;
        this.tvVoice = p12;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityGlmBinding bind(android.view.View p15)
    {
        int v0_0 = jo3.btClear;
        android.widget.Button v4_1 = ((android.widget.Button) ww4.a(v0_0, p15));
        if (v4_1 != null) {
            v0_0 = jo3.btSave;
            android.widget.Button v5_0 = ((android.widget.Button) ww4.a(v0_0, p15));
            if (v5_0 != null) {
                v0_0 = jo3.etContent;
                android.widget.EditText v6_1 = ((android.widget.EditText) ww4.a(v0_0, p15));
                if (v6_1 != null) {
                    v0_0 = jo3.mSwitch;
                    android.widget.Switch v7_1 = ((android.widget.Switch) ww4.a(v0_0, p15));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvNoSpeakTimeOutSetting;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvNoSpeakTimeOutValue;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvSelect;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvSpeedSetting;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tvSpeedValue;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                        if (v12_1 != null) {
                                            v0_0 = jo3.tvTitle;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                            if (v13_1 != null) {
                                                v0_0 = jo3.tvVoice;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                                if (v14_1 != null) {
                                                    return new com.yunke.aioutbound.databinding.ActivityGlmBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityGlmBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityGlmBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityGlmBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityGlmBinding v2_1 = p2.inflate(ap3.activity_glm, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityGlmBinding.bind(v2_1);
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
