package com.yunke.module_call.databinding;
public final class WindowCallingBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.lib_call.window.MicLevelBarsView customerLevelBars;
    public final android.widget.ImageButton ibBack;
    public final android.widget.ImageButton ibConnected;
    public final android.widget.ImageButton ibDisConnected;
    public final android.widget.ImageButton ibOnSpeakerphone;
    public final android.widget.ImageView ivModeBadge;
    public final android.widget.LinearLayout layoutCustomerLevel;
    public final android.widget.LinearLayout layoutOpeningMute;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final android.widget.FrameLayout rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout topView;
    public final android.widget.TextView tvBleCpu;
    public final android.widget.TextView tvByte;
    public final android.widget.TextView tvCallType;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvIFly;
    public final android.widget.TextView tvMaxCallDurationCountdown;
    public final android.widget.TextView tvMicTx;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvNetState;
    public final android.widget.TextView tvNiu;
    public final android.widget.TextView tvOpeningMuteCountdown;
    public final android.widget.TextView tvPhoneNum;
    public final android.widget.TextView tvRemark;
    public final android.widget.TextView tvSimulatorTips;
    public final android.widget.TextView tvTipTitle;
    public final android.widget.TextView tvTips;
    public final androidx.constraintlayout.widget.ConstraintLayout warningLayout;
    public final android.view.View warningView;

    private WindowCallingBinding(android.widget.FrameLayout p1, com.yunke.lib_call.window.MicLevelBarsView p2, android.widget.ImageButton p3, android.widget.ImageButton p4, android.widget.ImageButton p5, android.widget.ImageButton p6, android.widget.ImageView p7, android.widget.LinearLayout p8, android.widget.LinearLayout p9, androidx.recyclerview.widget.RecyclerView p10, androidx.constraintlayout.widget.ConstraintLayout p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.widget.TextView p23, android.widget.TextView p24, android.widget.TextView p25, android.widget.TextView p26, android.widget.TextView p27, android.widget.TextView p28, androidx.constraintlayout.widget.ConstraintLayout p29, android.view.View p30)
    {
        this.rootView = p1;
        this.customerLevelBars = p2;
        this.ibBack = p3;
        this.ibConnected = p4;
        this.ibDisConnected = p5;
        this.ibOnSpeakerphone = p6;
        this.ivModeBadge = p7;
        this.layoutCustomerLevel = p8;
        this.layoutOpeningMute = p9;
        this.recyclerView = p10;
        this.topView = p11;
        this.tvBleCpu = p12;
        this.tvByte = p13;
        this.tvCallType = p14;
        this.tvCancel = p15;
        this.tvConfirm = p16;
        this.tvIFly = p17;
        this.tvMaxCallDurationCountdown = p18;
        this.tvMicTx = p19;
        this.tvName = p20;
        this.tvNetState = p21;
        this.tvNiu = p22;
        this.tvOpeningMuteCountdown = p23;
        this.tvPhoneNum = p24;
        this.tvRemark = p25;
        this.tvSimulatorTips = p26;
        this.tvTipTitle = p27;
        this.tvTips = p28;
        this.warningLayout = p29;
        this.warningView = p30;
        return;
    }

    public static com.yunke.module_call.databinding.WindowCallingBinding bind(android.view.View p34)
    {
        int v1_0 = com.yunke.module_call.R$id.customerLevelBars;
        com.yunke.lib_call.window.MicLevelBarsView v5_1 = ((com.yunke.lib_call.window.MicLevelBarsView) ww4.a(v1_0, p34));
        if (v5_1 != null) {
            v1_0 = com.yunke.module_call.R$id.ibBack;
            android.widget.ImageButton v6_1 = ((android.widget.ImageButton) ww4.a(v1_0, p34));
            if (v6_1 != null) {
                v1_0 = com.yunke.module_call.R$id.ibConnected;
                android.widget.ImageButton v7_1 = ((android.widget.ImageButton) ww4.a(v1_0, p34));
                if (v7_1 != null) {
                    v1_0 = com.yunke.module_call.R$id.ibDisConnected;
                    android.widget.ImageButton v8_1 = ((android.widget.ImageButton) ww4.a(v1_0, p34));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.module_call.R$id.ibOnSpeakerphone;
                        android.widget.ImageButton v9_1 = ((android.widget.ImageButton) ww4.a(v1_0, p34));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.module_call.R$id.ivModeBadge;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) ww4.a(v1_0, p34));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.module_call.R$id.layoutCustomerLevel;
                                android.widget.LinearLayout v11_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p34));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.module_call.R$id.layoutOpeningMute;
                                    android.widget.LinearLayout v12_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p34));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.module_call.R$id.recyclerView;
                                        androidx.recyclerview.widget.RecyclerView v13_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p34));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.module_call.R$id.topView;
                                            androidx.constraintlayout.widget.ConstraintLayout v14_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p34));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.module_call.R$id.tvBleCpu;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.module_call.R$id.tvByte;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.module_call.R$id.tvCallType;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.module_call.R$id.tvCancel;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.module_call.R$id.tvConfirm;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.module_call.R$id.tvIFly;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.module_call.R$id.tvMaxCallDurationCountdown;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.module_call.R$id.tvMicTx;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.module_call.R$id.tvName;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.module_call.R$id.tvNetState;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.module_call.R$id.tvNiu;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.module_call.R$id.tvOpeningMuteCountdown;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.module_call.R$id.tvPhoneNum;
                                                                                                android.widget.TextView v27_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.module_call.R$id.tvRemark;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.module_call.R$id.tvSimulatorTips;
                                                                                                        android.widget.TextView v29_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.module_call.R$id.tvTipTitle;
                                                                                                            android.widget.TextView v30_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = com.yunke.module_call.R$id.tvTips;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) ww4.a(v1_0, p34));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = com.yunke.module_call.R$id.warningLayout;
                                                                                                                    androidx.constraintlayout.widget.ConstraintLayout v32_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p34));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = com.yunke.module_call.R$id.warningView;
                                                                                                                        android.view.View v33 = ww4.a(v1_0, p34);
                                                                                                                        if (v33 != null) {
                                                                                                                            return new com.yunke.module_call.databinding.WindowCallingBinding(((android.widget.FrameLayout) p34), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33);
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
        }
        mv4.b("Missing required view with ID: ".concat(p34.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.WindowCallingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.WindowCallingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.WindowCallingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.WindowCallingBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.window_calling, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.WindowCallingBinding.bind(v2_1);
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
