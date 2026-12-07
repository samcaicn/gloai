package com.yunke.lib_call.earphone;
public final class EarphoneDeviceActivity extends com.yunke.module_base.view.activity.BaseAppCompatActivity {
    public static final wc1 Companion = None;
    private static final long HFP_GUIDE_DELAY_MS = 2500;
    private static final int REQUEST_PERMISSIONS = 2101;
    private static final String TAG = "EarphoneDeviceActivity";
    private static final long WEAR_GUIDE_DELAY_MS = 3500;
    private sd1 adapter;
    private fc1 bridge;
    private kotlinx.coroutines.Job hfpGuideJob;
    private boolean hfpGuideShown;
    private kotlinx.coroutines.Job wearGuideJob;
    private boolean wearGuideShown;

    static EarphoneDeviceActivity()
    {
        com.yunke.lib_call.earphone.EarphoneDeviceActivity.Companion = new wc1();
        return;
    }

    public EarphoneDeviceActivity()
    {
        return;
    }

    public static final synthetic sd1 access$getAdapter$p(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0)
    {
        return p0.adapter;
    }

    public static final synthetic fc1 access$getBridge$p(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0)
    {
        return p0.bridge;
    }

    public static final synthetic void access$renderStatus(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0, mb1 p1)
    {
        p0.renderStatus(p1);
        return;
    }

    public static final synthetic void access$setHfpGuideShown$p(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0, boolean p1)
    {
        p0.hfpGuideShown = p1;
        return;
    }

    public static final synthetic void access$setWearGuideShown$p(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0, boolean p1)
    {
        p0.wearGuideShown = p1;
        return;
    }

    public static final synthetic com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding access$viewBinding(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0)
    {
        return ((com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding) p0.viewBinding());
    }

    private final boolean checkPermissions()
    {
        String[] v0_1 = new java.util.ArrayList();
        if (android.os.Build$VERSION.SDK_INT >= 31) {
            if (af2.m(this, "android.permission.BLUETOOTH_SCAN") != 0) {
                v0_1.add("android.permission.BLUETOOTH_SCAN");
            }
            if (af2.m(this, "android.permission.BLUETOOTH_CONNECT") != 0) {
                v0_1.add("android.permission.BLUETOOTH_CONNECT");
            }
        }
        if (af2.m(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            v0_1.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (v0_1.isEmpty()) {
            return 1;
        } else {
            int v2_2 = new String[0];
            af2.e0(this, ((String[]) v0_1.toArray(v2_2)), 2101);
            return 0;
        }
    }

    private final String fmtBat(int p1)
    {
        if ((p1 < null) || (p1 >= 101)) {
            return "--";
        } else {
            String v0_3 = new StringBuilder;
            v0_3();
            v0_3.append(p1);
            v0_3.append("%");
            return v0_3.toString();
        }
    }

    public static synthetic void h(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.earphone.EarphoneDeviceActivity.setListener$lambda$3(p0, p1);
        return;
    }

    public static synthetic void i(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.earphone.EarphoneDeviceActivity.initData$lambda$1(p0, p1);
        return;
    }

    private static final kotlin.Unit initData$lambda$0(com.yunke.lib_call.earphone.EarphoneDeviceActivity p5, lb1 p6)
    {
        p6.getClass();
        kotlinx.coroutines.flow.MutableStateFlow v0_1 = p5.getTAG();
        v0_1.getClass();
        String v1 = p6.a;
        String v6_1 = p6.b;
        com.yunke.lib_common.util.LogUtil.w(v0_1, s12.k("连接外呼宝耳机 ", v1, " (", v6_1, ")"));
        kotlin.Unit v5_1 = p5.bridge;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bridge");
            v5_1 = 0;
        }
        v5_1.getClass();
        v6_1.getClass();
        kotlinx.coroutines.flow.MutableStateFlow v0_3 = v5_1.a.edit().putString("last_address", v6_1);
        if (v1.length() != 0) {
            v0_3.putString("last_name", v1);
        }
        v0_3.apply();
        v5_1.p();
        v5_1.h.setValue(new mb1(65523, v1, v6_1));
        v5_1.c.c(v6_1);
        return kotlin.Unit.INSTANCE;
    }

    private static final void initData$lambda$1(com.yunke.lib_call.earphone.EarphoneDeviceActivity p1, android.view.View p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/Ble/BleDeviceActivity").withTransition(0, 0).navigation();
        p1.finish();
        p1.overridePendingTransition(0, 0);
        return;
    }

    public static synthetic void j(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.earphone.EarphoneDeviceActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void k(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.earphone.EarphoneDeviceActivity.setListener$lambda$4(p0, p1);
        return;
    }

    public static synthetic void l(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.earphone.EarphoneDeviceActivity.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic void m(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0, android.view.View p1)
    {
        com.yunke.lib_call.earphone.EarphoneDeviceActivity.setListener$lambda$2(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit n(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0, lb1 p1)
    {
        return com.yunke.lib_call.earphone.EarphoneDeviceActivity.initData$lambda$0(p0, p1);
    }

    private final void observeStates()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new yc1(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new ad1(this, 0), 3, 0);
        return;
    }

    private final void renderStatus(mb1 p17)
    {
        String v2_26 = Integer.valueOf(-2937041);
        String v4_20 = Integer.valueOf(-13730510);
        String v5_0 = Integer.valueOf(-15374912);
        int v7_0 = Integer.valueOf(-689152);
        com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding v8_1 = ((com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding) this.viewBinding());
        if (v8_1 != null) {
            String v6_7;
            bb1 v9 = p17.a;
            int v10 = p17.h;
            String v11_1 = p17.p;
            String v12_1 = p17.b;
            String v13_1 = v9.ordinal();
            if (v13_1 == null) {
                v6_7 = kotlin.TuplesKt.to("未连接", v7_0);
            } else {
                if (v13_1 == 1) {
                    v6_7 = kotlin.TuplesKt.to("扫描中…", v5_0);
                } else {
                    if (v13_1 == 2) {
                        v6_7 = kotlin.TuplesKt.to("连接中…", v5_0);
                    } else {
                        if (v13_1 == 3) {
                            v6_7 = kotlin.TuplesKt.to("重连中…", v7_0);
                        } else {
                            if (v13_1 == 4) {
                                if (v12_1 != za1.c) {
                                    v6_7 = kotlin.TuplesKt.to("已连接，认证中…", v5_0);
                                } else {
                                    v6_7 = kotlin.TuplesKt.to("已连接并认证", v4_20);
                                }
                            } else {
                                if (v13_1 != 5) {
                                    wq1.q();
                                    return;
                                } else {
                                    v6_7 = kotlin.TuplesKt.to("连接异常", v2_26);
                                }
                            }
                        }
                    }
                }
            }
            String v13_3 = ((String) v6_7.component1());
            String v6_19 = ((Number) v6_7.component2()).intValue();
            v8_1.tvConnectionStatus.setText(v13_3);
            v8_1.tvConnectionStatus.setTextColor(v6_19);
            String v13_5 = p17.c;
            if (kotlin.text.StringsKt.isBlank(v13_5)) {
                v13_5 = "请扫描并连接AI工作耳机";
            }
            String v2_0;
            v8_1.tvDeviceName.setText(v13_5);
            String v6_21 = v12_1.ordinal();
            String v12_0 = "";
            if (v6_21 == null) {
                v2_0 = kotlin.TuplesKt.to("未认证", v7_0);
            } else {
                if (v6_21 == 1) {
                    v2_0 = kotlin.TuplesKt.to("认证中…", v5_0);
                } else {
                    if (v6_21 == 2) {
                        v2_0 = kotlin.TuplesKt.to("已认证", v4_20);
                    } else {
                        if (v6_21 != 3) {
                            wq1.q();
                            return;
                        } else {
                            String v4_0;
                            if (kotlin.text.StringsKt.isBlank(v11_1)) {
                                v4_0 = "";
                            } else {
                                v4_0 = ee.h("：", v11_1);
                            }
                            v2_0 = kotlin.TuplesKt.to("认证失败".concat(v4_0), v2_26);
                        }
                    }
                }
            }
            String v4_4 = ((String) v2_0.component1());
            String v2_3 = ((Number) v2_0.component2()).intValue();
            v8_1.tvAuthStatus.setText(v4_4);
            v8_1.tvAuthStatus.setTextColor(v2_3);
            String v2_5 = new StringBuilder();
            String v4_6 = p17.f;
            if (v4_6 != null) {
                if (kotlin.text.StringsKt.isBlank(v4_6)) {
                    v4_6 = 0;
                }
                if (v4_6 != null) {
                    v2_5.append("固件 ".concat(v4_6));
                }
            }
            String v4_8 = p17.g;
            if (v4_8 != null) {
                String v5_7 = ((Number) v4_8.component1()).intValue();
                String v6_3 = ((Number) v4_8.component2()).intValue();
                String v4_11 = ((Number) v4_8.component3()).intValue();
                if (v2_5.length() > 0) {
                    v2_5.append("  ");
                }
                String v5_8 = this.fmtBat(v5_7);
                String v6_4 = this.fmtBat(v6_3);
                String v4_12 = this.fmtBat(v4_11);
                String v5_9 = qq0.m("电量 左", v5_8, " 右", v6_4, " 盒");
                v5_9.append(v4_12);
                v2_5.append(v5_9.toString());
            }
            String v2_8;
            String v2_6 = v2_5.toString();
            v8_1.tvDeviceDetail.setText(v2_6);
            String v5_10 = 8;
            if (!kotlin.text.StringsKt.isBlank(v2_6)) {
                v2_8 = 0;
            } else {
                v2_8 = 8;
            }
            String v4_17;
            v8_1.tvDeviceDetail.setVisibility(v2_8);
            if (!p17.c()) {
                v4_17 = 8;
            } else {
                v4_17 = 0;
            }
            v8_1.tvHfpStatus.setVisibility(v4_17);
            if (p17.c()) {
                String v4_18 = v8_1.tvHfpStatus;
                if (!y35.P(this).a()) {
                    int v7_4 = -689152;
                    if (v10 == 0) {
                        v12_0 = " · 仅一只耳机在线";
                    } else {
                        if (v10 == 1) {
                            v12_0 = " · 双耳在线";
                        }
                    }
                    v4_18.setText("通话蓝牙已连接".concat(v12_0));
                    if (v10 != 0) {
                        v7_4 = -13730510;
                    }
                    v8_1.tvHfpStatus.setTextColor(v7_4);
                } else {
                    v4_18.setText("通话蓝牙未连接，点击查看连接方法");
                    v8_1.tvHfpStatus.setTextColor(-689152);
                }
            }
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_3;
            this.scheduleHfpGuide(p17.c()).renderWearStatus(v8_1, p17);
            if (v9 != bb1.e) {
                v0_3 = 0;
            } else {
                v0_3 = 1;
            }
            String v4_19;
            if (v0_3 == null) {
                v4_19 = 8;
            } else {
                v4_19 = 0;
            }
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_4;
            v8_1.btnDisconnect.setVisibility(v4_19);
            if (v0_3 == null) {
                v0_4 = "扫描耳机";
            } else {
                v0_4 = "重新扫描";
            }
            v8_1.btnScan.setText(v0_4);
            if ((v9 == bb1.b) || ((v9 == bb1.c) || (v9 == bb1.d))) {
                v5_10 = 0;
            }
            v8_1.progressScan.setVisibility(v5_10);
            if (p17.c()) {
                com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_7 = com.yunke.lib_http.account.AccountManage.INSTANCE;
                if (!v0_7.isOutbotEarphoneMode()) {
                    com.yunke.lib_common.util.LogUtil.w("EarphoneMode", "切换设备模式 → 外呼宝耳机");
                    v0_7.setBluetoothMode(com.yunke.lib_http.account.AccountManage$DeviceModeEnum.OUTBOT_EARPHONE);
                    a75.e = 1;
                    com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_device_mode_changed").postLiveData(Boolean.TRUE);
                }
            }
        }
        return;
    }

    private final void renderWearStatus(com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding p9, mb1 p10)
    {
        android.widget.TextView v3_0;
        int v0_0 = p10.j;
        int v1_0 = p10.m;
        int v4 = 8;
        String v5 = 0;
        if ((!p10.c()) || (v0_0 == 0)) {
            v3_0 = 8;
        } else {
            v3_0 = 0;
        }
        p9.tvMasterStatus.setVisibility(v3_0);
        if ((p10.c()) && (v0_0 != 0)) {
            String v2_2 = kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "R");
            android.widget.TextView v3_1 = p9.tvMasterStatus;
            String v6_1 = new StringBuilder("主耳：");
            v6_1.append(pn4.c(v0_0));
            if (v2_2 != null) {
                if (v1_0 == 0) {
                    v6_1.append(" ✓");
                } else {
                    v6_1.append("（切换过主耳，右耳听不到 AI 声音）");
                }
            } else {
                v6_1.append("（右耳听不到 AI 声音）");
            }
            String v2_4;
            v3_1.setText(v6_1.toString());
            if ((v2_2 != null) && (v1_0 == 0)) {
                v2_4 = -13730510;
            } else {
                v2_4 = -689152;
            }
            p9.tvMasterStatus.setTextColor(v2_4);
        }
        String v2_5 = 0;
        if (!p10.c()) {
            v1_0 = 0;
        } else {
            int v0_9;
            int v0_8 = p10.b();
            if (v0_8 == 0) {
                v0_9 = 0;
            } else {
                v0_9 = ee.i("只有一只耳机在线（", v0_8, "未连接），耳机会拒绝开启 AI；请确认两只都已开机佩戴");
            }
            if (v0_9 != 0) {
                v1_0 = v0_9;
            }
        }
        if (v1_0 != 0) {
            v4 = 0;
        }
        p9.tvWearWarning.setVisibility(v4);
        if (v1_0 != 0) {
            if (p10.c()) {
                int v0_12 = p10.b();
                if (v0_12 == 0) {
                    if (p10.n) {
                        v2_5 = new com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$WrongMaster(p10.j);
                    }
                } else {
                    v2_5 = new com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$SingleEar(v0_12);
                }
            }
            String v2_8;
            if (v2_5 == null) {
                v2_8 = 0;
            } else {
                v2_8 = 1;
            }
            android.widget.TextView v3_4 = p9.tvWearWarning;
            if (v2_8 != null) {
                v1_0 = v1_0.concat("\n点击查看操作步骤");
            }
            v3_4.setText(v1_0);
            if (p10.h == 0) {
                v5 = 1;
            }
            int v1_2;
            if (v5 == null) {
                v1_2 = -1683200;
            } else {
                v1_2 = -3790808;
            }
            int v0_17;
            p9.tvWearWarning.setTextColor(v1_2);
            if (v5 == null) {
                v0_17 = -3104;
            } else {
                v0_17 = -5138;
            }
            p9.tvWearWarning.setBackgroundColor(v0_17);
        }
        this.scheduleWearGuide(p10);
        return;
    }

    private final void scheduleHfpGuide(boolean p9)
    {
        if (p9 != null) {
            if (!this.hfpGuideShown) {
                kotlinx.coroutines.Job v9_5 = this.hfpGuideJob;
                if ((v9_5 == null) || (v9_5.isActive() != 1)) {
                    this.hfpGuideJob = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new bd1(this, 0), 3, 0);
                } else {
                    return;
                }
            }
            return;
        } else {
            kotlinx.coroutines.Job v9_2 = this.hfpGuideJob;
            if (v9_2 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v9_2, 0, 1, 0);
            }
            this.hfpGuideJob = 0;
            this.hfpGuideShown = 0;
            return;
        }
    }

    private final void scheduleWearGuide(mb1 p10)
    {
        if (p10.c()) {
            if (!this.wearGuideShown) {
                com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$WrongMaster v0_8 = this.wearGuideJob;
                if ((v0_8 == null) || (v0_8.isActive() != 1)) {
                    com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$WrongMaster v10_2;
                    if (p10.c()) {
                        com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$WrongMaster v0_3 = p10.b();
                        if (v0_3 == null) {
                            if (!p10.n) {
                                v10_2 = 0;
                            } else {
                                v10_2 = new com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$WrongMaster(p10.j);
                            }
                        } else {
                            v10_2 = new com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$SingleEar(v0_3);
                        }
                    }
                    if (v10_2 != null) {
                        this.wearGuideJob = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new cd1(this, 0), 3, 0);
                    }
                } else {
                    return;
                }
            }
            return;
        } else {
            com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$WrongMaster v10_5 = this.wearGuideJob;
            if (v10_5 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v10_5, 0, 1, 0);
            }
            this.wearGuideJob = 0;
            this.wearGuideShown = 0;
            return;
        }
    }

    private static final void setListener$lambda$0(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0, android.view.View p1)
    {
        if (p0.checkPermissions()) {
            p0.startScan();
        }
        return;
    }

    private static final void setListener$lambda$1(com.yunke.lib_call.earphone.EarphoneDeviceActivity p2, android.view.View p3)
    {
        int v2_1 = p2.bridge;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bridge");
            v2_1 = 0;
        }
        v2_1.t();
        md4 v0_4 = v2_1.c;
        v0_4.E = 0;
        v0_4.p.removeCallbacks(v0_4.H);
        v0_4.p.removeCallbacks(v0_4.J);
        nd4 v3_2 = v0_4.q;
        try {
            if (v3_2 != null) {
                v3_2.disconnect();
                v3_2.close();
            }
        } catch (Exception) {
        }
        v0_4.m();
        v0_4.b.setValue(an4.a);
        com.yunke.lib_common.util.LogUtil.w("EarphoneBle", "BLE 已主动断开");
        nd4 v3_5 = v2_1.d;
        v3_5.d = 0;
        v3_5.c(md4.a);
        v2_1.p();
        return;
    }

    private static final void setListener$lambda$2(com.yunke.lib_call.earphone.EarphoneDeviceActivity p1, android.view.View p2)
    {
        try {
            p1.startActivity(new android.content.Intent("android.settings.BLUETOOTH_SETTINGS"));
            String v2_2 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (String v2_7) {
            v2_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_7));
        }
        String v2_3 = kotlin.Result.exceptionOrNull-impl(v2_2);
        if (v2_3 != null) {
            String v1_1 = p1.getTAG();
            v1_1.getClass();
            ec4.w("打开蓝牙设置失败: ", v2_3.getMessage(), v1_1);
        }
        return;
    }

    private static final void setListener$lambda$3(com.yunke.lib_call.earphone.EarphoneDeviceActivity p0, android.view.View p1)
    {
        y35.C0(p0, "点击通话蓝牙状态");
        return;
    }

    private static final void setListener$lambda$4(com.yunke.lib_call.earphone.EarphoneDeviceActivity p1, android.view.View p2)
    {
        if (!q40.F(p1, "点击佩戴警告", 0)) {
            int v1_1 = p1.bridge;
            if (v1_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bridge");
                v1_1 = 0;
            }
            v1_1.o("点击佩戴警告");
        }
        return;
    }

    private final void startScan()
    {
        String v0_0 = this.bridge;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bridge");
            v0_0 = 0;
        }
        if (v0_0.c.h()) {
            is v7_1 = this.bridge;
            if (v7_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bridge");
                v7_1 = 0;
            }
            is v7_2 = v7_1.c;
            String v0_1 = v7_2.F;
            android.os.Handler v1_1 = v7_2.p;
            android.bluetooth.le.ScanSettings v3_0 = v7_2.b;
            if (v7_2.g()) {
                if (v7_2.h()) {
                    android.bluetooth.le.BluetoothLeScanner v4_2 = v7_2.o;
                    if (v4_2 != null) {
                        android.bluetooth.le.BluetoothLeScanner v4_3 = v4_2.getBluetoothLeScanner();
                        if (v4_3 != null) {
                            v7_2.D.clear();
                            v7_2.d.setValue(kotlin.collections.CollectionsKt.emptyList());
                            if (!v7_2.i()) {
                                v3_0.setValue(bn4.a);
                            }
                            v4_3.startScan(0, new android.bluetooth.le.ScanSettings$Builder().setScanMode(2).build(), v7_2.G);
                            v1_1.removeCallbacks(v0_1);
                            v1_1.postDelayed(v0_1, 15000);
                            return;
                        }
                    }
                    is v7_4 = new zm4;
                    v7_4("扫描器不可用");
                    v3_0.setValue(v7_4);
                    return;
                } else {
                    is v7_5 = new zm4;
                    v7_5("蓝牙未开启");
                    v3_0.setValue(v7_5);
                    return;
                }
            } else {
                is v7_6 = new zm4;
                v7_6("缺少蓝牙权限");
                v3_0.setValue(v7_6);
                return;
            }
        } else {
            android.widget.Toast.makeText(this, "请先开启蓝牙", 0).show();
            return;
        }
    }

    public void initData()
    {
        String v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setTitleText("AI工作耳机");
        }
        String v0_16 = this.getToolBarView();
        String v1_1 = 0;
        if (v0_16 != null) {
            v0_16.setAddResource(0);
        }
        String v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setSettingResource(0);
        }
        this.bridge = fc1.O.o(this);
        uc1.b(this);
        this.adapter = new sd1(new bv0(this, 6));
        String v0_7 = ((com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding) this.viewBinding());
        if (v0_7 != null) {
            String v0_8 = v0_7.rvDevices;
            if (v0_8 != null) {
                v0_8.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
            }
        }
        String v0_10 = ((com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding) this.viewBinding());
        if (v0_10 != null) {
            String v0_11 = v0_10.rvDevices;
            if (v0_11 != null) {
                vc1 v2_4 = this.adapter;
                if (v2_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    v2_4 = 0;
                }
                v0_11.setAdapter(v2_4);
            }
        }
        String v0_13 = ((com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding) this.viewBinding());
        if (v0_13 != null) {
            String v0_14 = v0_13.tabSoundcard;
            if (v0_14 != null) {
                v0_14.setOnClickListener(new vc1(this, 0));
            }
        }
        this.observeStates();
        if (this.checkPermissions()) {
            String v0_17 = this.bridge;
            if (v0_17 != null) {
                v1_1 = v0_17;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bridge");
            }
            v1_1.e();
            this.startScan();
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onPause()
    {
        super.onPause();
        gn4 v0_1 = this.bridge;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bridge");
            v0_1 = 0;
        }
        v0_1.c.o();
        return;
    }

    public void onRequestPermissionsResult(int p3, String[] p4, int[] p5)
    {
        p4.getClass();
        p5.getClass();
        super.onRequestPermissionsResult(p3, p4, p5);
        if (p3 == 2101) {
            int v3_6;
            if (p5.length != 0) {
                v3_6 = 0;
            } else {
                v3_6 = 1;
            }
            if (v3_6 == 0) {
                int v0 = 0;
                while (v0 < p5.length) {
                    if (p5[v0] == 0) {
                        v0++;
                    }
                }
                int v3_2 = this.bridge;
                if (v3_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bridge");
                    v3_2 = 0;
                }
                v3_2.e();
                this.startScan();
                return;
            }
            android.widget.Toast.makeText(this, "需要蓝牙权限才能连接AI工作耳机", 0).show();
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        boolean v0_0 = this.bridge;
        if (v0_0) {
            fc1 v1 = 0;
            if (!v0_0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bridge");
                v0_0 = 0;
            }
            this.renderStatus(((mb1) v0_0.j.getValue()));
            boolean v0_3 = this.bridge;
            if (!v0_3) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bridge");
                v0_3 = 0;
            }
            if (v0_3.c.i()) {
                String v3_1 = this.bridge;
                if (v3_1 != null) {
                    v1 = v3_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("bridge");
                }
                v1.o("设备页回到前台");
            }
        }
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_4 = ((com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_11 = v0_4.btnScan;
            if (v0_11 != null) {
                v0_11.setOnClickListener(new vc1(this, 1));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.btnDisconnect;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new vc1(this, 2));
            }
        }
        android.widget.TextView v0_6 = ((com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding) this.viewBinding());
        if (v0_6 != null) {
            android.widget.TextView v0_7 = v0_6.btnBtSettings;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new vc1(this, 3));
            }
        }
        android.widget.TextView v0_9 = ((com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding) this.viewBinding());
        if (v0_9 != null) {
            android.widget.TextView v0_10 = v0_9.tvHfpStatus;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new vc1(this, 4));
            }
        }
        android.widget.TextView v0_13 = ((com.yunke.module_call.databinding.ActivityEarphoneDeviceBinding) this.viewBinding());
        if (v0_13 != null) {
            android.widget.TextView v0_14 = v0_13.tvWearWarning;
            if (v0_14 != null) {
                v0_14.setOnClickListener(new vc1(this, 5));
            }
        }
        return;
    }
}
