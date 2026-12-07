package com.yunke.aioutbound;
public final class AIApplication extends android.app.Application {
    public static final synthetic int a;

    public AIApplication()
    {
        return;
    }

    public void attachBaseContext(android.content.Context p1)
    {
        super.attachBaseContext(p1);
        com.yunke.lib_common.BaseApplication.INSTANCE.init(this);
        com.yunke.lib_call.CallApp.INSTANCE.init(this);
        ww4.a = this;
        return;
    }

    public final void onCreate()
    {
        super.onCreate();
        String v0_42 = new ue2();
        v0_42.a = "aiOutbound";
        String v0_66 = v0_42.a();
        String v3_47 = com.yunke.lib_common.file.FileUtil.INSTANCE;
        String v4_0 = v3_47.getLogPath();
        java.util.List v5_4 = new StringBuilder("getLogPath=");
        v5_4.append(v4_0);
        com.yunke.lib_common.util.LogUtil.i("getLogPath", v5_4.toString());
        String v3_15 = v3_47.getLogPath();
        h25 v2_12 = new ij1();
        v2_12.a = v3_15;
        v2_12.b = new q40(20);
        v2_12.c = new yk(new mc4(11));
        v2_12.d = new tg1(3);
        String v3_38 = new k93();
        java.util.List v5_18 = new java.util.ArrayList(4);
        android.net.NetworkRequest$Builder v7_4 = k93.b.matcher("{d MM-dd HH:mm:ss.SSS} {t}: {m}");
        while (v7_4.find()) {
            v5_18.add(v7_4.group(1));
        }
        android.net.NetworkRequest$Builder v7_6 = new java.util.ArrayList(v5_18.size());
        int v8_3 = v5_18.size();
        int v11 = 0;
        while (v11 < v8_3) {
            int v15_4;
            String v13_0 = v5_18.get(v11);
            v11++;
            String v13_1 = ((String) v13_0);
            String v14_1 = ee.i("{", v13_1, "}");
            String v13_2 = v13_1.trim();
            if ((!v13_2.startsWith("d ")) || (v13_2.length() <= 2)) {
                if (!v13_2.equals("d")) {
                    v15_4 = 0;
                } else {
                    v15_4 = new g93(v14_1, "yyyy-MM-dd HH:mm:ss.SSS");
                }
            } else {
                v15_4 = new g93(v14_1, v13_2.substring(2));
            }
            int v12_10;
            if (v15_4 == 0) {
                if (!v13_2.equals("l")) {
                    if (!v13_2.equals("L")) {
                        v12_10 = 0;
                    } else {
                        v12_10 = new h93(v14_1, 1);
                    }
                } else {
                    v12_10 = new h93(v14_1, 0);
                }
                if (v12_10 == 0) {
                    if (!v13_2.equals("t")) {
                        v12_10 = 0;
                    } else {
                        v12_10 = new i93(v14_1, 1);
                    }
                    if (v12_10 == 0) {
                        if (!v13_2.equals("m")) {
                            v12_10 = 0;
                        } else {
                            v12_10 = new i93(v14_1, 0);
                        }
                        if (v12_10 == 0) {
                            v12_10 = 0;
                        }
                    }
                }
            } else {
                v12_10 = v15_4;
            }
            if (v12_10 != 0) {
                v7_6.add(v12_10);
            }
        }
        v3_38.a = v7_6;
        if (v7_6.size() == 0) {
            dw2.g("No recognizable parameter found in the pattern ".concat("{d MM-dd HH:mm:ss.SSS} {t}: {m}"));
            return;
        } else {
            v2_12.e = new cs1(v3_38, 18);
            if (v2_12.b == null) {
                v2_12.b = new b3(12);
            }
            if (v2_12.c == null) {
                v2_12.c = new yk(new tg1(4));
            }
            if (v2_12.d == null) {
                v2_12.d = new tg1(16);
            }
            if (v2_12.f == null) {
                v2_12.f = new qf(13);
            }
            h25 v2_0 = new pe3[1];
            v2_0[0] = new lj1(v2_12);
            if (y35.d) {
                mc3.a.d("XLog is already initialized, do not initialize again");
            }
            y35.d = 1;
            y35.b = v0_66;
            String v3_3 = new cs1(28, 0);
            v3_3.b = v2_0;
            y35.c = v3_3;
            h25 v2_2 = new sb3(27, 0);
            v2_2.b = v0_66;
            v2_2.c = v3_3;
            y35.a = v2_2;
            com.yunke.lib_common.util.LogUtil.INSTANCE.setXLogInitialized();
            com.yunke.module_db.ReportRetryDatabase.Companion.init(this);
            com.yunke.module_db.YunkePushMsgDatabase.Companion.init(this);
            com.yunke.module_db.AppRoomDataBase.Companion.init(this);
            com.yunke.lib_common.log.ProcessExitRecorder.INSTANCE.onColdStart(this);
            com.yunke.lib_common.util.ForegroundActivityTracker.INSTANCE.install(this);
            this.registerComponentCallbacks(new g());
            h25 v2_4 = this.getApplicationInfo().processName;
            String v3_4 = this.isDeviceProtectedStorage();
            java.util.List v5_6 = new StringBuilder("AIApplication onCreate: process: ");
            v5_6.append(v2_4);
            v5_6.append(", isDeviceProtectedStorage=");
            v5_6.append(v3_4);
            com.yunke.lib_common.util.LogUtil.w("AIApplication", v5_6.toString());
            com.yunke.lib_common.util.LogUtil.w("AIApplication", "当前渠道:official,");
            String v0_10 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            v0_10.setTestEnv(0);
            v0_10.init();
            String v0_11 = com.yunke.lib_http.account.AccountReadySync.INSTANCE;
            v0_11.setOnAccountReady(new f(this, 0));
            v0_11.start(this);
            com.yunke.lib_common.util.LogUtil.w("BleAccountManager", "获取蓝牙版本 蓝牙用户信息  11111111");
            String v0_14 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("key_ble_user_info");
            ec4.w("获取蓝牙版本 蓝牙用户信息  userStr=", v0_14, "BleAccountManager");
            if ((v0_14 != null) && (v0_14.length() > 0)) {
                if (com.yunke.lib_common.util.GSonUtil.fromJson(v0_14, xw) != null) {
                    throw new ClassCastException();
                } else {
                    com.yunke.lib_common.util.LogUtil.w("BleAccountManager", "获取蓝牙版本 蓝牙用户信息  cachedToken=null");
                }
            }
            rs.H2 = new b3(5);
            rs.I2 = new gq();
            String v0_26 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            String v3_13 = (v0_26.isBluetoothMode() ^ 1);
            java.util.List v5_9 = new StringBuilder("BleAccountManager initialized, isLoggedIn=");
            v5_9.append(v3_13);
            com.yunke.lib_common.util.LogUtil.i("BleAccountManager", v5_9.toString());
            try {
                if ((lt4.c == null) && (lt4.c == null)) {
                    java.util.List v5_10 = this.getApplicationContext();
                    v5_10.getClass();
                    lt4.c = new lt4(v5_10);
                    com.yunke.lib_common.util.LogUtil.i("UsbAudioBridge", "UsbAudioBridge 初始化完成");
                }
            } catch (String v0_27) {
                throw v0_27;
            }
            h75.r0(this);
            String v3_21 = v0_26.isNormalAppMode();
            a75.e = v3_21;
            if (v3_21 == null) {
                com.yunke.lib_common.util.LogUtil.w("AIApplication", "当前版本：工作手机版本");
            } else {
                String v0_30;
                if (!v0_26.isTutuMode()) {
                    v0_30 = "蓝牙声卡";
                } else {
                    v0_30 = "图图智控";
                }
                ec4.o("当前版本：普通APP版本（", v0_30, "）", "AIApplication");
            }
            String v3_24;
            com.alibaba.android.arouter.launcher.ARouter.openDebug();
            com.alibaba.android.arouter.launcher.ARouter.openLog();
            com.alibaba.android.arouter.launcher.ARouter.init(this);
            String v0_31 = com.yunke.aioutbound.bridge.VoiceBrowserBridge.a;
            l71.a0 = v0_31;
            if (v0_31 == null) {
                v3_24 = "cleared";
            } else {
                v3_24 = "registered";
            }
            com.yunke.lib_common.util.LogUtil.w("DoubaoSocket", "setVoiceBrowserCallback: ".concat(v3_24));
            q61.B0 = v0_31;
            com.yunke.lib_common.util.LogUtil.w("AIApplication", "VoiceBrowserBridge 已注入");
            q40.H(6, "action_init", 0, 0);
            com.yunke.lib_common.log.AppCrashHandler.INSTANCE.init(this);
            xs3.j().b = this;
            String v3_28 = this.getApplicationContext();
            g33.e = v3_28;
            v3_28.getClass();
            if (!g33.d(v3_28)) {
                com.yunke.lib_common.util.LogUtil.i("OfficePcmCache", "all PCM cached, skip prefetch");
            } else {
                java.util.List v5_14 = g33.d;
                if (v5_14.compareAndSet(0, 1)) {
                    String v0_41;
                    String v0_40 = v3_28.getSystemService("connectivity");
                    if (!(v0_40 instanceof android.net.ConnectivityManager)) {
                        v0_41 = 0;
                    } else {
                        v0_41 = ((android.net.ConnectivityManager) v0_40);
                    }
                    if (v0_41 != null) {
                        e33 v6_5 = new e33(0);
                        g33.f = v6_5;
                        try {
                            v0_41.registerNetworkCallback(new android.net.NetworkRequest$Builder().addCapability(12).build(), v6_5);
                            com.yunke.lib_common.util.LogUtil.i("OfficePcmCache", "network listener registered for PCM prefetch");
                        } catch (String v0_44) {
                            v5_14.set(0);
                            g33.f = 0;
                            ec4.n("registerNetworkCallback failed: ", v0_44.getMessage(), "OfficePcmCache");
                        }
                    } else {
                        v5_14.set(0);
                    }
                }
                g33.g(v3_28);
            }
            sk.b(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType(), this);
            sk.b(com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType(), this);
            new u15(h25.a(this), "upgrade_check_work", 2, java.util.Collections.singletonList(((z93) new r43(com.yunke.aioutbound.worker.UpgradeCheckWorker, 30).a())), 0).a();
            com.yunke.lib_common.util.LogUtil.i("js4", "已注册定时升级检测，间隔 30min");
            com.yunke.lib_common.util.ReportRetryCutoff.INSTANCE.recordFirstUpgradeIfNeeded(this);
            com.yunke.aioutbound.worker.ReportRetryWorker.Companion.getClass();
            new u15(h25.a(this), "report_retry_work", 2, java.util.Collections.singletonList(((z93) new r43(com.yunke.aioutbound.worker.ReportRetryWorker, 15).a())), 0).a();
            com.yunke.lib_common.util.LogUtil.w("ReportRetryWorker", "startPeriodicRetry enqueued");
            com.yunke.lib_call.postcall.DefaultDataReportService.a.getClass();
            com.yunke.lib_common.util.LogUtil.w("DataReportService", "init: data report service initialized");
            return;
        }
    }
}
