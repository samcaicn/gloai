package com.yunke.aioutbound.databinding;
public final class ActivityCreateTaskBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding callSettingLayout;
    public final androidx.recyclerview.widget.RecyclerView clueRv;
    public final androidx.constraintlayout.widget.ConstraintLayout enableClueFlowLayout;
    public final android.widget.LinearLayout forceTransferLayout;
    public final androidx.constraintlayout.widget.ConstraintLayout ignorePromptLayout;
    public final com.yunke.aioutbound.databinding.ViewCreateTaskEditBinding nameLayout;
    public final com.yunke.aioutbound.databinding.ViewCreateTaskBinding numberLayout;
    public final com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding personalizedLayout;
    public final androidx.recyclerview.widget.RecyclerView phoneRecycler;
    public final android.widget.RadioButton rbAllClueHigh;
    public final android.widget.RadioButton rbAllEmployee;
    public final android.widget.RadioButton rbClueType;
    public final android.widget.RadioButton rbInterestedEmployee;
    public final android.widget.RadioButton rbInterestedHigh;
    public final android.widget.RadioButton rbUnInterestedEmployee;
    public final android.widget.RadioButton rbUnInterestedHigh;
    public final android.widget.RadioGroup rgLayout;
    private final androidx.core.widget.NestedScrollView rootView;
    public final com.yunke.aioutbound.databinding.ViewCreateTaskScheduledBinding scheduledLayout;
    public final android.widget.Switch switchClueFlow;
    public final android.widget.Switch switchForceTransfer;
    public final android.widget.Switch switchIgnorePrompt;
    public final android.widget.TextView tvEnableClueFlowTitle;
    public final android.widget.TextView tvForceTransferDesc;
    public final android.widget.TextView tvForceTransferTitle;
    public final android.widget.TextView tvIgnorePromptTitle;
    public final android.widget.TextView tvRgTitle;
    public final android.widget.TextView tvSelectEmployee;
    public final android.widget.TextView tvSelectHigh;

    private ActivityCreateTaskBinding(androidx.core.widget.NestedScrollView p1, com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding p2, androidx.recyclerview.widget.RecyclerView p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.LinearLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, com.yunke.aioutbound.databinding.ViewCreateTaskEditBinding p7, com.yunke.aioutbound.databinding.ViewCreateTaskBinding p8, com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding p9, androidx.recyclerview.widget.RecyclerView p10, android.widget.RadioButton p11, android.widget.RadioButton p12, android.widget.RadioButton p13, android.widget.RadioButton p14, android.widget.RadioButton p15, android.widget.RadioButton p16, android.widget.RadioButton p17, android.widget.RadioGroup p18, com.yunke.aioutbound.databinding.ViewCreateTaskScheduledBinding p19, android.widget.Switch p20, android.widget.Switch p21, android.widget.Switch p22, android.widget.TextView p23, android.widget.TextView p24, android.widget.TextView p25, android.widget.TextView p26, android.widget.TextView p27, android.widget.TextView p28, android.widget.TextView p29)
    {
        this.rootView = p1;
        this.callSettingLayout = p2;
        this.clueRv = p3;
        this.enableClueFlowLayout = p4;
        this.forceTransferLayout = p5;
        this.ignorePromptLayout = p6;
        this.nameLayout = p7;
        this.numberLayout = p8;
        this.personalizedLayout = p9;
        this.phoneRecycler = p10;
        this.rbAllClueHigh = p11;
        this.rbAllEmployee = p12;
        this.rbClueType = p13;
        this.rbInterestedEmployee = p14;
        this.rbInterestedHigh = p15;
        this.rbUnInterestedEmployee = p16;
        this.rbUnInterestedHigh = p17;
        this.rgLayout = p18;
        this.scheduledLayout = p19;
        this.switchClueFlow = p20;
        this.switchForceTransfer = p21;
        this.switchIgnorePrompt = p22;
        this.tvEnableClueFlowTitle = p23;
        this.tvForceTransferDesc = p24;
        this.tvForceTransferTitle = p25;
        this.tvIgnorePromptTitle = p26;
        this.tvRgTitle = p27;
        this.tvSelectEmployee = p28;
        this.tvSelectHigh = p29;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityCreateTaskBinding bind(android.view.View p33)
    {
        int v1_0 = jo3.callSettingLayout;
        android.view.View v2_14 = ww4.a(v1_0, p33);
        if (v2_14 != null) {
            com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding v5 = com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding.bind(v2_14);
            v1_0 = jo3.clueRv;
            androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p33));
            if (v6_1 != null) {
                v1_0 = jo3.enableClueFlowLayout;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p33));
                if (v7_1 != null) {
                    v1_0 = jo3.forceTransferLayout;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p33));
                    if (v8_1 != null) {
                        v1_0 = jo3.ignorePromptLayout;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p33));
                        if (v9_1 != null) {
                            v1_0 = jo3.nameLayout;
                            android.view.View v2_15 = ww4.a(v1_0, p33);
                            if (v2_15 != null) {
                                com.yunke.aioutbound.databinding.ViewCreateTaskEditBinding v10 = com.yunke.aioutbound.databinding.ViewCreateTaskEditBinding.bind(v2_15);
                                v1_0 = jo3.numberLayout;
                                android.view.View v2_16 = ww4.a(v1_0, p33);
                                if (v2_16 != null) {
                                    com.yunke.aioutbound.databinding.ViewCreateTaskBinding v11 = com.yunke.aioutbound.databinding.ViewCreateTaskBinding.bind(v2_16);
                                    v1_0 = jo3.personalizedLayout;
                                    android.view.View v2_17 = ww4.a(v1_0, p33);
                                    if (v2_17 != null) {
                                        com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding v12 = com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding.bind(v2_17);
                                        v1_0 = jo3.phoneRecycler;
                                        androidx.recyclerview.widget.RecyclerView v13_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p33));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.rbAllClueHigh;
                                            android.widget.RadioButton v14_1 = ((android.widget.RadioButton) ww4.a(v1_0, p33));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.rbAllEmployee;
                                                android.widget.RadioButton v15_1 = ((android.widget.RadioButton) ww4.a(v1_0, p33));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.rbClueType;
                                                    android.widget.RadioButton v16_1 = ((android.widget.RadioButton) ww4.a(v1_0, p33));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.rbInterestedEmployee;
                                                        android.widget.RadioButton v17_1 = ((android.widget.RadioButton) ww4.a(v1_0, p33));
                                                        if (v17_1 != null) {
                                                            v1_0 = jo3.rbInterestedHigh;
                                                            android.widget.RadioButton v18_1 = ((android.widget.RadioButton) ww4.a(v1_0, p33));
                                                            if (v18_1 != null) {
                                                                v1_0 = jo3.rbUnInterestedEmployee;
                                                                android.widget.RadioButton v19_1 = ((android.widget.RadioButton) ww4.a(v1_0, p33));
                                                                if (v19_1 != null) {
                                                                    v1_0 = jo3.rbUnInterestedHigh;
                                                                    android.widget.RadioButton v20_1 = ((android.widget.RadioButton) ww4.a(v1_0, p33));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = jo3.rgLayout;
                                                                        android.widget.RadioGroup v21_1 = ((android.widget.RadioGroup) ww4.a(v1_0, p33));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = jo3.scheduledLayout;
                                                                            android.view.View v2_0 = ww4.a(v1_0, p33);
                                                                            if (v2_0 != null) {
                                                                                com.yunke.aioutbound.databinding.ViewCreateTaskScheduledBinding v22 = com.yunke.aioutbound.databinding.ViewCreateTaskScheduledBinding.bind(v2_0);
                                                                                v1_0 = jo3.switchClueFlow;
                                                                                android.widget.Switch v23_1 = ((android.widget.Switch) ww4.a(v1_0, p33));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = jo3.switchForceTransfer;
                                                                                    android.widget.Switch v24_1 = ((android.widget.Switch) ww4.a(v1_0, p33));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = jo3.switchIgnorePrompt;
                                                                                        android.widget.Switch v25_1 = ((android.widget.Switch) ww4.a(v1_0, p33));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = jo3.tvEnableClueFlowTitle;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) ww4.a(v1_0, p33));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = jo3.tvForceTransferDesc;
                                                                                                android.widget.TextView v27_1 = ((android.widget.TextView) ww4.a(v1_0, p33));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = jo3.tvForceTransferTitle;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) ww4.a(v1_0, p33));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = jo3.tvIgnorePromptTitle;
                                                                                                        android.widget.TextView v29_1 = ((android.widget.TextView) ww4.a(v1_0, p33));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = jo3.tvRgTitle;
                                                                                                            android.widget.TextView v30_1 = ((android.widget.TextView) ww4.a(v1_0, p33));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = jo3.tvSelectEmployee;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) ww4.a(v1_0, p33));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = jo3.tvSelectHigh;
                                                                                                                    android.widget.TextView v32_1 = ((android.widget.TextView) ww4.a(v1_0, p33));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        return new com.yunke.aioutbound.databinding.ActivityCreateTaskBinding(((androidx.core.widget.NestedScrollView) p33), v5, v6_1, v7_1, v8_1, v9_1, v10, v11, v12, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1);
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
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p33.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityCreateTaskBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityCreateTaskBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityCreateTaskBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityCreateTaskBinding v2_1 = p2.inflate(ap3.activity_create_task, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityCreateTaskBinding.bind(v2_1);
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
