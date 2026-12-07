package com.yunke.aioutbound.databinding;
public final class DialogAiStartDelayBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout customInputLayout;
    public final android.widget.LinearLayout dividerCustom;
    public final android.widget.EditText etCustomSec;
    public final android.widget.LinearLayout presetList;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ScrollView scrollPresets;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvCustomTip;
    public final android.widget.TextView tvSecUnit;
    public final android.widget.TextView tvSubtitle;
    public final android.widget.TextView tvTitle;

    private DialogAiStartDelayBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.LinearLayout p3, android.widget.EditText p4, android.widget.LinearLayout p5, android.widget.ScrollView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.customInputLayout = p2;
        this.dividerCustom = p3;
        this.etCustomSec = p4;
        this.presetList = p5;
        this.scrollPresets = p6;
        this.tvCancel = p7;
        this.tvConfirm = p8;
        this.tvCustomTip = p9;
        this.tvSecUnit = p10;
        this.tvSubtitle = p11;
        this.tvTitle = p12;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogAiStartDelayBinding bind(android.view.View p15)
    {
        int v0_0 = jo3.customInputLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p15));
        if (v4_1 != null) {
            v0_0 = jo3.dividerCustom;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) ww4.a(v0_0, p15));
            if (v5_0 != null) {
                v0_0 = jo3.etCustomSec;
                android.widget.EditText v6_1 = ((android.widget.EditText) ww4.a(v0_0, p15));
                if (v6_1 != null) {
                    v0_0 = jo3.presetList;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p15));
                    if (v7_1 != null) {
                        v0_0 = jo3.scrollPresets;
                        android.widget.ScrollView v8_1 = ((android.widget.ScrollView) ww4.a(v0_0, p15));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvCancel;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvConfirm;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvCustomTip;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tvSecUnit;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                        if (v12_1 != null) {
                                            v0_0 = jo3.tvSubtitle;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                            if (v13_1 != null) {
                                                v0_0 = jo3.tvTitle;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                                if (v14_1 != null) {
                                                    return new com.yunke.aioutbound.databinding.DialogAiStartDelayBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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

    public static com.yunke.aioutbound.databinding.DialogAiStartDelayBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogAiStartDelayBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogAiStartDelayBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogAiStartDelayBinding v2_1 = p2.inflate(ap3.dialog_ai_start_delay, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogAiStartDelayBinding.bind(v2_1);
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
