package com.yunke.aioutbound.databinding;
public final class DialogNetworkDetailBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivQualityIcon;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvClose;
    public final android.widget.TextView tvIp;
    public final android.widget.TextView tvIpLabel;
    public final android.widget.TextView tvLatency;
    public final android.widget.TextView tvLatencyLabel;
    public final android.widget.TextView tvNetworkType;
    public final android.widget.TextView tvNetworkTypeLabel;
    public final android.widget.TextView tvQualityLabel;
    public final android.widget.TextView tvQualityText;
    public final android.widget.TextView tvQualityValue;
    public final android.widget.TextView tvSignalLabel;
    public final android.widget.TextView tvSignalStrength;
    public final android.widget.TextView tvSwitchNetwork;
    public final android.widget.TextView tvTitle;

    private DialogNetworkDetailBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16)
    {
        this.rootView = p1;
        this.ivQualityIcon = p2;
        this.tvClose = p3;
        this.tvIp = p4;
        this.tvIpLabel = p5;
        this.tvLatency = p6;
        this.tvLatencyLabel = p7;
        this.tvNetworkType = p8;
        this.tvNetworkTypeLabel = p9;
        this.tvQualityLabel = p10;
        this.tvQualityText = p11;
        this.tvQualityValue = p12;
        this.tvSignalLabel = p13;
        this.tvSignalStrength = p14;
        this.tvSwitchNetwork = p15;
        this.tvTitle = p16;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogNetworkDetailBinding bind(android.view.View p20)
    {
        int v1_0 = jo3.ivQualityIcon;
        android.widget.ImageView v5_1 = ((android.widget.ImageView) ww4.a(v1_0, p20));
        if (v5_1 != null) {
            v1_0 = jo3.tvClose;
            android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
            if (v6_1 != null) {
                v1_0 = jo3.tvIp;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                if (v7_1 != null) {
                    v1_0 = jo3.tvIpLabel;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                    if (v8_1 != null) {
                        v1_0 = jo3.tvLatency;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                        if (v9_1 != null) {
                            v1_0 = jo3.tvLatencyLabel;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                            if (v10_1 != null) {
                                v1_0 = jo3.tvNetworkType;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                if (v11_1 != null) {
                                    v1_0 = jo3.tvNetworkTypeLabel;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.tvQualityLabel;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.tvQualityText;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tvQualityValue;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tvSignalLabel;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.tvSignalStrength;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                        if (v17_1 != null) {
                                                            v1_0 = jo3.tvSwitchNetwork;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                            if (v18_1 != null) {
                                                                v1_0 = jo3.tvTitle;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p20));
                                                                if (v19_1 != null) {
                                                                    return new com.yunke.aioutbound.databinding.DialogNetworkDetailBinding(((androidx.constraintlayout.widget.ConstraintLayout) p20), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1);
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
        mv4.b("Missing required view with ID: ".concat(p20.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogNetworkDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogNetworkDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogNetworkDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogNetworkDetailBinding v2_1 = p2.inflate(ap3.dialog_network_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogNetworkDetailBinding.bind(v2_1);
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
