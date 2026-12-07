package com.yunke.aioutbound.view.window;
public final class NetworkDetailDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int b;
    public com.yunke.lib_common.util.NetworkQualityInfo a;

    public NetworkDetailDialog(android.content.Context p1)
    {
        p1.getClass();
        super(p1);
        return;
    }

    public final void c(com.yunke.lib_common.util.NetworkQualityInfo p10)
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.DialogNetworkDetailBinding) this.getMViewBinding());
        if (v0_2 != 0) {
            Integer v2_1;
            String v3_15 = es2.$EnumSwitchMapping$0;
            Integer v2_0 = v3_15[p10.getQualityLevel().ordinal()];
            if (v2_0 == 1) {
                v2_1 = com.yunke.lib_common.R$drawable.ic_network_excellent;
            } else {
                if (v2_0 == 2) {
                    v2_1 = com.yunke.lib_common.R$drawable.ic_network_good;
                } else {
                    if (v2_0 == 3) {
                        v2_1 = com.yunke.lib_common.R$drawable.ic_network_fair;
                    } else {
                        if (v2_0 == 4) {
                            v2_1 = com.yunke.lib_common.R$drawable.ic_network_poor;
                        } else {
                            if (v2_0 != 5) {
                                wq1.q();
                                return;
                            } else {
                                v2_1 = com.yunke.lib_common.R$drawable.ic_network_none;
                            }
                        }
                    }
                }
            }
            kotlin.Pair v1_7;
            v0_2.ivQualityIcon.setImageResource(v2_1);
            kotlin.Pair v1_1 = p10.getQualityLevel();
            Integer v2_3 = Integer.valueOf(-11751600);
            kotlin.Pair v1_3 = v3_15[v1_1.ordinal()];
            if (v1_3 == 1) {
                kotlin.Pair v1_6 = this.getContext().getString(com.yunke.lib_common.R$string.network_quality_excellent);
                v1_6.getClass();
                v1_7 = kotlin.TuplesKt.to(v1_6, v2_3);
            } else {
                if (v1_3 == 2) {
                    kotlin.Pair v1_9 = this.getContext().getString(com.yunke.lib_common.R$string.network_quality_good);
                    v1_9.getClass();
                    v1_7 = kotlin.TuplesKt.to(v1_9, v2_3);
                } else {
                    if (v1_3 == 3) {
                        kotlin.Pair v1_11 = this.getContext().getString(com.yunke.lib_common.R$string.network_quality_fair);
                        v1_11.getClass();
                        v1_7 = kotlin.TuplesKt.to(v1_11, Integer.valueOf(-16121));
                    } else {
                        if (v1_3 == 4) {
                            kotlin.Pair v1_13 = this.getContext().getString(com.yunke.lib_common.R$string.network_quality_poor);
                            v1_13.getClass();
                            v1_7 = kotlin.TuplesKt.to(v1_13, Integer.valueOf(-769226));
                        } else {
                            if (v1_3 != 5) {
                                wq1.q();
                                return;
                            } else {
                                kotlin.Pair v1_15 = this.getContext().getString(com.yunke.lib_common.R$string.no_network);
                                v1_15.getClass();
                                v1_7 = kotlin.TuplesKt.to(v1_15, Integer.valueOf(-6381922));
                            }
                        }
                    }
                }
            }
            android.widget.TextView v9_1;
            Integer v2_16 = ((String) v1_7.component1());
            kotlin.Pair v1_0 = ((Number) v1_7.component2()).intValue();
            v0_2.tvQualityText.setText(v2_16);
            v0_2.tvQualityText.setTextColor(v1_0);
            String v3_2 = v0_2.tvNetworkType;
            if (p10.getNetworkType().length() != 0) {
                v9_1 = p10.getNetworkType();
            } else {
                v9_1 = this.getContext().getString(com.yunke.lib_common.R$string.no_network);
            }
            String v3_6;
            v3_2.setText(v9_1);
            android.widget.TextView v9_3 = v0_2.tvSignalStrength;
            String v4_5 = "-";
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p10.getNetworkType(), "WiFi")) || (p10.getRssi() == 0)) {
                v3_6 = "-";
            } else {
                String v3_7 = p10.getRssi();
                String v5_2 = new StringBuilder();
                v5_2.append(v3_7);
                v5_2.append(" dBm");
                v3_6 = v5_2.toString();
            }
            String v3_10;
            v9_3.setText(v3_6);
            android.widget.TextView v9_4 = v0_2.tvLatency;
            if (p10.getLatency() < 0) {
                v3_10 = "-";
            } else {
                String v5_4 = p10.getLatency();
                String v3_12 = new StringBuilder();
                v3_12.append(v5_4);
                v3_12.append(" ms");
                v3_10 = v3_12.toString();
            }
            v9_4.setText(v3_10);
            v0_2.tvQualityValue.setText(v2_16);
            v0_2.tvQualityValue.setTextColor(v1_0);
            android.widget.TextView v9_7 = v0_2.tvIp;
            String v10_1 = p10.getIp();
            if (v10_1.length() != 0) {
                v4_5 = v10_1;
            }
            v9_7.setText(v4_5);
            return;
        } else {
            return;
        }
    }

    public final void initData()
    {
        ds2 v1_6;
        com.yunke.lib_common.util.NetworkQualityInfo v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        ds2 v1_5 = ((com.yunke.aioutbound.databinding.DialogNetworkDetailBinding) this.getMViewBinding());
        android.widget.TextView v2 = 0;
        if (v1_5 == null) {
            v1_6 = 0;
        } else {
            v1_6 = v1_5.tvClose;
        }
        v0_0.setOnTouchListener(v1_6, new ds2(this, 0));
        ds2 v1_1 = ((com.yunke.aioutbound.databinding.DialogNetworkDetailBinding) this.getMViewBinding());
        if (v1_1 != null) {
            v2 = v1_1.tvSwitchNetwork;
        }
        v0_0.setOnTouchListener(v2, new ds2(this, 1));
        com.yunke.lib_common.util.NetworkQualityInfo v0_1 = this.a;
        if (v0_1 != null) {
            this.c(v0_1);
        }
        return;
    }
}
