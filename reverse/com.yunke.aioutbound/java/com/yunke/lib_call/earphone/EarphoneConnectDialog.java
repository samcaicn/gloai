package com.yunke.lib_call.earphone;
public final class EarphoneConnectDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int j;
    public final android.app.Activity a;
    public final kotlinx.coroutines.flow.StateFlow b;
    public final kotlinx.coroutines.CoroutineScope c;
    public kotlinx.coroutines.Job d;
    public long e;
    public ic1 f;
    public android.graphics.drawable.AnimatedImageDrawable g;
    public f h;
    public final java.util.LinkedHashSet i;

    public EarphoneConnectDialog(android.app.Activity p1, kotlinx.coroutines.flow.StateFlow p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1);
        super.a = p1;
        super.b = p2;
        super.c = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getMain().getImmediate()));
        super.f = ic1.a;
        super.i = new java.util.LinkedHashSet();
        return;
    }

    public static void c(com.yunke.lib_call.earphone.BatteryIconView p3, android.widget.TextView p4, Integer p5, boolean p6)
    {
        if (p6 == 0) {
            int v6_1 = -13421773;
            if (p5 != 0) {
                int v1 = p5.intValue();
                if ((v1 >= 0) && (v1 < 101)) {
                    p3.setLevel(p5.intValue());
                    int v3_3 = new StringBuilder();
                    v3_3.append(p5);
                    v3_3.append("%");
                    p4.setText(v3_3.toString());
                    if (p5.intValue() <= 20) {
                        v6_1 = -2937041;
                    }
                    p4.setTextColor(v6_1);
                    return;
                }
            }
            p3.setLevel(-1);
            p4.setText("--");
            p4.setTextColor(-13421773);
            return;
        } else {
            p3.setLevel(-1);
            p4.setText("未连接");
            p4.setTextColor(-689152);
            return;
        }
    }

    public final void d(mb1 p13)
    {
        long v0_4 = ((com.yunke.module_call.databinding.DialogEarphoneConnectBinding) this.getMViewBinding());
        if (v0_4 != 0) {
            com.yunke.lib_call.earphone.BatteryIconView v2_2 = p13.c;
            if (kotlin.text.StringsKt.isBlank(v2_2)) {
                v2_2 = "AI工作耳机";
            }
            boolean v1_7;
            v0_4.tvTitle.setText(v2_2);
            com.yunke.lib_call.earphone.BatteryIconView v2_1 = 0;
            if (((System.currentTimeMillis() - this.e) < 2500) || (!y35.P(this.a).a())) {
                v1_7 = 0;
            } else {
                v1_7 = 1;
            }
            String v4_3;
            String v4_2 = p13.b();
            if (v4_2 == null) {
                v4_3 = 0;
            } else {
                v4_3 = ee.i("只有一只耳机在线（", v4_2, "未连接），耳机会拒绝开启 AI；请确认两只都已开机佩戴");
            }
            if (v4_3 == null) {
                v4_3 = p13.m;
            }
            kotlinx.coroutines.CoroutineScope v6_7;
            if (p13.c()) {
                if (!v1_7) {
                    if (v4_3 != null) {
                        int v7_5;
                        if (p13.c()) {
                            kotlinx.coroutines.CoroutineScope v6_4 = p13.b();
                            if (v6_4 == null) {
                                if (!p13.n) {
                                    v7_5 = 0;
                                } else {
                                    v7_5 = new com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$WrongMaster(p13.j);
                                }
                            } else {
                                v7_5 = new com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$SingleEar(v6_4);
                            }
                        }
                        if (v7_5 != 0) {
                            v6_7 = ic1.c;
                            this.f = v6_7;
                            if (p13.c()) {
                                if (!v1_7) {
                                    if (v4_3 == null) {
                                        v4_3 = "已连接，可以开始 AI 外呼";
                                    }
                                } else {
                                    v4_3 = "通话蓝牙未连接，AI 外呼前请先连接";
                                }
                            } else {
                                v4_3 = "耳机已断开";
                            }
                            boolean v1_9 = this.f;
                            if ((v1_9 == ic1.b) || (v1_9 == ic1.c)) {
                                v2_1 = 1;
                            }
                            boolean v1_10 = v0_4.tvSubtitle;
                            if (v2_1 != null) {
                                v4_3 = v4_3.concat(" ›");
                            }
                            String v4_5;
                            v1_10.setText(v4_3);
                            kotlinx.coroutines.CoroutineScope v6_12 = ic1.a;
                            if (this.f != v6_12) {
                                v4_5 = -689152;
                            } else {
                                v4_5 = -13730510;
                            }
                            int v7_0;
                            v0_4.tvSubtitle.setTextColor(v4_5);
                            v0_4.tvSubtitle.setClickable(v2_1);
                            boolean v1_13 = p13.b();
                            kotlinx.coroutines.Job v13_7 = p13.g;
                            com.yunke.lib_call.earphone.BatteryIconView v2_3 = v0_4.batLeft;
                            v2_3.getClass();
                            String v4_0 = v0_4.tvLeftValue;
                            v4_0.getClass();
                            if (v13_7 == null) {
                                v7_0 = 0;
                            } else {
                                v7_0 = ((Integer) v13_7.getFirst());
                            }
                            kotlinx.coroutines.Job v13_1;
                            com.yunke.lib_call.earphone.EarphoneConnectDialog.c(v2_3, v4_0, v7_0, kotlin.jvm.internal.Intrinsics.areEqual(v1_13, "左耳"));
                            com.yunke.lib_call.earphone.BatteryIconView v2_0 = v0_4.batRight;
                            v2_0.getClass();
                            long v0_1 = v0_4.tvRightValue;
                            v0_1.getClass();
                            if (v13_7 == null) {
                                v13_1 = 0;
                            } else {
                                v13_1 = ((Integer) v13_7.getSecond());
                            }
                            com.yunke.lib_call.earphone.EarphoneConnectDialog.c(v2_0, v0_1, v13_1, kotlin.jvm.internal.Intrinsics.areEqual(v1_13, "右耳"));
                            kotlinx.coroutines.Job v13_3 = this.f;
                            if ((v13_3 != v6_12) && (this.i.add(v13_3))) {
                                kotlinx.coroutines.Job v13_5 = this.d;
                                if (v13_5 != null) {
                                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v13_5, 0, 1, 0);
                                }
                                this.d = kotlinx.coroutines.BuildersKt.launch$default(this.c, 0, 0, new lc1(12000, this, 0), 3, 0);
                            }
                            return;
                        }
                    }
                    if (v4_3 == null) {
                        v6_7 = ic1.a;
                    } else {
                        v6_7 = ic1.d;
                    }
                } else {
                    v6_7 = ic1.b;
                }
            } else {
                v6_7 = ic1.d;
            }
        }
        return;
    }

    public final void initData()
    {
        dx v0_4 = ((com.yunke.module_call.databinding.DialogEarphoneConnectBinding) this.getMViewBinding());
        if (v0_4 != null) {
            dx v0_7 = v0_4.ivClose;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new hc1(this, 0));
            }
        }
        dx v0_2 = ((com.yunke.module_call.databinding.DialogEarphoneConnectBinding) this.getMViewBinding());
        if (v0_2 != null) {
            dx v0_3 = v0_2.tvSubtitle;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new hc1(this, 1));
            }
        }
        this.setOnDismissListener(new dx(this, 4));
        return;
    }
}
