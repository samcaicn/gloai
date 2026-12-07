package com.yunke.aioutbound.databinding;
public final class ActivityTaskEditBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding callSettingLayout;
    public final androidx.recyclerview.widget.RecyclerView clueRv;
    public final androidx.constraintlayout.widget.ConstraintLayout enableClueFlowLayout;
    public final android.widget.LinearLayout forceTransferLayout;
    public final com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding personalizedLayout;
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
    public final android.widget.TextView tvEnableClueFlowTitle;
    public final android.widget.TextView tvForceTransferDesc;
    public final android.widget.TextView tvForceTransferTitle;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvNameValue;
    public final android.widget.TextView tvNumberSource;
    public final android.widget.TextView tvRgTitle;
    public final android.widget.TextView tvSelectEmployee;
    public final android.widget.TextView tvSelectHigh;
    public final android.widget.TextView tvSourceValue;

    private ActivityTaskEditBinding(androidx.core.widget.NestedScrollView p1, com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding p2, androidx.recyclerview.widget.RecyclerView p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.LinearLayout p5, com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding p6, android.widget.RadioButton p7, android.widget.RadioButton p8, android.widget.RadioButton p9, android.widget.RadioButton p10, android.widget.RadioButton p11, android.widget.RadioButton p12, android.widget.RadioButton p13, android.widget.RadioGroup p14, com.yunke.aioutbound.databinding.ViewCreateTaskScheduledBinding p15, android.widget.Switch p16, android.widget.Switch p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.widget.TextView p23, android.widget.TextView p24, android.widget.TextView p25, android.widget.TextView p26, android.widget.TextView p27)
    {
        this.rootView = p1;
        this.callSettingLayout = p2;
        this.clueRv = p3;
        this.enableClueFlowLayout = p4;
        this.forceTransferLayout = p5;
        this.personalizedLayout = p6;
        this.rbAllClueHigh = p7;
        this.rbAllEmployee = p8;
        this.rbClueType = p9;
        this.rbInterestedEmployee = p10;
        this.rbInterestedHigh = p11;
        this.rbUnInterestedEmployee = p12;
        this.rbUnInterestedHigh = p13;
        this.rgLayout = p14;
        this.scheduledLayout = p15;
        this.switchClueFlow = p16;
        this.switchForceTransfer = p17;
        this.tvEnableClueFlowTitle = p18;
        this.tvForceTransferDesc = p19;
        this.tvForceTransferTitle = p20;
        this.tvName = p21;
        this.tvNameValue = p22;
        this.tvNumberSource = p23;
        this.tvRgTitle = p24;
        this.tvSelectEmployee = p25;
        this.tvSelectHigh = p26;
        this.tvSourceValue = p27;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityTaskEditBinding bind(android.view.View p31)
    {
        int v1_0 = jo3.callSettingLayout;
        android.view.View v2_12 = ww4.a(v1_0, p31);
        if (v2_12 != null) {
            com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding v5 = com.yunke.aioutbound.databinding.ViewTaskCallSettingBinding.bind(v2_12);
            v1_0 = jo3.clueRv;
            androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p31));
            if (v6_1 != null) {
                v1_0 = jo3.enableClueFlowLayout;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p31));
                if (v7_1 != null) {
                    v1_0 = jo3.forceTransferLayout;
                    android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p31));
                    if (v8_1 != null) {
                        v1_0 = jo3.personalizedLayout;
                        android.view.View v2_11 = ww4.a(v1_0, p31);
                        if (v2_11 != null) {
                            com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding v9 = com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding.bind(v2_11);
                            v1_0 = jo3.rbAllClueHigh;
                            android.widget.RadioButton v10_1 = ((android.widget.RadioButton) ww4.a(v1_0, p31));
                            if (v10_1 != null) {
                                v1_0 = jo3.rbAllEmployee;
                                android.widget.RadioButton v11_1 = ((android.widget.RadioButton) ww4.a(v1_0, p31));
                                if (v11_1 != null) {
                                    v1_0 = jo3.rbClueType;
                                    android.widget.RadioButton v12_1 = ((android.widget.RadioButton) ww4.a(v1_0, p31));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.rbInterestedEmployee;
                                        android.widget.RadioButton v13_1 = ((android.widget.RadioButton) ww4.a(v1_0, p31));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.rbInterestedHigh;
                                            android.widget.RadioButton v14_1 = ((android.widget.RadioButton) ww4.a(v1_0, p31));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.rbUnInterestedEmployee;
                                                android.widget.RadioButton v15_1 = ((android.widget.RadioButton) ww4.a(v1_0, p31));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.rbUnInterestedHigh;
                                                    android.widget.RadioButton v16_1 = ((android.widget.RadioButton) ww4.a(v1_0, p31));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.rgLayout;
                                                        android.widget.RadioGroup v17_1 = ((android.widget.RadioGroup) ww4.a(v1_0, p31));
                                                        if (v17_1 != null) {
                                                            v1_0 = jo3.scheduledLayout;
                                                            android.view.View v2_21 = ww4.a(v1_0, p31);
                                                            if (v2_21 != null) {
                                                                com.yunke.aioutbound.databinding.ViewCreateTaskScheduledBinding v18 = com.yunke.aioutbound.databinding.ViewCreateTaskScheduledBinding.bind(v2_21);
                                                                v1_0 = jo3.switchClueFlow;
                                                                android.widget.Switch v19_1 = ((android.widget.Switch) ww4.a(v1_0, p31));
                                                                if (v19_1 != null) {
                                                                    v1_0 = jo3.switchForceTransfer;
                                                                    android.widget.Switch v20_1 = ((android.widget.Switch) ww4.a(v1_0, p31));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = jo3.tvEnableClueFlowTitle;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) ww4.a(v1_0, p31));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = jo3.tvForceTransferDesc;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) ww4.a(v1_0, p31));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = jo3.tvForceTransferTitle;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) ww4.a(v1_0, p31));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = jo3.tvName;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) ww4.a(v1_0, p31));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = jo3.tvNameValue;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) ww4.a(v1_0, p31));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = jo3.tvNumberSource;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) ww4.a(v1_0, p31));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = jo3.tvRgTitle;
                                                                                                android.widget.TextView v27_1 = ((android.widget.TextView) ww4.a(v1_0, p31));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = jo3.tvSelectEmployee;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) ww4.a(v1_0, p31));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = jo3.tvSelectHigh;
                                                                                                        android.widget.TextView v29_1 = ((android.widget.TextView) ww4.a(v1_0, p31));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = jo3.tvSourceValue;
                                                                                                            android.widget.TextView v30_1 = ((android.widget.TextView) ww4.a(v1_0, p31));
                                                                                                            if (v30_1 != null) {
                                                                                                                return new com.yunke.aioutbound.databinding.ActivityTaskEditBinding(((androidx.core.widget.NestedScrollView) p31), v5, v6_1, v7_1, v8_1, v9, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1);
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
        mv4.b("Missing required view with ID: ".concat(p31.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityTaskEditBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityTaskEditBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityTaskEditBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityTaskEditBinding v2_1 = p2.inflate(ap3.activity_task_edit, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityTaskEditBinding.bind(v2_1);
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
