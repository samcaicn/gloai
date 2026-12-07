package com.yunke.lib_call.service;
public class CallingService extends android.app.Service implements i33, yc4, th {
    public static final String[] N0;
    public static volatile boolean O0;
    public static final java.util.List P0;
    public static volatile java.util.ArrayList Q0;
    public kotlinx.coroutines.Job A;
    public boolean A0;
    public final kotlinx.coroutines.channels.Channel B;
    public boolean B0;
    public h C;
    public kotlinx.coroutines.Job C0;
    public kotlinx.coroutines.Job D0;
    public final gl2 E;
    public String E0;
    public boolean F;
    public int F0;
    public volatile String G;
    public com.yunke.lib_call.window.MessageWindow G0;
    public boolean H;
    public volatile boolean H0;
    public com.yunke.lib_call.window.LoadingWindow I;
    public final r80 I0;
    public com.yunke.lib_call.window.RiskCheckWindow J;
    public volatile int J0;
    public long K;
    public volatile String K0;
    public volatile boolean L;
    public final java.util.LinkedHashSet L0;
    public final java.util.ArrayList M;
    public kotlinx.coroutines.Job M0;
    public boolean N;
    public volatile boolean O;
    public volatile boolean P;
    public long Q;
    public long R;
    public String S;
    public String T;
    public final long U;
    public final com.yunke.lib_call.service.CallingService$bridgeCallback$1 V;
    public tc1 W;
    public gp4 X;
    public o34 Y;
    public wd Z;
    public final String a;
    public kotlinx.coroutines.Job a0;
    public android.telecom.TelecomManager b;
    public kotlinx.coroutines.Job b0;
    public final kotlinx.coroutines.CoroutineScope c;
    public kotlinx.coroutines.Job c0;
    public final kotlinx.coroutines.CoroutineScope d;
    public boolean d0;
    public final kotlinx.coroutines.CoroutineScope e;
    public kotlinx.coroutines.Job e0;
    public final xi2 f;
    public long f0;
    public si g;
    public int g0;
    public fj2 h;
    public int h0;
    public kc0 i;
    public int i0;
    public v04 j;
    public int j0;
    public boolean k;
    public int k0;
    public final java.util.HashMap l;
    public long l0;
    public final java.util.ArrayList m;
    public boolean m0;
    public final java.util.concurrent.ExecutorService n;
    public kotlinx.coroutines.Job n0;
    public lt2 o;
    public kotlinx.coroutines.Job o0;
    public com.yunke.lib_call.service.CallingService p;
    public kotlinx.coroutines.Job p0;
    public int q;
    public boolean q0;
    public boolean r;
    public kotlinx.coroutines.Job r0;
    public final int s;
    public com.yunke.module_api.bean.ARTCAICallBean s0;
    public int t;
    public boolean t0;
    public String u;
    public long u0;
    public String v;
    public String v0;
    public String w;
    public int w0;
    public j4 x;
    public long x0;
    public i8 y;
    public int y0;
    public final java.util.ArrayList z;
    public boolean z0;

    static CallingService()
    {
        String v3 = "Unable to resolve host";
        String v5 = "timed out";
        String v7 = "Failed to connect";
        String v9 = "No address associated with hostname";
        String v11 = "Connection reset";
        String v13 = "SSLHandshake";
        String v15 = "javax.net.ssl";
        String v17 = "SocketTimeout";
        String v19 = "ConnectException";
        com.yunke.lib_call.service.CallingService.N0 = new String[] {"No network connection available", "unexpected end of stream"});
        com.yunke.lib_call.service.CallingService.P0 = kotlin.collections.CollectionsKt.listOf(new String[] {com.yunke.module_api.bean.HangupTaskEnum.WECHAT.getType(), com.yunke.module_api.bean.HangupTaskEnum.WECOM.getType(), com.yunke.module_api.bean.HangupTaskEnum.SMS.getType()}));
        com.yunke.lib_call.service.CallingService.Q0 = new java.util.ArrayList();
        return;
    }

    public CallingService()
    {
        this.a = "channel_ai_call";
        this.c = ax3.y(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0));
        this.d = ax3.y(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0));
        this.e = ax3.y(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0));
        this.f = new xi2(this);
        this.j = v04.c;
        this.l = new java.util.HashMap();
        this.m = new java.util.ArrayList();
        String v2_11 = java.util.concurrent.Executors.newSingleThreadExecutor();
        v2_11.getClass();
        this.n = v2_11;
        this.r = 1;
        this.s = 3;
        this.u = "";
        this.v = "";
        this.w = "";
        this.z = new java.util.ArrayList();
        this.B = kotlinx.coroutines.channels.ChannelKt.Channel$default(160, kotlinx.coroutines.channels.BufferOverflow.DROP_OLDEST, 0, 4, 0);
        this.E = new gl2();
        this.M = new java.util.ArrayList();
        this.N = 1;
        this.S = "";
        this.T = "";
        this.U = 200;
        this.V = new com.yunke.lib_call.service.CallingService$bridgeCallback$1(this);
        this.v0 = "";
        this.I0 = new r80(this);
        this.L0 = new java.util.LinkedHashSet();
        return;
    }

    public static boolean B0()
    {
        int v0_5 = tm2.F(p70.j.getType());
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_5, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_5, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode())) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_5, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_5, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_5, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean C0()
    {
        if (p70.j == com.yunke.module_api.bean.CallTypeEnum.CALL_IN) {
            int v0_5 = android.os.Build.MANUFACTURER;
            if (v0_5 == 0) {
                v0_5 = "";
            }
            String v1_4 = java.util.Locale.getDefault();
            v1_4.getClass();
            int v0_1 = v0_5.toLowerCase(v1_4);
            v0_1.getClass();
            if ((kotlin.text.StringsKt.q(v0_1, "motorola")) || (kotlin.text.StringsKt.q(v0_1, "moto"))) {
                return 1;
            }
        }
        return 0;
    }

    public static boolean D0()
    {
        if (com.yunke.lib_call.service.CallingService.Y()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(p70.j.getType()), com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                if (!p70.k()) {
                    return 0;
                } else {
                    boolean v0_4 = p70.j(0);
                    if ((!v0_4) || (v0_4.isBaiRongTask() != 1)) {
                        return 0;
                    }
                }
            }
            return 1;
        }
        return 0;
    }

    public static synthetic void G(com.yunke.lib_call.service.CallingService p6, String p7, String p8, g70 p9, int p10)
    {
        if ((p10 & 2) != 0) {
            p8 = 0;
        }
        if ((p10 & 4) != 0) {
            p9 = new g70(9);
        }
        p6.F(p7, p8, p9, 0, new g70(10));
        return;
    }

    public static boolean W()
    {
        int v0_2 = hy.a.ordinal();
        if ((v0_2 == 1) || ((v0_2 == 2) || (v0_2 == 3))) {
            return 1;
        } else {
            return 0;
        }
    }

    public static boolean Y()
    {
        if ((!v2.c()) || (!tm2.V(p70.j.getType()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean Z(String p2)
    {
        String v0_0 = com.yunke.lib_common.util.PhoneUtil.INSTANCE;
        boolean v2_3 = v0_0.normalizePhone(p2);
        String v0_1 = v0_0.normalizePhone(p70.i());
        if ((v2_3.length() != 0) && (v0_1.length() != 0)) {
            return kotlin.jvm.internal.Intrinsics.areEqual(v2_3, v0_1);
        } else {
            return 1;
        }
    }

    public static final Object g(com.yunke.lib_call.service.CallingService p12, gp4 p13, kotlin.coroutines.jvm.internal.ContinuationImpl p14)
    {
        boolean v0_1;
        p12.getClass();
        if (!(p14 instanceof com.yunke.lib_call.service.a)) {
            v0_1 = new com.yunke.lib_call.service.a(p12, p14);
        } else {
            v0_1 = ((com.yunke.lib_call.service.a) p14);
            Object v1_2 = ((com.yunke.lib_call.service.a) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.service.a) p14).label = (v1_2 - -2147483648);
            }
        }
        int v14_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.MainCoroutineDispatcher v2_0 = v0_1.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            v0_1.L$0 = p13;
            v0_1.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(3000, v0_1) != v1_1) {
                com.yunke.lib_common.util.LogUtil.i("CallingService", "图图智控: 尝试重连...");
                p13.b();
                int v14_4 = p13.a();
                if (v14_4 == 0) {
                    com.yunke.lib_common.util.LogUtil.w("CallingService", "图图智控: 重连失败，降级为蓝牙声卡模式");
                    p12.X = 0;
                    p12.Y = 0;
                    o34.c = 0;
                    uk1.A = 0;
                    uk1.B = 0;
                    uk1.C = "";
                    com.yunke.lib_http.account.AccountManage.INSTANCE.setBluetoothMode(com.yunke.lib_http.account.AccountManage$DeviceModeEnum.BLUETOOTH);
                    a75.e = 1;
                    kotlinx.coroutines.MainCoroutineDispatcher v2_5 = kotlinx.coroutines.Dispatchers.getMain();
                    i80 v4_2 = new i80(p12, 0);
                    v0_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p13);
                    v0_1.Z$0 = v14_4;
                    v0_1.label = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v2_5, v4_2, v0_1) == v1_1) {
                        return v1_1;
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.i("CallingService", "图图智控: 重连成功");
                    p12.X = p13;
                    int v14_6 = p12.C;
                    if (v14_6 != 0) {
                        int v14_8;
                        int v14_7 = v14_6.b;
                        if (!(v14_7 instanceof com.yunke.lib_call.tutu.TutuAudioManage)) {
                            v14_8 = 0;
                        } else {
                            v14_8 = ((com.yunke.lib_call.tutu.TutuAudioManage) v14_7);
                        }
                        if (v14_8 != 0) {
                            v14_8.b = p13;
                        }
                    }
                    kotlinx.coroutines.BuildersKt.launch$default(p12.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new h80(p12, 0), 2, 0);
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                p13 = ((gp4) v0_1.L$0);
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v2_0 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(v14_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final boolean h(com.yunke.lib_call.service.CallingService p4)
    {
        p4.getClass();
        com.yunke.lib_common.util.LogUtil.w("CallingService", "initTutuConnection: 开始连接图图智控");
        com.yunke.lib_http.account.AccountManage$DeviceModeEnum v0_6 = new gp4();
        if (!v0_6.a()) {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "initTutuConnection: 连接失败，降级为蓝牙声卡模式");
            com.yunke.lib_http.account.AccountManage.INSTANCE.setBluetoothMode(com.yunke.lib_http.account.AccountManage$DeviceModeEnum.BLUETOOTH);
            a75.e = 1;
            return 0;
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "initTutuConnection: 连接成功");
            p4.X = v0_6;
            l2 v1_2 = new o34(v0_6, 7);
            p4.Y = v1_2;
            o34.c = v1_2;
            v0_6.e = new zq(26);
            v0_6.f = new l2(5, p4, v0_6);
            com.yunke.lib_common.util.LogUtil.i("TutuReadyNotifier", "已发送图图智控就绪事件");
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_tutu_ready").postLiveData(Boolean.TRUE);
            return 1;
        }
    }

    public static final Object i(com.yunke.lib_call.service.CallingService p16, kotlin.coroutines.jvm.internal.ContinuationImpl p17)
    {
        com.yunke.lib_call.service.b v2_1;
        p16.getClass();
        if (!(p17 instanceof com.yunke.lib_call.service.b)) {
            v2_1 = new com.yunke.lib_call.service.b(p16, p17);
        } else {
            v2_1 = ((com.yunke.lib_call.service.b) p17);
            kotlin.Unit v3_2 = ((com.yunke.lib_call.service.b) p17).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.service.b) p17).label = (v3_2 - -2147483648);
            }
        }
        boolean v4_3;
        String v6_0;
        int v1_5;
        String v0_12 = v2_1.result;
        kotlin.Unit v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v4_0 = v2_1.label;
        try {
            if (!v4_0) {
                kotlin.ResultKt.throwOnFailure(v0_12);
                try {
                    p16.S0();
                } catch (String v0_13) {
                    ec4.w("Moto downlink kick: stop AudioTrack error: ", v0_13.getMessage(), "CallingService");
                }
                int v14_1;
                if (com.yunke.lib_call.accessibility.CallAccessibilityService.o == null) {
                    v14_1 = 0;
                } else {
                    v14_1 = 1;
                }
                ec4.v(ec4.h("Moto downlink kick: 开始 brand=", android.os.Build$VERSION.SDK_INT, android.os.Build.MANUFACTURER, " sdk=", " a11y="), v14_1, "CallingService");
                v2_1.label = 1;
                v0_12 = p16.a0(v2_1);
                if (v0_12 != v3_1) {
                    v4_3 = ((Boolean) v0_12).booleanValue();
                    if (!v4_3) {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "Moto downlink kick: 无障碍通路失败，回退 AudioManager 通路");
                        String v0_20 = p16.getSystemService("audio");
                        if (!(v0_20 instanceof android.media.AudioManager)) {
                            v6_0 = 0;
                        } else {
                            v6_0 = ((android.media.AudioManager) v0_20);
                        }
                        if (v6_0 != null) {
                            v1_5 = com.yunke.lib_call.service.CallingService.r0(v6_0);
                            if (v1_5 != 0) {
                                v2_1.L$0 = v6_0;
                                v2_1.Z$0 = v4_3;
                                v2_1.Z$1 = v1_5;
                                v2_1.label = 3;
                                if (kotlinx.coroutines.DelayKt.delay(500, v2_1) != v3_1) {
                                    if (android.os.Build$VERSION.SDK_INT < 31) {
                                        try {
                                            v6_0.setSpeakerphoneOn(0);
                                        } catch (String v0_4) {
                                            ec4.w("Moto kick: setSpeakerphoneOn(false) error: ", v0_4.getMessage(), "CallingService");
                                        }
                                    } else {
                                        try {
                                            zh.o(v6_0);
                                        } catch (String v0_2) {
                                            ec4.w("Moto kick: clearCommunicationDevice error: ", v0_2.getMessage(), "CallingService");
                                        }
                                    }
                                    com.yunke.lib_common.util.LogUtil.w("CallingService", "Moto downlink kick: AudioManager 已关闭扬声器");
                                    v2_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v6_0);
                                    v2_1.Z$0 = v4_3;
                                    v2_1.Z$1 = v1_5;
                                    v2_1.label = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(200, v2_1) != v3_1) {
                                        v3_1 = kotlin.Unit.INSTANCE;
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.lib_common.util.LogUtil.w("CallingService", "Moto downlink kick: AudioManager 打开扬声器失败");
                                v3_1 = kotlin.Unit.INSTANCE;
                            }
                        } else {
                            com.yunke.lib_common.util.LogUtil.w("CallingService", "Moto downlink kick skipped: AudioManager=null");
                            v3_1 = kotlin.Unit.INSTANCE;
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "Moto downlink kick: 无障碍点击通路完成");
                        v2_1.Z$0 = v4_3;
                        v2_1.label = 2;
                        if (kotlinx.coroutines.DelayKt.delay(200, v2_1) != v3_1) {
                            v3_1 = kotlin.Unit.INSTANCE;
                        }
                    }
                }
            } else {
                if (v4_0 == 1) {
                    kotlin.ResultKt.throwOnFailure(v0_12);
                } else {
                    if (v4_0 == 2) {
                        kotlin.ResultKt.throwOnFailure(v0_12);
                    } else {
                        if (v4_0 == 3) {
                            v1_5 = v2_1.Z$1;
                            v4_3 = v2_1.Z$0;
                            v6_0 = ((android.media.AudioManager) v2_1.L$0);
                            kotlin.ResultKt.throwOnFailure(v0_12);
                        } else {
                            if (v4_0 != 4) {
                                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                                return 0;
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_12);
                            }
                        }
                    }
                }
            }
        } catch (String v0_10) {
            ec4.w("Moto downlink kick error: ", v0_10.getMessage(), "CallingService");
        }
        return v3_1;
    }

    public static final void j(com.yunke.lib_call.service.CallingService p8, String p9)
    {
        p8.getClass();
        String v0_8 = new StringBuilder(" endCall() 外呼宝(HFP) BLE 挂断失败（疑似外呼宝掉线）type=");
        v0_8.append(p9);
        v0_8.append("，尝试系统挂断兜底");
        com.yunke.lib_common.util.LogUtil.e("CallingService", v0_8.toString());
        kotlinx.coroutines.MainCoroutineDispatcher v2_0 = 0;
        String v0_7;
        String v0_11;
        if (af2.m(p8, "android.permission.ANSWER_PHONE_CALLS") != 0) {
            v0_7 = 0;
            v0_11 = kotlin.Result.constructor-impl(Boolean.valueOf(v0_7));
        } else {
            String v0_3 = p8.b;
            if ((v0_3 == null) || (v0_3.isInCall() != 1)) {
            } else {
                String v0_5 = p8.b;
                if ((v0_5 == null) || (v0_5.endCall() != 1)) {
                } else {
                    v0_7 = 1;
                }
            }
        }
        if (kotlin.Result.isFailure-impl(v0_11)) {
            v0_11 = Boolean.FALSE;
        }
        String v0_14 = ((Boolean) v0_11).booleanValue();
        int v4_2 = new StringBuilder(" endCall() 外呼宝(HFP) 系统挂断兜底结果=");
        v4_2.append(v0_14);
        v4_2.append("（false 表示通话在异机/无法本机挂断）");
        com.yunke.lib_common.util.LogUtil.w("CallingService", v4_2.toString());
        if ((hy.a == r60.d) && ((s63.r()) && ((!s63.m) && (!s63.n)))) {
            v2_0 = 1;
        }
        if ((v0_14 == null) && (v2_0 != null)) {
            ec4.w(" endCall() 外呼宝已无通话且本机无法挂断，结束本地占用 type=", p9, "CallingService");
            kotlinx.coroutines.BuildersKt.launch$default(p8.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new r90(p8, 0), 2, 0);
        }
        return;
    }

    public static final Object k(com.yunke.lib_call.service.CallingService p27, String p28, String p29, kotlin.jvm.functions.Function1 p30, kotlin.coroutines.jvm.internal.ContinuationImpl p31)
    {
        int v2_2;
        p27.getClass();
        if (!(p31 instanceof com.yunke.lib_call.service.d)) {
            v2_2 = new com.yunke.lib_call.service.d(p27, p31);
        } else {
            v2_2 = ((com.yunke.lib_call.service.d) p31);
            int v3_7 = ((com.yunke.lib_call.service.d) p31).label;
            if ((v3_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.service.d) p31).label = (v3_7 - -2147483648);
            }
        }
        kotlin.jvm.functions.Function1 v22;
        com.yunke.lib_common.util.ToastUtils v0_1;
        int v9_0;
        int v20_0;
        int v2_1;
        String v21_0;
        String v5_0;
        int v2_3;
        com.yunke.lib_common.util.ToastUtils v0_7;
        String v6_0;
        long v4_0;
        String v23_1;
        android.content.Context v1_15;
        String v23_0;
        int v18_0;
        kotlin.Unit v28_1;
        String v6_2;
        android.content.Context v1_16;
        int v18_1;
        boolean v8_0;
        String v13_0;
        int v3_0;
        boolean v19_1;
        String v13_2;
        int v3_2;
        android.content.Context v1_5;
        android.content.Context v1_14 = v2_2.result;
        int v3_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v4_2 = v2_2.label;
        boolean v8_1 = " 连续失败=";
        int v9_1 = " snapshot=";
        String v10_0 = " connState=";
        if (v4_2 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_14);
            android.content.Context v1_23 = pq.o.l(p27);
            long v4_10 = v1_23.a;
            String v5_13 = android.os.SystemClock.elapsedRealtime();
            String v7_8 = v1_23.a.Q();
            String v13_6 = v1_23.a.M;
            rs v14_1 = v4_10.c.getValue();
            int v18_4 = v1_23;
            android.content.Context v1_27 = v4_10.h();
            boolean v19_5 = v2_2;
            int v2_34 = v4_10.A();
            int v20_3 = v4_10;
            long v4_14 = p27.J0;
            String v21_2 = v5_13;
            v0_7 = p28;
            v23_1 = v3_3;
            v3_0 = p29;
            String v5_16 = qq0.m("【BLE门禁自愈】开始 phone=", p28, " 原因=", p29, " connected=");
            qq0.z(v5_16, v7_8, " authed=", v13_6, " connState=");
            v5_16.append(v14_1);
            v5_16.append(" snapshot=");
            v5_16.append(v1_27);
            v5_16.append(" cachedAddr=");
            v5_16.append(v2_34);
            v5_16.append(" 连续失败=");
            v5_16.append(v4_14);
            v5_16.append(" timeout=20000ms");
            com.yunke.lib_common.util.LogUtil.e("CallingService", v5_16.toString());
            v28_1 = "";
            v6_2 = (v21_2 + 20000);
            v2_1 = v18_4;
            v4_0 = v19_5;
            v5_0 = v20_3;
            v13_2 = v21_2;
            v18_1 = 0;
            v1_16 = p30;
            if (android.os.SystemClock.elapsedRealtime() >= v6_2) {
                int v9_2;
                boolean v19_4 = v8_1;
                int v20_1 = v9_1;
                String v21_1 = v10_0;
                String v6_4 = (android.os.SystemClock.elapsedRealtime() - v13_2);
                long v4_4 = v2_1.a.Q();
                int v2_5 = v2_1.a.M;
                boolean v8_3 = v5_0.c.getValue();
                if (v18_1 == 0) {
                    v9_2 = 0;
                } else {
                    v9_2 = 1;
                }
                String v5_3 = v5_0.h();
                String v6_5 = s12.n(v6_4, "【BLE门禁自愈】失败：等待 ", "ms 通路仍未恢复 phone=", v0_7);
                v6_5.append(" connected=");
                v6_5.append(v4_4);
                v6_5.append(" authed=");
                v6_5.append(v2_5);
                v6_5.append(v21_1);
                v6_5.append(v8_3);
                v6_5.append(" reconnectKicked=");
                v6_5.append(v9_2);
                com.yunke.lib_common.util.LogUtil.e("CallingService", s12.l(v6_5, " lastDetail=", v28_1, v20_1, v5_3));
                if (a73.c != null) {
                    ec4.w("取消：bleGateRecoveryFailure phone=", a73.d, "OutboundBroadcastWatchdog");
                }
                int v2_12 = a73.c;
                if (v2_12 != 0) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v2_12, 0, 1, 0);
                }
                a73.c = 0;
                a73.d = 0;
                int v2_14 = new StringBuilder("ble_gate_recovery_timeout phone=");
                v2_14.append(v0_7);
                if (g2.Z(v2_14.toString())) {
                    p27.J0 = (p27.J0 + 1);
                    int v2_19 = p27.J0;
                    String v5_8 = g2.b.size();
                    int v2_20 = ec4.h("【BLE门禁自愈】号码已回队首（不吞号） phone=", v2_19, v0_7, v19_4, "/3 queue=");
                    v2_20.append(v5_8);
                    com.yunke.lib_common.util.LogUtil.e("CallingService", v2_20.toString());
                    if (p27.J0 < 3) {
                        if (!wy3.d()) {
                            wy3.f("BLE门禁_回退delayExecute");
                            g2.x(Math.max(1000, tm2.m(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType())), "BLE门禁自愈失败重试");
                        } else {
                            wy3.M();
                        }
                        com.yunke.lib_common.util.ToastUtils.INSTANCE.show(com.yunke.lib_call.CallApp.INSTANCE.getContext(), v3_0, 0);
                    } else {
                        String v5_12;
                        int v2_25 = p27.J0;
                        int v3_5 = new StringBuilder("【BLE门禁自愈】连续 ");
                        v3_5.append(v2_25);
                        v3_5.append(" 次恢复失败，判定外呼宝无法自动恢复，暂停任务保号（号码在队首，恢复后可继续） phone=");
                        v3_5.append(v0_7);
                        com.yunke.lib_common.util.LogUtil.e("CallingService", v3_5.toString());
                        p27.J0 = 0;
                        g2.o0("ble_gate_unrecoverable", 0);
                        com.yunke.lib_common.util.ToastUtils v0_17 = p27.y;
                        if (v0_17 != null) {
                            v5_12 = v0_17;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("addWxHelper");
                            v5_12 = 0;
                        }
                        v5_12.j("BLE门禁无法恢复暂停外呼");
                        com.yunke.lib_common.util.ToastUtils.INSTANCE.show(com.yunke.lib_call.CallApp.INSTANCE.getContext(), "外呼宝连接无法恢复，任务已暂停，请检查外呼宝后重新开始", 0);
                    }
                } else {
                    int v2_31 = new StringBuilder("【BLE门禁自愈】无当前任务可回队，按原拨打异常逻辑收尾 phone=");
                    v2_31.append(v0_7);
                    com.yunke.lib_common.util.LogUtil.w("CallingService", v2_31.toString());
                    p27.p(v3_0);
                }
                return kotlin.Unit.INSTANCE;
            } else {
                v19_1 = v8_1;
                if ((v2_1.a.Q()) || ((!v5_0.r()) || (v18_1 != 0))) {
                    v8_0 = v18_1;
                } else {
                    ec4.w("【BLE门禁自愈】已发起免扫描定向重连 phone=", v0_7, "CallingService");
                    v8_0 = 1;
                }
                v4_0.L$0 = v0_7;
                v4_0.L$1 = v3_0;
                v4_0.L$2 = v1_16;
                v4_0.L$3 = v2_1;
                v4_0.L$4 = v5_0;
                int v20_2 = v1_16;
                v4_0.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v28_1);
                v4_0.J$0 = v13_2;
                v4_0.J$1 = v6_2;
                v4_0.I$0 = v8_0;
                v4_0.label = 1;
                v6_0 = v23_1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v4_0) != v6_0) {
                    v1_5 = v0_7;
                    v21_0 = v10_0;
                    v0_1 = v20_2;
                    v20_0 = v9_1;
                    v9_0 = v13_2;
                    v13_0 = v6_2;
                    v4_0.L$0 = v1_5;
                    v4_0.L$1 = v3_0;
                    v4_0.L$2 = v0_1;
                    v4_0.L$3 = v2_1;
                    v4_0.L$4 = v5_0;
                    int v18_3 = v0_1;
                    v4_0.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v28_1);
                    v4_0.J$0 = v9_0;
                    v4_0.J$1 = v13_0;
                    v4_0.I$0 = v8_0;
                    v4_0.label = 2;
                    kotlin.jvm.functions.Function1 v16 = v1_5;
                    v23_0 = v2_1;
                    v22 = v3_0;
                    v1_15 = p27;
                    String v7_9 = fw.a.a(p27, 1000, v4_0);
                    if (v7_9 != v6_0) {
                        v2_3 = v16;
                        v3_2 = v18_3;
                        v18_0 = v7_9;
                        String v7_1 = ((cw) v18_0);
                        if (!(v7_1 instanceof com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Healthy)) {
                            com.yunke.lib_common.util.ToastUtils v0_6;
                            if (!(v7_1 instanceof com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Recovering)) {
                                if (!(v7_1 instanceof com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Unhealthy)) {
                                    wq1.q();
                                    return 0;
                                } else {
                                    v0_6 = ((com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Unhealthy) v7_1).b;
                                }
                            } else {
                                v0_6 = ((com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Recovering) v7_1).b;
                            }
                            v28_1 = v0_6;
                            v0_7 = v2_3;
                            v1_16 = v3_2;
                            v18_1 = v8_0;
                            v8_1 = v19_1;
                            v3_0 = v22;
                            v2_1 = v23_0;
                            v23_1 = v6_0;
                            v6_2 = v13_0;
                            v13_2 = v9_0;
                            v9_1 = v20_0;
                            v10_0 = v21_0;
                        } else {
                            com.yunke.lib_common.util.ToastUtils v0_25;
                            long v4_11 = android.os.SystemClock.elapsedRealtime();
                            if (!v8_0) {
                                v0_25 = 0;
                            } else {
                                v0_25 = 1;
                            }
                            long v4_13 = ec4.g((v4_11 - v9_0), "【BLE门禁自愈】成功：通路已恢复 phone=", v2_3, " 耗时=");
                            v4_13.append("ms reconnectKicked=");
                            v4_13.append(v0_25);
                            v4_13.append("，继续本通拨号");
                            com.yunke.lib_common.util.LogUtil.w("CallingService", v4_13.toString());
                            v1_15.J0 = 0;
                            v3_2.invoke(v2_3);
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
        } else {
            if (v4_2 == 1) {
                long v4_16 = v2_2.J$1;
                String v6_10 = v2_2.J$0;
                String v13_8 = ((String) v2_2.L$5);
                rs v14_3 = ((rs) v2_2.L$4);
                kotlin.Unit v28_3 = v2_2.I$0;
                long v29_3 = ((pq) v2_2.L$3);
                String v30_1 = ((kotlin.jvm.functions.Function1) v2_2.L$2);
                boolean v19_0 = ((String) v2_2.L$1);
                v1_5 = ((String) v2_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_14);
                v0_1 = v30_1;
                v20_0 = " snapshot=";
                v21_0 = " connState=";
                v9_0 = v6_10;
                v6_0 = v3_3;
                v3_0 = v19_0;
                v19_1 = " 连续失败=";
                v8_0 = v28_3;
                v28_1 = v13_8;
                v2_1 = v29_3;
                v4_0 = v2_2;
                v5_0 = v14_3;
                v13_0 = v4_16;
            } else {
                if (v4_2 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    long v4_1 = v2_2.I$0;
                    String v6_1 = v2_2.J$1;
                    String v13_1 = v2_2.J$0;
                    v5_0 = ((rs) v2_2.L$4);
                    v18_0 = v1_14;
                    kotlin.Unit v28_2 = ((pq) v2_2.L$3);
                    long v29_1 = ((kotlin.jvm.functions.Function1) v2_2.L$2);
                    String v30_2 = ((String) v2_2.L$1);
                    android.content.Context v1_13 = ((String) v2_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v18_0);
                    v23_0 = v28_2;
                    v22 = v30_2;
                    v19_1 = " 连续失败=";
                    v20_0 = " snapshot=";
                    v21_0 = " connState=";
                    v9_0 = v13_1;
                    v8_0 = v4_1;
                    v13_0 = v6_1;
                    v4_0 = v2_2;
                    v6_0 = v3_3;
                    v3_2 = v29_1;
                    v2_3 = v1_13;
                    v1_15 = p27;
                }
            }
        }
        return v6_0;
    }

    public static boolean r0(android.media.AudioManager p8)
    {
        if (android.os.Build$VERSION.SDK_INT >= 31) {
            int v0_1 = 0;
            String v1_7 = zh.m(p8);
            v1_7.getClass();
            String v1_2 = ((Iterable) v1_7).iterator();
            while (v1_2.hasNext()) {
                android.media.AudioDeviceInfo v5_1 = v1_2.next();
                if (((android.media.AudioDeviceInfo) v5_1).getType() == 2) {
                }
                v0_1 = ((android.media.AudioDeviceInfo) v5_1);
                if (v0_1 == 0) {
                    com.yunke.lib_common.util.LogUtil.w("CallingService", "Moto kick: 找不到 BUILTIN_SPEAKER，回退 setSpeakerphoneOn");
                } else {
                    try {
                        int v0_3 = zh.D(p8, v0_1);
                    } catch (int v0_4) {
                        ec4.w("Moto kick: setCommunicationDevice(speaker) error: ", v0_4.getMessage(), "CallingService");
                        v0_3 = 0;
                    }
                    ec4.p("Moto kick: setCommunicationDevice(BUILTIN_SPEAKER) ok=", "CallingService", v0_3);
                    if (v0_3 != 0) {
                        return 1;
                    }
                }
            }
            v5_1 = 0;
        }
        try {
            p8.setSpeakerphoneOn(1);
        } catch (String v8_1) {
            ec4.w("Moto kick: setSpeakerphoneOn(true) error: ", v8_1.getMessage(), "CallingService");
        }
        return 1;
    }

    public static void w0()
    {
        try {
            java.util.concurrent.atomic.AtomicLong v0_0 = h71.b();
        } catch (java.util.concurrent.atomic.AtomicLong v0_1) {
            ec4.w("重置音频时长统计失败: ", v0_1.getMessage(), "CallingService");
            return;
        }
        if (v0_0 == null) {
            return;
        } else {
            v0_0.l();
            v0_0.c.set(0);
            return;
        }
    }

    public static void x0(String p1)
    {
        if (!wy3.d()) {
            wy3.f("挂机后续拨_回退delayExecute");
            g2.y(p1);
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "定时外呼：挂机后续拨由 ScheduledTaskManage 统一调度，跳过 Service delayExecute reason=".concat(p1));
            wy3.M();
            return;
        }
    }

    public final void A(String p9, long p10, boolean p12)
    {
        if (p12 == 0) {
            this.v();
        } else {
            if (this.p0 != null) {
                ec4.w("delayHangUpUntilPlaybackEnd: 取消旧延迟挂断任务，保留 isHangUp tips=", p9, "CallingService");
                int v12_4 = this.p0;
                if (v12_4 != 0) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v12_4, 0, 1, 0);
                }
                this.p0 = 0;
            }
            this.A0 = 0;
        }
        this.p0 = kotlinx.coroutines.BuildersKt.launch$default(this.d, kotlinx.coroutines.Dispatchers.getIO(), 0, new x80(p10, this, p9, 0), 2, 0);
        return;
    }

    public final void A0(boolean p8)
    {
        StringBuilder v3_7 = pq.o.l(this).a.T;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_7, Boolean.TRUE)) {
            StringBuilder v4_2 = new StringBuilder("蓝牙模式切换免提: enable=");
            v4_2.append(p8);
            v4_2.append(", hpInserted=");
            v4_2.append(v3_7);
            com.yunke.lib_common.util.LogUtil.w("CallingService", v4_2.toString());
            StringBuilder v3_1 = com.yunke.lib_call.dialer.DialerInCallService.b;
            if (v3_1 == null) {
                boolean v2_2;
                if (com.yunke.lib_call.accessibility.CallAccessibilityService.o == null) {
                    v2_2 = 0;
                } else {
                    v2_2 = 1;
                }
                if (v2_2) {
                    boolean v2_3 = y35.Q(p8);
                    StringBuilder v3_4 = new StringBuilder("蓝牙模式切换免提: 使用无障碍点击, clicked=");
                    v3_4.append(v2_3);
                    v3_4.append(", enable=");
                    v3_4.append(p8);
                    com.yunke.lib_common.util.LogUtil.w("CallingService", v3_4.toString());
                    if (v2_3) {
                        return;
                    }
                }
                String v7_1 = this.getSystemService("audio");
                v7_1.getClass();
                ((android.media.AudioManager) v7_1).setSpeakerphoneOn(p8);
                String v7_3 = new StringBuilder;
                v7_3("蓝牙模式切换免提: 使用 AudioManager, isSpeakerphoneOn=");
                v7_3.append(p8);
                com.yunke.lib_common.util.LogUtil.w("CallingService", v7_3.toString());
                return;
            } else {
                String v7_5;
                if (p8 == null) {
                    v7_5 = 4;
                } else {
                    v7_5 = 8;
                }
                v3_1.h(v7_5);
                StringBuilder v8_2 = new StringBuilder("蓝牙模式切换免提: 使用 Telecom API, route=");
                v8_2.append(v7_5);
                com.yunke.lib_common.util.LogUtil.w("CallingService", v8_2.toString());
                return;
            }
        } else {
            String v7_9 = new StringBuilder;
            v7_9("蓝牙模式切换免提: 外呼宝已插入耳机，跳过手机端路由切换 (enable=");
            v7_9.append(p8);
            v7_9.append(")");
            com.yunke.lib_common.util.LogUtil.w("CallingService", v7_9.toString());
            return;
        }
    }

    public final void B()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            String v1_0;
            String v1_10 = this.I;
            if (v1_10 == null) {
                v1_0 = 0;
            } else {
                v1_10.dismiss();
                v1_0 = kotlin.Unit.INSTANCE;
            }
            String v1_3 = kotlin.Result.constructor-impl(v1_0);
            String v1_4 = kotlin.Result.exceptionOrNull-impl(v1_3);
            if (v1_4 != null) {
                ec4.n("隐藏loading失败: ", v1_4.getMessage(), "CallingService");
            }
            this.I = 0;
            return;
        } else {
            new android.os.Handler(android.os.Looper.getMainLooper()).post(new r70(this, 1));
            return;
        }
    }

    public final void C()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            if (this.J != null) {
                com.yunke.lib_common.util.LogUtil.w("CallingService", "收起「正在确认风险号」提示框");
                String v2_1;
                String v2_0 = this.J;
                if (v2_0 == null) {
                    v2_1 = 0;
                } else {
                    v2_0.dismiss();
                    v2_1 = kotlin.Unit.INSTANCE;
                }
                String v2_4 = kotlin.Result.constructor-impl(v2_1);
                String v2_5 = kotlin.Result.exceptionOrNull-impl(v2_4);
                if (v2_5 != null) {
                    ec4.n("收起风险号提示框失败: ", v2_5.getMessage(), "CallingService");
                }
                this.J = 0;
                return;
            } else {
                return;
            }
        } else {
            new android.os.Handler(android.os.Looper.getMainLooper()).post(new r70(this, 0));
            return;
        }
    }

    public final void D(String p9)
    {
        p9.getClass();
        this.F0 = 0;
        this.S0();
        this.u();
        if (!this.N) {
            com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
            if (!com.yunke.lib_call.remote.RemoteSessionManager.d()) {
                if (hy.a != r60.e) {
                    com.yunke.lib_common.util.LogUtil.w("CallingService", "endCall   自动挂断    走人工  中断拦截");
                    return;
                } else {
                    com.yunke.lib_common.util.LogUtil.w("CallingService", "endCall: 已断开+人工模式，强制清理窗口 type=".concat(p9));
                    j70.g();
                    return;
                }
            }
        }
        if (!this.N) {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "endCall   远程接管态，放行挂断指令 type=".concat(p9));
        }
        kotlinx.coroutines.MainCoroutineDispatcher v3_1 = new StringBuilder("endCall()  AI外呼挂断    type=");
        v3_1.append(p9);
        v3_1.append("  CallStatus=");
        v3_1.append(hy.a);
        v3_1.append("  isSipCall=");
        ec4.v(v3_1, hy.o, "CallingService");
        this.E.c();
        try {
            kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new c90(this, p9, 0), 2, 0);
            return;
        } catch (String v0_9) {
            String v8_1 = v0_9;
            v8_1.printStackTrace();
            StringBuilder v9_2 = new StringBuilder(" endCall() 挂断异常 e=");
            v9_2.append(v8_1);
            com.yunke.lib_common.util.LogUtil.w("CallingService", v9_2.toString());
            return;
        }
    }

    public final void E(String p6)
    {
        com.yunke.lib_http.account.AccountManage v0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if ((v0.isOutbotEarphoneMode()) && (!tm2.g0())) {
            String v1_6 = this.C;
            int v2_1 = 0;
            if (v1_6 != null) {
                pr1 v3 = v1_6.b;
                if ((v3 instanceof com.yunke.lib_call.manage.SIPAudioManage)) {
                    v2_1 = ((com.yunke.lib_call.manage.SIPAudioManage) v3);
                }
            }
            if ((v2_1 == 0) && ((v1_6 == null) || ((v1_6.b instanceof com.yunke.lib_call.earphone.EarphoneAudioManage) != 1))) {
                com.yunke.lib_common.util.LogUtil.w("CallingService", p6.concat("：外呼宝耳机模式但音频通路不是耳机，重建耳机通路"));
                a75.e = v0.isNormalAppMode();
                h v6_3 = this.C;
                if (v6_3 != null) {
                    v6_3.d();
                }
                this.P();
                h75.d0();
                this.Q();
            }
        }
        return;
    }

    public final void E0()
    {
        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new ma0(this, 0), 2, 0);
        q40.J(this);
        return;
    }

    public final void F(String p8, String p9, kotlin.jvm.functions.Function0 p10, String p11, kotlin.jvm.functions.Function0 p12)
    {
        this.y(new hw(p8, p9, p10, p11, p12, this), 1000);
        return;
    }

    public final void F0()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(p70.j.getType()), com.yunke.module_api.bean.WorkModelEnum.XIAO_LI.getCode())) {
            if (this.X()) {
                if ((!tm2.c0(p70.j.getType())) && ((!com.yunke.module_api.bean.WorkModelEnum.Companion.isXiaoOuFamily(tm2.F(p70.j.getType()))) && ((!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(p70.j.getType()), com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode())) && ((!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(p70.j.getType()), com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(p70.j.getType()), com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())))))) {
                    if (this.s0 != null) {
                        this.G0();
                        return;
                    } else {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "阿里百炼大模型 startARtcCall  mARTCAICallBean==null  延迟1s再查看");
                        this.y(new q70(this, 7), 1000);
                        return;
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("CallingService", "阿里百炼大模型 startARtcCall  使用豆豆/小欧/小蜜/探探/小天，直接返回");
                    return;
                }
            } else {
                com.yunke.lib_common.util.LogUtil.w("CallingService", "阿里百炼大模型 startARtcCall  mARTCAICallBean  没有网络，无法开始通话 ");
                return;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "startARtcCall 当前工作模型非阿里，直接返回 type=".concat(tm2.F(p70.j.getType())));
            return;
        }
    }

    public final void G0()
    {
        if (!p70.l()) {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "阿里百炼大模型 还没开始通话数据就过来了   延迟20s 判断是否接通");
            this.y(new q70(this, 16), 20000);
            return;
        } else {
            StringBuilder v3_0 = this.s0;
            if ((v3_0 != null) && (this.x == null)) {
                com.aliyun.aio.aio_env.AlivcEnv$GlobalEnv v16_1;
                int v18;
                int v12_14;
                String v17;
                this.t0 = 1;
                String v5_1 = new j4();
                this.x = v5_1;
                StringBuilder v6_0 = v3_0.getUserId();
                String v7_0 = v3_0.getAiAgentId();
                v5_1.c = this;
                jg4.n = 1;
                com.alivc.rtc.AliRtcEngineImpl v0_61 = new w2(7);
                v0_61.I = new x2();
                v0_61.d0 = 1;
                v0_61.e0 = 1;
                v0_61.J = new b3(0);
                v0_61.K = new b3(0);
                v0_61.L = 0;
                v0_61.M = 0;
                v0_61.N = 0;
                v0_61.O = 0;
                v0_61.Q = "";
                v0_61.R = 0;
                v0_61.S = new java.util.concurrent.atomic.AtomicBoolean(0);
                v0_61.T = 0;
                v0_61.U = new java.util.concurrent.atomic.AtomicBoolean(0);
                v0_61.V = 0;
                v0_61.W = 0;
                v0_61.X = new android.os.Handler(android.os.Looper.getMainLooper());
                v0_61.Y = new fs2(v0_61, 2);
                v0_61.Z = new m3(v0_61);
                v0_61.a0 = new u3(v0_61);
                v0_61.b0 = new a4(v0_61);
                v0_61.c0 = new b4(v0_61);
                v0_61.O = this;
                v0_61.H = v6_0;
                v5_1.a = v0_61;
                v0_61.L = v5_1.x;
                com.alivc.rtc.AliRtcEngineImpl v0_87 = new x2();
                ((ge1) v0_87.i).b = v7_0;
                org.json.JSONObject v11_24 = v5_1.a;
                if (v11_24 == null) {
                    v18 = "CallingService";
                    v16_1 = v3_0;
                    v12_14 = 1;
                    v17 = "";
                } else {
                    int v12_0 = new StringBuilder("init config: ");
                    v12_0.append(v0_87);
                    ze2.b(v12_0.toString());
                    v11_24.I = v0_87;
                    if ((android.text.TextUtils.isEmpty(((String) v0_87.b))) && (!android.text.TextUtils.isEmpty(((ge1) v11_24.I.i).b))) {
                        com.alivc.rtc.AliRtcEngineImpl v0_9 = v11_24.I;
                        v0_9.b = ((ge1) v0_9.i).b;
                    }
                    if (android.text.TextUtils.isEmpty(((String) v11_24.I.c))) {
                        int v12_5 = v11_24.I;
                        if (!android.text.TextUtils.isEmpty(0)) {
                            v12_5.c = 0;
                        } else {
                            v12_5.c = "cn-shanghai";
                        }
                    }
                    if ((android.text.TextUtils.isEmpty(((String) v11_24.I.d))) && (!android.text.TextUtils.isEmpty(""))) {
                        v11_24.I.d = "";
                    }
                    v11_24.I.getClass();
                    // Both branches of the condition point to the same code.
                    // if ((android.text.TextUtils.isEmpty(0)) && (android.text.TextUtils.isEmpty(0))) {
                        if (!v11_24.W) {
                            v11_24.I.getClass();
                            v11_24.d0 = 1;
                        }
                        int v12_7 = new sb3(3, 0);
                        v12_7.b = 0;
                        v12_7.c = new java.util.HashMap();
                        // Both branches of the condition point to the same code.
                        // if (!android.text.TextUtils.isEmpty("")) {
                            v11_24.N = v12_7;
                            v12_7.b = v11_24.Y;
                            com.alivc.rtc.AliRtcEngineImpl v0_36 = new e4();
                            v0_36.a = 0;
                            v0_36.b = 0;
                            v0_36.c = 0;
                            v0_36.f = 0;
                            v11_24.M = v0_36;
                            com.alivc.rtc.AliRtcEngineImpl v0_38 = new d4();
                            v0_38.a = 0;
                            v0_38.b = 1000;
                            int v12_9 = com.alivc.rtc.AliRtcEngine$AliRtcAudioProfile.AliRtcEngineHighQualityMode;
                            v0_38.c = v12_9;
                            m3 v14_2 = com.alivc.rtc.AliRtcEngine$AliRtcAudioScenario.AliRtcSceneMusicMode;
                            v0_38.d = v14_2;
                            v0_38.e = 0;
                            v0_38.f = 0;
                            v0_38.b = 3000;
                            String v8_2 = v11_24.I;
                            v0_38.c = v12_9;
                            v0_38.d = v14_2;
                            v0_38.e = ((String) v8_2.b);
                            v0_38.f = ((String) v8_2.c);
                            String v8_5 = v11_24.M;
                            v8_5.getClass();
                            v8_5.b(v8_5.f);
                            String v8_6 = v11_24.M;
                            int v12_13 = v11_24.O;
                            m3 v14_3 = v11_24.Z;
                            u3 v15 = v11_24.a0;
                            a4 v13_2 = v11_24.b0;
                            String v4_1 = v11_24.c0;
                            v8_6.b = v0_38;
                            com.aliyun.aio.aio_env.AlivcEnv$GlobalEnv v16_0 = com.aliyun.aio.aio_env.AlivcEnv$GlobalEnv.ENV_GLOBAL_DEFAULT;
                            com.alivc.rtc.AliRtcEngineImpl v0_39 = v0_38.f;
                            if ((v0_39 != null) && ((!android.text.TextUtils.isEmpty(v0_39)) && (!v8_6.b.f.startsWith("cn")))) {
                                v16_0 = com.aliyun.aio.aio_env.AlivcEnv$GlobalEnv.ENV_GLOBAL_OVERSEA;
                            }
                            com.alivc.rtc.AliRtcEngineImpl v0_45 = com.aliyun.common.AlivcBase.getEnvironmentManager().setGlobalEnvironment(v16_0);
                            v16_1 = v3_0;
                            org.json.JSONObject v9_3 = new StringBuilder("setRTCSDKEnv result: ");
                            v9_3.append(v0_45);
                            ze2.b(v9_3.toString());
                            StringBuilder v3_2 = com.alivc.rtc.AliRtcEngine.getInstance(v12_13, e4.a().toString());
                            v8_6.a = v3_2;
                            if (v3_2 == null) {
                                v18 = "CallingService";
                                v17 = "";
                                v12_14 = 1;
                            } else {
                                com.alivc.rtc.AliRtcEngineImpl v0_50 = v11_24.M.a;
                                ze2.b("notifyAliRtcEngineCreated: ");
                                org.json.JSONObject v9_5 = v11_24.L;
                                if (v9_5 != null) {
                                    org.json.JSONObject v9_6 = ((i4) v9_5);
                                    v0_50.getClass();
                                    v0_50.setParameter("{\"audio\":{\"enable_system_audio_device_record\":\"FALSE\"}}");
                                    org.json.JSONObject v11_2 = new com.alivc.rtc.AliRtcEngine$AliRtcExternalAudioStreamConfig();
                                    v11_2.playoutVolume = 0;
                                    org.json.JSONObject v9_7 = v9_6.a;
                                    v11_2.publishVolume = v9_7.h;
                                    v11_2.channels = 1;
                                    v11_2.sampleRate = 16000;
                                    v9_7.d = v0_50.addExternalAudioStream(v11_2);
                                }
                                org.json.JSONObject v9_9 = new org.json.JSONObject();
                                com.alivc.rtc.AliRtcEngineImpl v0_53 = new org.json.JSONObject();
                                org.json.JSONObject v11_4 = new org.json.JSONObject();
                                int v12_20 = new org.json.JSONObject();
                                v17 = "";
                                try {
                                    v18 = "CallingService";
                                    try {
                                        v0_53.put("enablePubDataChannel", 1);
                                        v0_53.put("enableSubDataChannel", 1);
                                        v9_9.put("data", v0_53);
                                        v9_9.put("audio", v11_4);
                                    } catch (com.alivc.rtc.AliRtcEngineImpl v0_56) {
                                        v0_56.printStackTrace();
                                        v3_2.setParameter(v9_9.toString());
                                        v3_2.setChannelProfile(com.alivc.rtc.AliRtcEngine$AliRTCSdkChannelProfile.AliRTCSdkInteractiveLive);
                                        com.alivc.rtc.AliRtcEngineImpl v0_66 = v8_6.b;
                                        v3_2.setAudioProfile(v0_66.c, v0_66.d);
                                        v3_2.startAudioPlayer();
                                        v3_2.setRtcEngineEventListener(v14_3);
                                        v3_2.setRtcEngineNotify(v15);
                                        v3_2.registerAudioVolumeObserver(v13_2);
                                        v3_2.registerAudioDelayObserver(v4_1);
                                        v3_2.enableAudioVolumeIndication(500, 3, 1);
                                        v3_2.setClientRole(com.alivc.rtc.AliRtcEngine$AliRTCSdkClientRole.AliRTCSdkInteractive);
                                        com.alivc.rtc.AliRtcEngineImpl v0_71 = new com.alivc.rtc.AliRtcEngine$AliEngineCameraCapturerConfiguration();
                                        v8_6.b.getClass();
                                        v0_71.cameraDirection = com.alivc.rtc.AliRtcEngine$AliRtcCameraDirection.CAMERA_REAR;
                                        v0_71.fps = 15;
                                        v8_6.a.setCameraCapturerConfiguration(v0_71);
                                        v8_6.a.setCapturePipelineScaleMode(com.alivc.rtc.AliRtcEngine$AliRtcCapturePipelineScaleMode.AliRtcCapturePipelineScaleModePost);
                                        v12_14 = 1;
                                        v3_2.setDefaultSubscribeAllRemoteAudioStreams(1);
                                        v3_2.subscribeAllRemoteAudioStreams(1);
                                        v3_2.setDefaultSubscribeAllRemoteVideoStreams(1);
                                        v3_2.subscribeAllRemoteVideoStreams(1);
                                    }
                                    if (android.text.TextUtils.isEmpty(v8_6.b.e)) {
                                    } else {
                                        v12_20.put("user_specified_agent_id", v8_6.b.e);
                                        v9_9.put("net", v12_20);
                                    }
                                } catch (com.alivc.rtc.AliRtcEngineImpl v0_56) {
                                    v18 = 1;
                                }
                            }
                        // }
                    // }
                }
                com.alivc.rtc.AliRtcEngineImpl v0_73 = v5_1.a;
                if (v0_73 != null) {
                    v0_73.d0 = v12_14;
                    if (!v0_73.W) {
                        v0_73.W = v12_14;
                    }
                }
                com.yunke.lib_common.util.LogUtil.w("ARtcCallManage", s12.k("initEngine，userId=", v6_0, "    aiAgentId=", v7_0, " audioSource=3"));
                com.alivc.rtc.AliRtcEngineImpl v0_76 = this.x;
                if (v0_76 != null) {
                    StringBuilder v3_4 = v16_1.getChannelId();
                    if (v3_4 == null) {
                        v3_4 = v17;
                    }
                    String v4_2 = v16_1.getAiAgentUserId();
                    if (v4_2 == null) {
                        v4_2 = v17;
                    }
                    String v5_2 = v16_1.getInstanceId();
                    if (v5_2 == null) {
                        v5_2 = v17;
                    }
                    String v10_2;
                    StringBuilder v6_1 = v16_1.getToken();
                    if (v6_1 != null) {
                        v10_2 = v6_1;
                    } else {
                        v10_2 = v17;
                    }
                    ee.C(qq0.m("电话接听，channle_id=", v3_4, "   agent_instance_id=", v4_2, "  ai_agent_user_id="), v5_2, "  rtc_auth_token=", v10_2, "ARtcCallManage");
                    try {
                        com.alivc.rtc.AliRtcEngineImpl v0_77 = v0_76.a;
                    } catch (com.alivc.rtc.AliRtcEngineImpl v0_78) {
                        v0_78.printStackTrace();
                        StringBuilder v3_6 = new StringBuilder("电话接听，异常");
                        v3_6.append(v0_78);
                        com.yunke.lib_common.util.LogUtil.w("ARtcCallManage", v3_6.toString());
                        com.yunke.lib_common.util.LogUtil.w("ARTCAICallManageText", "开始接听电话");
                    }
                    if (v0_77 == null) {
                    } else {
                        v0_77.B0(v10_2, v5_2, v4_2, v3_4);
                    }
                }
                String v4_4;
                if (this.x == null) {
                    v4_4 = 0;
                } else {
                    v4_4 = v12_14;
                }
                com.alivc.rtc.AliRtcEngine$AliRtcCapturePipelineScaleMode v2_19 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
                v2_19.getClass();
                ec4.q("阿里百炼大模型 aiStartCall  mARTCAICallBean setListenerScript  mARtcCallManage =", v4_4, "      network=", com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v2_19), v18);
                com.alivc.rtc.AliRtcEngineImpl v0_84 = this.x;
                if (v0_84 != null) {
                    com.alivc.rtc.AliRtcEngine$AliRtcCapturePipelineScaleMode v2_24 = tm2.i(p70.j.getType()).getFriendlyListen();
                    java.util.ArrayList v1_1 = this.z;
                    v1_1.getClass();
                    v0_84.s = v2_24;
                    v0_84.t = v1_1;
                }
            }
            return;
        }
    }

    public final void H()
    {
        com.yunke.lib_common.util.LogUtil.w("CallingService", "exitApp  退出app");
        this.L = 1;
        this.B();
        x6.b = "";
        x6.c = "";
        x6.d = "";
        x6.e = "";
        this.stopSelf();
        String v0_2 = this.getSystemService("activity");
        v0_2.getClass();
        ((android.app.ActivityManager) v0_2).killBackgroundProcesses(this.getPackageName());
        android.os.Process.killProcess(android.os.Process.myPid());
        System.exit(0);
        RuntimeException v2_4 = new RuntimeException;
        v2_4("System.exit returned normally, while it was supposed to halt JVM.");
        throw v2_4;
    }

    public final void H0()
    {
        this.y0 = 0;
        s70 v2_9 = r91.a;
        o70 v4_0 = 0;
        if (j35.f) {
            com.yunke.lib_common.util.LogUtil.w("WriteAudioFileManage", "startRecord: 检测到上一段录音仍标记为进行中，先强制停止并清空队列，避免残留音频写入新文件");
            int v3_6;
            int v3_1 = j35.e;
            if (v3_1 == 0) {
                v3_6 = 0;
            } else {
                v3_1.h();
                v3_6 = kotlin.Unit.INSTANCE;
            }
            kotlin.Result.constructor-impl(v3_6);
            j35.b.clear();
            j35.c.clear();
            v2_9.b();
            j35.f = 0;
        }
        j35.e = 0;
        k90 v0_17 = ec4.c(p70.i(), "_", com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(Long.valueOf(System.currentTimeMillis()), new String[] {"yyyy_MM_dd-HH:mm:ss"})));
        kotlin.Result$Companion v5_4 = com.yunke.lib_call.CallApp.INSTANCE;
        int v3_15 = new w50(v5_4.getContext(), v0_17);
        j35.e = v3_15;
        qq0.s("开始录音 fileName=", v0_17, "  filePath=", v3_15.c(), "mCallRecordingManage");
        int v3_17 = j35.e;
        if (v3_17 != 0) {
            v4_0 = v3_17.c();
        }
        if ((v4_0 == null) || (v4_0.length() == 0)) {
            com.yunke.lib_common.util.LogUtil.w("mCallRecordingManage", "开始录音  录音地址是空的，重新设置");
            String v1_11 = j35.e;
            if (v1_11 != null) {
                v1_11.f(v5_4.getContext(), v0_17);
            }
        }
        k90 v0_19;
        k90 v0_18 = j35.e;
        if (v0_18 == null) {
            v0_19 = "";
        } else {
            v0_19 = v0_18.c();
        }
        p70.x.put(p70.p(p70.m, p70.i()), v0_19);
        p70.y.put(p70.p(p70.m, p70.i()), Long.valueOf(System.currentTimeMillis()));
        j35.b.clear();
        j35.c.clear();
        j35.d.clear();
        k90 v0_2 = j35.e;
        if (v0_2 != null) {
            v0_2.g();
        }
        v2_9.b();
        j35.f = 1;
        if ((j35.a.isShutdown()) || (j35.a.isTerminated())) {
            k90 v0_9 = java.util.concurrent.Executors.newFixedThreadPool(2);
            v0_9.getClass();
            j35.a = v0_9;
        }
        j35.a.execute(new nx3(24));
        j35.a.execute(new nx3(25));
        if (com.yunke.lib_http.account.AccountManage.INSTANCE.isBluetoothMode()) {
            String v1_7 = pq.o.l(this);
            if (v1_7.a.Q()) {
                s70 v2_4 = v1_7.a;
                if (v2_4.M) {
                    s70 v2_5 = v2_4.T;
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v2_5, Boolean.TRUE)) {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "maybeStartLocalMicForCallRecording: 准备启动 µ-law 旁路 (8 kHz)");
                        v1_7.g(new k90(this), new s70(this, 23));
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "启动本通通话录音");
                        return;
                    } else {
                        String v8_1 = new StringBuilder;
                        v8_1("maybeStartLocalMicForCallRecording: 未检测到耳机已插入 (hpInserted=");
                        v8_1.append(v2_5);
                        v8_1.append(")，跳过");
                        com.yunke.lib_common.util.LogUtil.i("CallingService", v8_1.toString());
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "启动本通通话录音");
                        return;
                    }
                }
            }
            com.yunke.lib_common.util.LogUtil.i("CallingService", "maybeStartLocalMicForCallRecording: BLE 未连接/未认证，跳过");
        }
        com.yunke.lib_common.util.LogUtil.w("CallingService", "启动本通通话录音");
        return;
    }

    public final void I(boolean p29, Boolean p30)
    {
        int v3_32 = new StringBuilder("finalizeCallEnd isCallConnected=");
        v3_32.append(p29);
        v3_32.append(" ， callStatus=");
        v3_32.append(hy.a);
        v3_32.append("， inAiWindowOverride=");
        v3_32.append(p30);
        com.yunke.lib_common.util.LogUtil.w("CallingService", v3_32.toString());
        if ((!p29) && (hy.e == com.yunke.module_api.bean.CallTypeEnum.CALL_IN)) {
            if (tm2.d0()) {
                String v1_18 = r22.G;
                if ((v1_18 != null) && ((!v1_18.k) && (((System.currentTimeMillis() - v1_18.g) <= 60000) && ((v1_18.h.length() > 0) || ((v1_18.e == 3) && (v1_18.i.length() == 0)))))) {
                    int v4_1;
                    int v3_28 = p70.f();
                    String v1_53 = p70.j(v3_28);
                    if (v1_53 == null) {
                        v4_1 = 0;
                    } else {
                        v4_1 = v1_53.getId();
                    }
                    cu2 v5_33;
                    if (v1_53 == null) {
                        v5_33 = 0;
                    } else {
                        v5_33 = v1_53.getTaskId();
                    }
                    int v16;
                    if0 v15_1 = 1;
                    if ((v5_33 == null) || ((v5_33.length() == 0) || ((g2.D.length() <= 0) || (kotlin.jvm.internal.Intrinsics.areEqual(v5_33, g2.D))))) {
                        v16 = 0;
                        if (v4_1 == 0) {
                            int v4_0 = g2.k;
                            if (v4_0 == 0) {
                                v4_1 = 0;
                            } else {
                                if ((v3_28 != 0) && ((v3_28.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v4_0.a, v3_28)))) {
                                    v4_0 = 0;
                                }
                                if (v4_0 == 0) {
                                } else {
                                    v4_1 = v4_0.b;
                                    if ((v4_1 == 0) || (v4_1.length() <= 0)) {
                                    }
                                }
                            }
                            if (v4_1 == 0) {
                                int v4_5;
                                if (v1_53 == null) {
                                    v4_5 = 0;
                                } else {
                                    v4_5 = v1_53.getCustomerName();
                                }
                                String v1_4;
                                String v1_3 = tm2.m;
                                if (v1_3 == null) {
                                    v1_4 = 0;
                                } else {
                                    v1_4 = v1_3.getAi_dont_pop_call_result();
                                }
                                int v8_2;
                                String v1_5 = kotlin.jvm.internal.Intrinsics.areEqual(v1_4, "0");
                                kotlinx.coroutines.CoroutineScope v7_1 = (v1_5 ^ 1);
                                j70.r = v16;
                                if (((!j70.r) && (!j70.n())) || (v1_5 != null)) {
                                    v8_2 = v16;
                                } else {
                                    v8_2 = 1;
                                }
                                int v19_0;
                                if0 v18_0;
                                String v1_14;
                                String v1_7 = this.i;
                                if (v1_7 == null) {
                                    v18_0 = 1;
                                    v19_0 = 0;
                                    v1_14 = kotlin.TuplesKt.to(kotlin.collections.CollectionsKt.emptyList(), "");
                                } else {
                                    String v1_9;
                                    int v9_3 = kotlin.collections.CollectionsKt.toList(v1_7.B);
                                    String v1_8 = v1_7.E;
                                    if (v1_8 == null) {
                                        v9_3.getClass();
                                        if (!v9_3.isEmpty()) {
                                            String v1_12 = new StringBuilder();
                                            java.util.Iterator v17_2 = ((Iterable) v9_3).iterator();
                                            while (v17_2.hasNext()) {
                                                int v12_2;
                                                k70 v13_1 = ((k70) v17_2.next());
                                                if0 v18_3 = v15_1;
                                                if (v13_1.b != if0.a) {
                                                    v12_2 = "客户";
                                                } else {
                                                    v12_2 = "客服";
                                                }
                                                v1_12.append(v12_2);
                                                v1_12.append(":");
                                                v1_12.append(v13_1.a);
                                                v1_12.append("&;");
                                                v15_1 = v18_3;
                                            }
                                            v18_0 = v15_1;
                                            v19_0 = 0;
                                            v1_9 = v1_12.toString();
                                        } else {
                                            v1_9 = "";
                                            v18_0 = 1;
                                            v19_0 = 0;
                                        }
                                    } else {
                                        v1_9 = v1_8.toString();
                                        if (v1_9 != null) {
                                        }
                                    }
                                    v1_14 = kotlin.TuplesKt.to(v9_3, v1_9);
                                    if (v1_14 == null) {
                                    }
                                }
                                int v6_11;
                                k70 v13_3 = v16;
                                com.yunke.lib_call.postcall.DefaultDataReportService.a.h(new w70(p29, v3_28, v4_5, ((java.util.List) v1_14.component1()), ((String) v1_14.component2()), v7_1, v8_2, (this.N ^ 1)));
                                p70.w = v13_3;
                                String v1_21 = p70.g();
                                if ((v1_21 == null) || (v1_21.e != 3)) {
                                    v6_11 = v13_3;
                                } else {
                                    v6_11 = v18_0;
                                }
                                if ((p70.j != com.yunke.module_api.bean.CallTypeEnum.CALL_OUT) && (v6_11 == 0)) {
                                    String v1_24 = v13_3;
                                } else {
                                    v1_24 = v18_0;
                                }
                                int v6_12;
                                int v3_4 = hy.h;
                                if (p30 == null) {
                                    if (v1_24 == null) {
                                        if ((!tm2.W()) && (v3_4 == 0)) {
                                            v6_12 = v13_3;
                                        } else {
                                            v6_12 = v18_0;
                                        }
                                    } else {
                                        v6_12 = tm2.Y(v19_0);
                                    }
                                } else {
                                    v6_12 = p30.booleanValue();
                                }
                                if ((v6_12 == 0) || (!p29)) {
                                    int v4_7 = v13_3;
                                } else {
                                    v4_7 = v18_0;
                                }
                                int v3_8;
                                cu2 v5_25 = s12.o("finalizeCallEnd needTaskStatus=", v1_24, " inAiWindow=", v6_12, " postCallConnected=");
                                qq0.z(v5_25, v4_7, " forceAi=", v3_4, " override=");
                                v5_25.append(p30);
                                com.yunke.lib_common.util.LogUtil.w("CallingService", v5_25.toString());
                                int v3_7 = tm2.m;
                                if (v3_7 == 0) {
                                    v3_8 = v19_0;
                                } else {
                                    v3_8 = v3_7.getAi_dont_pop_call_result();
                                }
                                int v3_9 = kotlin.jvm.internal.Intrinsics.areEqual(v3_8, "0");
                                cu2 v5_27 = (v3_9 ^ 1);
                                kotlinx.coroutines.CoroutineScope v7_5 = s12.o("actionPostCallEnd connected=", p29, " needTaskStatus=", v1_24, " postCallConnected=");
                                qq0.z(v7_5, v4_7, " expectPopup=", v5_27, " callStatus=");
                                v7_5.append(hy.a);
                                com.yunke.lib_common.util.LogUtil.w("CallingService", v7_5.toString());
                                if (!this.q0) {
                                    k70 v21 = v1_24;
                                    String v1_26 = this.y;
                                    if (v1_26 != null) {
                                        if (!g2.K()) {
                                            if ((!v1_26.g) && (!v1_26.h)) {
                                                String v2_4 = v1_26.g();
                                                if (v2_4 != null) {
                                                    ec4.o("挂断空闲，执行推迟加微 reportId=", v2_4.b, " reason=actionPostCallEnd", "AddWxHelper");
                                                    v1_26.d(v2_4.a, v2_4.b);
                                                }
                                            } else {
                                                com.yunke.lib_common.util.LogUtil.w("AddWxHelper", "flushDeferred skip: assistant running reason=actionPostCallEnd");
                                            }
                                        } else {
                                            com.yunke.lib_common.util.LogUtil.w("AddWxHelper", "flushDeferred skip: still dialing/inCall reason=actionPostCallEnd");
                                        }
                                    }
                                    if (v4_7 == 0) {
                                        if ((!v2.a) || ((!tm2.W()) && (!tm2.Y(0)))) {
                                            int v6_19 = v13_3;
                                        } else {
                                            v6_19 = 1;
                                        }
                                        if ((!p29) || ((v6_19 != 0) || (!af2.T(this)))) {
                                            int v4_8 = p70.f();
                                            String v1_33 = p70.j(v4_8);
                                            if (v4_8.length() <= 0) {
                                                v4_8 = 0;
                                            }
                                            int v9_9;
                                            if (v4_8 != 0) {
                                                v9_9 = v4_8;
                                            } else {
                                                if (v1_33 == null) {
                                                    v9_9 = 0;
                                                } else {
                                                    v4_8 = v1_33.getCellphone();
                                                }
                                            }
                                            int v4_9;
                                            if (v1_33 == null) {
                                                v4_9 = 0;
                                            } else {
                                                v4_9 = v1_33.getCustomerName();
                                            }
                                            int v4_10;
                                            cu2 v5_30 = new cu2("6", "", 0, v9_9, y60.e(v4_9));
                                            String v1_36 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) com.yunke.lib_call.postcall.DefaultDataReportService.i.get());
                                            if (v1_36 == null) {
                                                v4_10 = 0;
                                            } else {
                                                v4_10 = v1_36.getReportId();
                                            }
                                            String v1_37 = this.i;
                                            if (v1_37 != null) {
                                                v1_37.q(v21, 0, 0, 1, com.yunke.lib_call.postcall.ReportMode.UNCONNECTED);
                                            }
                                            if ((v4_10 != 0) && (v4_10.length() != 0)) {
                                                String v1_40 = p70.j.getType();
                                                String v2_8 = ((Iterable) com.yunke.lib_call.service.CallingService.P0);
                                                if ((!(v2_8 instanceof java.util.Collection)) || (!((java.util.Collection) v2_8).isEmpty())) {
                                                    String v2_9 = v2_8.iterator();
                                                    while (v2_9.hasNext()) {
                                                        int v3_23 = tm2.o(v1_40, ((String) v2_9.next()));
                                                        if (((v3_23 != 0) && (v3_23.getUnconnectedTrigger() == 1)) || (dh.f(v5_30, v3_23))) {
                                                            g2.h(v4_10, "未接通加微", v13_3);
                                                            qq0.s("未接通且匹配加微/企微/短信配置 tipType=6，走加微流水线 phone=", v5_30.e(), " reportId=", v4_10, "CallingService");
                                                            af2.f0("未接通加微等待 Session reportId=".concat(v4_10), 1);
                                                            kotlinx.coroutines.BuildersKt.launch$default(this.c, 0, 0, new g80(v4_10, this, v5_30, 0), 3, 0);
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            com.yunke.lib_common.util.LogUtil.w("CallingService", "actionPostCallEnd 裸录音模式：跳过 UNCONNECTED 管线（数据由 CallRecordSession 闭环）");
                                            if (v21 != null) {
                                                String v2_11 = this.i;
                                                if (v2_11 != null) {
                                                    v2_11.q(1, 1, 0, 0, com.yunke.lib_call.postcall.ReportMode.AI_CONNECTED);
                                                }
                                            }
                                        }
                                        com.yunke.lib_call.service.CallingService.x0("人工介入，或者没有接通");
                                        return;
                                    } else {
                                        String v1_52;
                                        ec4.w("actionPostCallEnd 接通收尾 phone=", p70.f(), "CallingService");
                                        String v1_51 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) com.yunke.lib_call.postcall.DefaultDataReportService.i.get());
                                        if (v1_51 == null) {
                                            v1_52 = v19_0;
                                        } else {
                                            v1_52 = v1_51.getReportId();
                                        }
                                        if ((v3_9 == 0) && ((v8_2 == 0) && ((v1_52 != null) && (v1_52.length() != 0)))) {
                                            String v2_14 = g2.C;
                                            int v6_24 = v18_0;
                                            if (v2_14 != null) {
                                                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v2_14, v19_0, v6_24, v19_0);
                                            }
                                            g2.B = v1_52;
                                            af2.f0("挂机弹屏待显示 reportId=".concat(v1_52), v6_24);
                                            com.yunke.lib_common.util.LogUtil.w("AITaskManage", "[AI队列] 挂机弹屏待显示，挂断后不倒计时 reportId=".concat(v1_52));
                                            g2.C = kotlinx.coroutines.BuildersKt.launch$default(g2.U, kotlinx.coroutines.Dispatchers.getMain(), 0, new w1(v1_52, 0), 2, 0);
                                        }
                                        String v0_2 = this.i;
                                        if (v0_2 != null) {
                                            v0_2.q(v21, 1, v5_27, 1, com.yunke.lib_call.postcall.ReportMode.AI_CONNECTED);
                                        }
                                        if ((v3_9 != 0) || (v8_2 != 0)) {
                                            String v0_3;
                                            if (v3_9 == 0) {
                                                v0_3 = "后台运行不弹挂机弹屏";
                                            } else {
                                                v0_3 = "挂机弹屏被关闭";
                                            }
                                            if ((v1_52 != null) && (v1_52.length() != 0)) {
                                                g2.h(v1_52, v0_3, 1);
                                                return;
                                            } else {
                                                com.yunke.lib_call.service.CallingService.x0(v0_3.concat("，无上报会话，继续拨打下一个"));
                                                return;
                                            }
                                        }
                                    }
                                } else {
                                    com.yunke.lib_common.util.LogUtil.i("CallingService", "自定义任务模式，跳过挂机弹屏");
                                    this.q0 = v13_3;
                                    String v0_5 = this.i;
                                    if (v0_5 != null) {
                                        int v3_30;
                                        if (!p29) {
                                            v3_30 = com.yunke.lib_call.postcall.ReportMode.UNCONNECTED;
                                        } else {
                                            v3_30 = com.yunke.lib_call.postcall.ReportMode.AI_CONNECTED;
                                        }
                                        v0_5.q(v1_24, p29, 0, 0, v3_30);
                                        return;
                                    }
                                }
                                return;
                            }
                        } else {
                            if (v4_1.length() <= 0) {
                                v4_1 = 0;
                            }
                            if (v4_1 == 0) {
                            }
                        }
                        if ((p29) || (!g2.J.contains(v4_1))) {
                            if (g2.O()) {
                                if (!p29) {
                                    int v6_2;
                                    cu2 v5_4 = g2.K;
                                    int v6_1 = ((Integer) v5_4.get(v4_1));
                                    if (v6_1 == 0) {
                                        v6_2 = 0;
                                    } else {
                                        v6_2 = v6_1.intValue();
                                    }
                                    int v6_3 = (v6_2 + 1);
                                    v5_4.put(v4_1, Integer.valueOf(v6_3));
                                    if (v6_3 <= g2.L) {
                                        g2.J.remove(v4_1);
                                        g2.I.add(v4_1);
                                        ec4.t(ee.o("[拨打队列] markDialOutcome 未接通可重拨 times=", v6_3, g2.L, "/", " id="), v4_1, "AITaskManage");
                                    } else {
                                        g2.I.remove(v4_1);
                                        g2.J.add(v4_1);
                                        ec4.t(ee.o("[拨打队列] markDialOutcome 未接通但次数已满 times=", v6_3, g2.L, "/", " → 终态 id="), v4_1, "AITaskManage");
                                    }
                                } else {
                                    g2.I.remove(v4_1);
                                    g2.J.add(v4_1);
                                    com.yunke.lib_common.util.LogUtil.w("AITaskManage", "[拨打队列] markDialOutcome 接通 → 终态 id=".concat(v4_1));
                                }
                            } else {
                                g2.J.add(v4_1);
                                g2.I.remove(v4_1);
                                cu2 v5_20 = new StringBuilder("[拨打队列] markDialOutcome 未开重拨 → 终态 id=");
                                v5_20.append(v4_1);
                                v5_20.append(" connected=");
                                ec4.v(v5_20, p29, "AITaskManage");
                            }
                        } else {
                            com.yunke.lib_common.util.LogUtil.w("AITaskManage", "[拨打队列] markDialOutcome 跳过：已是终态，未接通不再改回可重拨 id=".concat(v4_1));
                        }
                    } else {
                        v16 = 0;
                        ec4.t(qq0.m("[拨打队列] markDialOutcome 跳过：任务已切换 callTask=", v5_33, " dialTask=", g2.D, " id="), v4_1, "AITaskManage");
                    }
                }
            }
            com.yunke.lib_common.util.LogUtil.w("CallingService", "finalizeCallEnd 跳过：未接来电不归属上一通外呼");
            return;
        }
    }

    public final void I0()
    {
        if ((!this.k) && ((tm2.i(p70.j.getType()).getTransferHumanAfterDefaultReply()) || ((tm2.i(p70.j.getType()).getNoResponseTransferHuman()) || ((tm2.i(p70.j.getType()).getNoResponseAutoHangup()) || (tm2.V(p70.j.getType())))))) {
            this.k = 1;
            this.F0 = 0;
            this.I0.start();
            com.yunke.lib_common.util.LogUtil.w("CallingService", "  --------开始计时  ---------");
        }
        return;
    }

    public final void J(k70 p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new d90(p7, this, 0), 2, 0);
        return;
    }

    public final void J0()
    {
        if (com.yunke.lib_call.service.CallingService.W()) {
            Throwable v2_0 = 1;
            if (p70.j == com.yunke.module_api.bean.CallTypeEnum.CALL_IN) {
                this.d0 = 1;
            }
            this.N = 1;
            this.O = 0;
            vm.r(1);
            try {
                d30.b.clear();
                int v1 = b30.a;
                b30.c.set(0);
                b30.b();
                int v1_20 = b30.f;
            } catch (StringBuilder v0_1) {
                throw v0_1;
            }
            if (v1_20 != 0) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v1_20, 0, 1, 0);
            }
            b30.f = 0;
            b30.d = 0;
            if ((com.yunke.lib_call.service.CallingService.Y()) && (kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(p70.j.getType()), com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode()))) {
                com.yunke.lib_common.util.LogUtil.w("CallingService", "OpenAI 预连接: 拨号阶段提前建立 WebRTC 连接");
                this.S();
                g53.m();
            }
            if ((com.yunke.lib_call.service.CallingService.Y()) && (kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(p70.j.getType()), com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode()))) {
                com.yunke.lib_common.util.LogUtil.w("CallingService", "小蜜 预连接: 拨号阶段提前建立 MQTT 并拉取通话通道");
                l45.z = new com.yunke.lib_call.service.CallingService$initXiaomiConnection$1(this);
                com.yunke.lib_common.util.LogUtil.w("XiaomiSocket", "初始化小蜜Socket，audioSource=3");
                l45.h = this;
                if (l45.a == null) {
                    l45.a = new okhttp3.OkHttpClient();
                }
                if (l45.a == null) {
                    l45.a = new okhttp3.OkHttpClient();
                }
                l45.w.submit(new nx3(26));
            }
            if (com.yunke.lib_call.service.CallingService.Y()) {
                String v4_15 = com.yunke.module_api.bean.WorkModelEnum.Companion;
                if (v4_15.isXiaoOuFamily(tm2.F(p70.j.getType()))) {
                    if (k55.b == null) {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "小欧 预连接: 拨号阶段提前建立 WebSocket + session.update");
                        this.V();
                        if (!v4_15.isXiaoOu2(tm2.F(p70.j.getType()))) {
                            if ((v55.b != null) && ((v55.d != null) && (v55.e != null))) {
                                if (!v55.p) {
                                    if ((!v55.o) || (!v55.n)) {
                                        if ((!v55.q) && (!v55.r)) {
                                            v55.m = 0;
                                            v55.p = 0;
                                            v55.o = 0;
                                            v55.q = 1;
                                            v55.E();
                                            v55.m().f();
                                            v55.t = (v55.t + 1);
                                            int v1_9 = v55.t;
                                            String v5_6 = new StringBuilder("preConnect: 拨号阶段建立 WebSocket + session.update, gen=");
                                            v5_6.append(v1_9);
                                            com.yunke.lib_common.util.LogUtil.w("XiaoouSocket", v5_6.toString());
                                            v55.o(v1_9);
                                        } else {
                                            ec4.q("preConnect: 已在进行中，跳过 pre=", v55.q, " connecting=", v55.r, "XiaoouSocket");
                                        }
                                    } else {
                                        com.yunke.lib_common.util.LogUtil.w("XiaoouSocket", "preConnect: session 已就绪，跳过");
                                    }
                                } else {
                                    com.yunke.lib_common.util.LogUtil.w("XiaoouSocket", "preConnect: 对话已开始，跳过");
                                }
                            } else {
                                com.yunke.lib_common.util.LogUtil.w("XiaoouSocket", "preConnect but client not initialized");
                            }
                        } else {
                            if ((b55.b != null) && ((b55.d != null) && (b55.e != null))) {
                                if (!b55.p) {
                                    if ((!b55.o) || (!b55.n)) {
                                        if ((!b55.q) && (!b55.r)) {
                                            b55.m = 0;
                                            b55.p = 0;
                                            b55.o = 0;
                                            b55.q = 1;
                                            b55.C();
                                            b55.t = (b55.t + 1);
                                            int v1_19 = b55.t;
                                            String v5_9 = new StringBuilder("preConnect: 拨号阶段建立 WebSocket + session.update, gen=");
                                            v5_9.append(v1_19);
                                            com.yunke.lib_common.util.LogUtil.w("Xiaoou2Socket", v5_9.toString());
                                            b55.m(v1_19);
                                        } else {
                                            ec4.q("preConnect: 已在进行中，跳过 pre=", b55.q, " connecting=", b55.r, "Xiaoou2Socket");
                                        }
                                    } else {
                                        com.yunke.lib_common.util.LogUtil.w("Xiaoou2Socket", "preConnect: session 已就绪，跳过");
                                    }
                                } else {
                                    com.yunke.lib_common.util.LogUtil.w("Xiaoou2Socket", "preConnect: 对话已开始，跳过");
                                }
                            } else {
                                com.yunke.lib_common.util.LogUtil.w("Xiaoou2Socket", "preConnect but client not initialized");
                            }
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "小欧 预连接跳过：本通有本地预生成开场白，播完后再建正式模型");
                    }
                }
            }
            String v4_4 = p70.j;
            if (com.yunke.lib_call.service.CallingService.D0()) {
                String v5_12 = p70.i();
                String v6_2 = new StringBuilder("startDialing 等待百融入会结果后再继续 callType=");
                v6_2.append(v4_4);
                v6_2.append(" expectedPhone=");
                v6_2.append(v5_12);
                com.yunke.lib_common.util.LogUtil.w("CallingService", v6_2.toString());
                String v6_5 = new v70(this, v5_12, v4_4);
                if (com.yunke.lib_call.service.CallingService.D0()) {
                    String v13_4 = tm2.F(p70.j.getType());
                    String v5_13 = p70.j(0);
                    if ((v5_13 == null) || (v5_13.isBaiRongTask() != 1)) {
                        v2_0 = 0;
                    }
                    StringBuilder v0_3 = new StringBuilder("百融 预连接: 拨号阶段提前建立 WebRTC 连接 workModel=");
                    v0_3.append(v13_4);
                    v0_3.append(" isBaiRongTask=");
                    v0_3.append(v2_0);
                    com.yunke.lib_common.util.LogUtil.w("CallingService", v0_3.toString());
                    v4_4.getClass();
                    kotlinx.coroutines.BuildersKt.launch$default(vm.f, kotlinx.coroutines.Dispatchers.getIO(), 0, new cm(v6_5, v4_4, 0), 2, 0);
                    return;
                } else {
                    v6_5.invoke(Boolean.TRUE, 0);
                    return;
                }
            } else {
                this.x(v4_4, 1);
                return;
            }
        } else {
            int v1_23 = p70.i();
            Throwable v2_2 = new StringBuilder("startDialing 跳过：会话已失效 status=");
            v2_2.append(hy.a);
            v2_2.append(" phone=");
            v2_2.append(v1_23);
            com.yunke.lib_common.util.LogUtil.w("CallingService", v2_2.toString());
            vm.h();
            return;
        }
    }

    public final void K()
    {
        this.t0 = 0;
        this.x = 0;
        this.s0 = 0;
        if ((com.yunke.lib_call.service.CallingService.Y()) && (kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(p70.j.getType()), com.yunke.module_api.bean.WorkModelEnum.XIAO_LI.getCode()))) {
            kc0 v2_1 = this.i;
            if (v2_1 != null) {
                v2_1.k();
            }
        }
        return;
    }

    public final void K0(boolean p8)
    {
        if (!this.F) {
            this.F = 1;
            com.yunke.lib_common.util.LogUtil.w("CallingService", "初始化豆豆  3");
            kotlinx.coroutines.CoroutineScope v0_9 = new com.yunke.lib_call.service.CallingService$startDouBaoRecording$1(this);
            if (!h71.d()) {
                int v5_0 = com.yunke.lib_common.util.AppUtil.getPhoneType();
                StringBuilder v6_1 = new StringBuilder("初始化豆豆Socket 平台：");
                v6_1.append(v5_0);
                com.yunke.lib_common.util.LogUtil.w("DoubaoSocket", v6_1.toString());
                l71.i = this;
                l71.Y = v0_9;
                l71.Z = v0_9;
                l71.h();
                kotlinx.coroutines.CoroutineDispatcher v1_3 = l71.p;
                v1_3.a = 0;
                v1_3.b = 0;
                l71.a.N(this);
            } else {
                q61.A0 = v0_9;
                q61.g = this;
                q61.S(this, 0);
            }
            if (!h71.d()) {
                l71.O();
            } else {
                ec4.p("startRecording sessionReady=", "DouBaoDuplexSocket", q61.o);
            }
            if (!p8) {
                kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getIO(), 0, new pa0(this, 0, h71.d()), 2, 0);
                return;
            }
        }
        return;
    }

    public final void L(boolean p8)
    {
        Object v7_1 = this.i;
        if (v7_1 != null) {
            try {
                kotlin.Result.constructor-impl(kotlinx.coroutines.BuildersKt.launch$default(v7_1.w, 0, 0, new vb0(p8, 1, v7_1, 0), 3, 0));
                return;
            } catch (Throwable v0_0) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_0));
            }
        }
        return;
    }

    public final void L0()
    {
        q70 v0_3 = p70.l();
        long v1_1 = this.m0;
        int v2_2 = new StringBuilder("startListening()    是否正在通话=");
        v2_2.append(v0_3);
        v2_2.append("    isStartListening=");
        v2_2.append(v1_1);
        com.yunke.lib_common.util.LogUtil.w("CallingService", v2_2.toString());
        if ((p70.l()) && (!this.m0)) {
            q70 v0_6;
            this.m0 = 1;
            q70 v0_5 = this.h;
            if (v0_5 == null) {
                v0_6 = 0;
            } else {
                v0_6 = v0_5.o();
            }
            ec4.p("startListening()    启动ASR    isOk=", "CallingService", v0_6);
            if (v0_6 == null) {
                this.m0 = 0;
                com.yunke.lib_common.util.LogUtil.w("CallingService", "startListening()    启动ASR失败    1500之后重新启动");
                this.y(new q70(this, 9), 1500);
            }
        }
        return;
    }

    public final void M()
    {
        int v1_2 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
        v1_2.getClass();
        if (!com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v1_2)) {
            this.F("当前网络异常", 0, new g70(8), this.getString(com.yunke.lib_common.R$string.retry), new q70(this, 10));
            return;
        } else {
            kc0 v0_3 = this.i;
            if (v0_3 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(v0_3.w, 0, 0, new xb0(v0_3, 0), 3, 0);
            }
            kc0 v0_4 = this.i;
            if (v0_4 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(v0_4.w, 0, 0, new yb0(v0_4, 0), 3, 0);
            }
            kc0 v14_1 = this.i;
            if (v14_1 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(v14_1.w, 0, 0, new ob0(v14_1, 0), 3, 0);
            }
            return;
        }
    }

    public final void M0()
    {
        kotlinx.coroutines.Job v0_4 = tm2.n(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType()).getNoAnswerTimeout();
        if (v0_4 > null) {
            kotlinx.coroutines.Job v1 = this.n0;
            if (v1 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v1, 0, 1, 0);
            }
            this.n0 = kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getIO(), 0, new ua0(v0_4, this, 0), 2, 0);
            return;
        } else {
            return;
        }
    }

    public final void N(kb3 p20)
    {
        boolean v9_6;
        StringBuilder v1_3 = p20.a;
        String v2_2 = p20.c;
        v1_3.getClass();
        String v3_3 = g2.d;
        String v4_2 = g2.c;
        String v5_0 = com.yunke.lib_common.util.PhoneUtil.INSTANCE;
        int v6_1 = v5_0.normalizePhone(v1_3);
        int v7_0 = 1;
        if ((v4_2 == null) || (((v2_2 == null) || ((kotlin.text.StringsKt.isBlank(v2_2)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, v4_2.getId())))) && (!kotlin.jvm.internal.Intrinsics.areEqual(v5_0.normalizePhone(v4_2.getCellphone()), v6_1)))) {
            v9_6 = 0;
        } else {
            v9_6 = 1;
        }
        String v14 = 0;
        if (v3_3 == null) {
            if (!v9_6) {
                String v3_1 = g2.e;
                if ((v3_1 == null) || (((System.currentTimeMillis() - g2.f) >= 60000) || (!kotlin.jvm.internal.Intrinsics.areEqual(v5_0.normalizePhone(v3_1), v6_1)))) {
                    String v3_5;
                    if (v4_2 == null) {
                        v3_5 = 0;
                    } else {
                        v3_5 = v4_2.getCellphone();
                    }
                    if (v4_2 != null) {
                        v14 = v4_2.getId();
                    }
                    ee.C(qq0.m("[AI队列] 丢弃无归属前置检测失败回调 phone=", v1_3, " subTaskId=", v2_2, " current="), v3_5, "/", v14, "AITaskManage");
                } else {
                    qq0.s("[AI队列] 丢弃已取消前置检测的迟到失败回调 phone=", v1_3, " subTaskId=", v2_2, "AITaskManage");
                }
                v7_0 = 0;
            }
        } else {
            if ((((v2_2 == null) || ((kotlin.text.StringsKt.isBlank(v2_2)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, v3_3.b)))) && (!kotlin.jvm.internal.Intrinsics.areEqual(v5_0.normalizePhone(v3_3.a), v6_1))) || (!g2.X(v3_3, v4_2))) {
                v7_0 = 0;
            }
            if (v7_0 == 0) {
                int v6_0;
                String v5_4 = v3_3.a;
                String v3_7 = v3_3.b;
                if (v4_2 == null) {
                    v6_0 = 0;
                } else {
                    v6_0 = v4_2.getCellphone();
                }
                if (v4_2 != null) {
                    v14 = v4_2.getId();
                }
                StringBuilder v1_5 = qq0.m("[AI队列] 丢弃前置检测迟到失败回调 phone=", v1_3, " subTaskId=", v2_2, " preflight=");
                qq0.x(v1_5, v5_4, "/", v3_7, " current=");
                ee.C(v1_5, v6_0, "/", v14, "AITaskManage");
            }
        }
        if (v7_0 != 0) {
            this.p(p20.b);
            return;
        } else {
            ec4.t(qq0.m("checkFailure 迟到回调已丢弃 phone=", p20.a, " subTaskId=", p20.c, " msg="), p20.b, "CallingService");
            return;
        }
    }

    public final void N0()
    {
        kotlinx.coroutines.Job v0_0 = this.C0;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        this.C0 = kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getIO(), 0, new wa0(this, 0), 2, 0);
        return;
    }

    public final void O()
    {
        if (!com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(this)) {
            ec4.p("冷启动初始化: 网络不可用，使用缓存的AI权限状态 isOpenAI=", "CallingService", v2.a);
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.i("CallingService", "冷启动初始化: 获取AI权限数据");
            boolean v6_1 = this.i;
            if (v6_1) {
                kotlinx.coroutines.BuildersKt.launch$default(v6_1.w, 0, 0, new ob0(v6_1, 0), 3, 0);
            }
            return;
        }
    }

    public final void O0()
    {
        com.yunke.lib_common.util.LogUtil.w("CallingService", "初始化探探 AOQ");
        di4.b = new com.yunke.lib_call.service.CallingService$initTantanConnection$1(this);
        com.yunke.lib_common.util.LogUtil.w("TantanSocket", "init AOQ, audioSource=3");
        di4.c = this;
        if ((di4.d == null) || (di4.k)) {
            if (di4.d == null) {
                com.yunke.lib_common.util.LogUtil.w("TantanSocket", "createAoqIfNeeded");
                int v7_10 = new com.yunke.aoq.AoqTransport;
                v7_10(new ai4());
                di4.d = v7_10;
                try {
                    int v7_11 = di4.d;
                } catch (int v7_12) {
                    ec4.n("AoqTransport.init failed: ", v7_12.getMessage(), "TantanSocket");
                    di4.d = 0;
                    int v7_13 = v7_12.getMessage();
                    StringBuilder v1_6 = new StringBuilder("AOQ init failed: ");
                    v1_6.append(v7_13);
                    di4.i(v1_6.toString());
                }
                if (v7_11 != 0) {
                    v7_11.init();
                }
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("TantanSocket", "init: 会话进行中，仅更新 listener");
        }
        di4.k = 0;
        di4.n = 1;
        un4.a = 0;
        di4.p = 0;
        di4.q = 0;
        z43 v2_5 = di4.r;
        v2_5.a = 0;
        v2_5.b = 0;
        v2_5.c = 1;
        di4.f.a();
        di4.A = 0;
        j70.l();
        di4.z = 0;
        di4.w = 0;
        di4.y = 0;
        di4.t = 1;
        di4.e("startChecking");
        di4.f("startChecking");
        com.yunke.lib_common.util.LogUtil.w("TantanSocket", "startChecking 静默检测已启用（等待 response.done + 本地播完）");
        if (di4.g == null) {
            int v7_21 = new sh4;
            android.os.Handler v4_0 = di4.e;
            v7_21(v4_0);
            v4_0.b();
            if ((v7_21.c == null) || (!v7_21.c.isAlive())) {
                v7_21.c = new android.os.HandlerThread("Tantan-AudioWriter", -16);
                v7_21.c.start();
                v7_21.b = new android.os.Handler(v7_21.c.getLooper());
            }
            v7_21.d = 1;
            v7_21.e = 0;
            v7_21.f = 0;
            v7_21.b.post(v7_21);
            di4.g = v7_21;
            di4.n();
        }
        if ((!di4.m) && (!di4.l)) {
            int v7_5 = di4.E.incrementAndGet();
            di4.m = 1;
            di4.F.execute(new z43(v7_5, 1));
        } else {
            com.yunke.lib_common.util.LogUtil.w("TantanSocket", "startRecording: 连接进行中/已连接，等待 session.ready");
        }
        return;
    }

    public final void P()
    {
        gp4 v0_1 = new h(this);
        this.C = v0_1;
        v0_1.c(this);
        if (com.yunke.lib_http.account.AccountManage.INSTANCE.isTutuMode()) {
            gp4 v0_4 = this.X;
            if (v0_4 != null) {
                int v2_1 = this.C;
                if (v2_1 != 0) {
                    int v2_3;
                    int v2_2 = v2_1.b;
                    if (!(v2_2 instanceof com.yunke.lib_call.tutu.TutuAudioManage)) {
                        v2_3 = 0;
                    } else {
                        v2_3 = ((com.yunke.lib_call.tutu.TutuAudioManage) v2_2);
                    }
                    if (v2_3 != 0) {
                        v0_4.getClass();
                        v2_3.b = v0_4;
                    }
                }
            }
        }
        return;
    }

    public final void P0(boolean p11)
    {
        String v0_14;
        String v0_36 = new StringBuilder("初始化小欧  3   ");
        v0_36.append(this);
        com.yunke.lib_common.util.LogUtil.w("CallingService", v0_36.toString());
        this.V();
        if (!q55.e()) {
            v0_14 = v55.m;
        } else {
            v0_14 = b55.m;
        }
        if (v0_14 != null) {
            if (!com.yunke.module_api.bean.WorkModelEnum.Companion.isXiaoOu2(tm2.F(p70.j.getType()))) {
                if ((v55.b != null) && ((v55.d != null) && (v55.e != null))) {
                    v55.m = 0;
                    v55.p = 1;
                    v55.q = 0;
                    v55.E();
                    v55.m().f();
                    j70.l();
                    String v0_58 = v55.g;
                    if (v0_58 != null) {
                        v0_58.b();
                    }
                    boolean v2_3 = v55.f;
                    String v0_60 = new ti(v2_3);
                    v2_3.c();
                    v0_60.a();
                    v55.g = v0_60;
                    if ((!v55.o) || (!v55.n)) {
                        if ((!v55.r) && (!v55.n)) {
                            v55.o = 0;
                            v55.t = (v55.t + 1);
                            v55.o(v55.t);
                        } else {
                            ec4.q("startRecording: 复用进行中/已打开的连接 open=", v55.n, " connecting=", v55.r, "XiaoouSocket");
                            if ((v55.n) && (!v55.o)) {
                                try {
                                    v55.H();
                                } catch (String v0_71) {
                                    ec4.n("startRecording resend session.update error: ", v0_71.getMessage(), "XiaoouSocket");
                                }
                            }
                        }
                    } else {
                        v55.D();
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("XiaoouSocket", "startRecording but client or request is null");
                }
            } else {
                if ((b55.b != null) && ((b55.d != null) && (b55.e != null))) {
                    b55.m = 0;
                    b55.p = 1;
                    b55.q = 0;
                    b55.C();
                    j70.l();
                    String v0_76 = b55.g;
                    if (v0_76 != null) {
                        v0_76.b();
                    }
                    boolean v1_1 = b55.f;
                    String v0_3 = new ti(v1_1);
                    v1_1.c();
                    v0_3.a();
                    b55.g = v0_3;
                    if ((!b55.o) || (!b55.n)) {
                        if ((!b55.r) && (!b55.n)) {
                            b55.o = 0;
                            b55.t = (b55.t + 1);
                            b55.m(b55.t);
                        } else {
                            ec4.q("startRecording: 复用进行中/已打开的连接 open=", b55.n, " connecting=", b55.r, "Xiaoou2Socket");
                            if ((b55.n) && (!b55.o)) {
                                try {
                                    b55.F();
                                } catch (String v0_15) {
                                    ec4.n("startRecording resend session.update error: ", v0_15.getMessage(), "Xiaoou2Socket");
                                }
                            }
                        }
                    } else {
                        b55.B();
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("Xiaoou2Socket", "startRecording but client or request is null");
                }
            }
        } else {
            if (!com.yunke.module_api.bean.WorkModelEnum.Companion.isXiaoOu2(tm2.F(p70.j.getType()))) {
                if (!v55.p) {
                    v55.m = 0;
                    v55.p = 1;
                    v55.q = 0;
                    v55.E();
                    v55.m().f();
                    j70.l();
                    String v0_23 = v55.g;
                    if (v0_23 != null) {
                        v0_23.b();
                    }
                    boolean v2_0 = v55.f;
                    String v0_25 = new ti(v2_0);
                    v2_0.c();
                    v0_25.a();
                    v55.g = v0_25;
                    ec4.v(s12.o("startConversation: isWebSocketOpen=", v55.n, ", isSessionUpdated=", v55.o, ", isConnectInProgress="), v55.r, "XiaoouSocket");
                    if (!v55.o) {
                        if (!v55.r) {
                            if (!v55.n) {
                                v55.t = (v55.t + 1);
                                v55.o(v55.t);
                            }
                        } else {
                            ax3.z(v55.s, "startConversation: 预连接握手中，等待 onOpen/session.updated，不新建连接 inFlightGen=", "XiaoouSocket");
                        }
                    } else {
                        v55.D();
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("XiaoouSocket", "startConversation: already started");
                }
            } else {
                if (!b55.p) {
                    b55.m = 0;
                    b55.p = 1;
                    b55.q = 0;
                    b55.C();
                    j70.l();
                    String v0_37 = b55.g;
                    if (v0_37 != null) {
                        v0_37.b();
                    }
                    boolean v1_4 = b55.f;
                    String v0_39 = new ti(v1_4);
                    v1_4.c();
                    v0_39.a();
                    b55.g = v0_39;
                    ec4.v(s12.o("startConversation: isWebSocketOpen=", b55.n, ", isSessionUpdated=", b55.o, ", isConnectInProgress="), b55.r, "Xiaoou2Socket");
                    if (!b55.o) {
                        if (!b55.r) {
                            if (!b55.n) {
                                b55.t = (b55.t + 1);
                                b55.m(b55.t);
                            }
                        } else {
                            ax3.z(b55.s, "startConversation: 预连接握手中，等待 onOpen/session.updated，不新建连接 inFlightGen=", "Xiaoou2Socket");
                        }
                    } else {
                        b55.B();
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("Xiaoou2Socket", "startConversation: already started");
                }
            }
        }
        if (!p11) {
            this.I0();
        }
        return;
    }

    public final void Q()
    {
        int v0_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if (!v0_0.isOutbotBtMode()) {
            if (!v0_0.isTutuMode()) {
                if (!v0_0.isOutbotEarphoneMode()) {
                    if (!v0_0.isBluetoothMode()) {
                        com.yunke.lib_common.util.LogUtil.i("CallingService", "工作手机模式：初始化系统广播监听");
                        h75.Q(this);
                        if (this.W == null) {
                            int v0_13 = com.yunke.lib_common.util.AppUtil.getPhoneType();
                            if ((v0_13 == com.yunke.lib_common.bean.PhoneBrandEnum.MOTOROLA) || ((v0_13 == com.yunke.lib_common.bean.PhoneBrandEnum.LENOVO) || (v0_13 == com.yunke.lib_common.bean.PhoneBrandEnum.MEIZU))) {
                                int v1_6 = new StringBuilder("注册 MotoCallBroadcastReceiver，机型: ");
                                v1_6.append(v0_13);
                                com.yunke.lib_common.util.LogUtil.i("CallingService", v1_6.toString());
                                this.W = new tc1(1);
                                int v0_18 = new android.content.IntentFilter();
                                v0_18.addAction("com.yunke.CALL_STATE_CHANGED");
                                af2.c0(this, this.W, v0_18, 2);
                                com.yunke.lib_common.util.LogUtil.i("CallingService", "MotoCallBroadcastReceiver 注册成功");
                            } else {
                                String v7_9 = new StringBuilder;
                                v7_9("非 Moto/Lenovo/Meizu 机型，跳过广播注册: ");
                                v7_9.append(v0_13);
                                com.yunke.lib_common.util.LogUtil.w("CallingService", v7_9.toString());
                            }
                        } else {
                            com.yunke.lib_common.util.LogUtil.w("CallingService", "MotoCallBroadcastReceiver 已注册，跳过");
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.i("CallingService", "蓝牙模式：初始化无障碍监听");
                        this.V0();
                        h75.Q(this);
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.i("CallingService", "外呼宝耳机模式：初始化无障碍/默认拨号监听，回连耳机");
                    this.V0();
                    h75.Q(this);
                    if (v0_0.isOutbotEarphoneMode()) {
                        if ((jg4.s == null) && (!jg4.t)) {
                            int v0_25;
                            int v0_24 = this.getSystemService("bluetooth");
                            if (!(v0_24 instanceof android.bluetooth.BluetoothManager)) {
                                v0_25 = 0;
                            } else {
                                v0_25 = ((android.bluetooth.BluetoothManager) v0_24);
                            }
                            if (v0_25 != 0) {
                                int v0_26 = v0_25.getAdapter();
                                if (v0_26 != 0) {
                                    jg4.t = 1;
                                    try {
                                        int v0_27 = v0_26.getProfileProxy(this.getApplicationContext(), new gc1(), 1);
                                    } catch (SecurityException) {
                                        v0_27 = 0;
                                    }
                                    if (v0_27 == 0) {
                                        jg4.t = 0;
                                    }
                                }
                            }
                        }
                        uc1.b(this);
                        fc1.O.o(this).e();
                    }
                }
            } else {
                com.yunke.lib_common.util.LogUtil.i("CallingService", "图图智控模式：初始化图图通话状态监听");
                this.V0();
                uk1.A = this.getApplicationContext();
                h75.Q(this);
            }
        } else {
            com.yunke.lib_common.util.LogUtil.i("CallingService", "外呼宝蓝牙版：初始化 HFP 电话事件状态机 + 传统通话监听（UAC 双连接）");
            this.V0();
            s63.a.h(this);
            h75.Q(this);
        }
        String v7_6;
        if (com.yunke.lib_http.account.AccountManage.INSTANCE.isNormalAppMode()) {
            String v7_5;
            String v7_3 = h75.q;
            if (v7_3 != null) {
                v7_5 = u40.$EnumSwitchMapping$0[v7_3.ordinal()];
            } else {
                v7_5 = -1;
            }
            if (v7_5 == 1) {
                v7_6 = "定制版本，使用企业服务监听";
            } else {
                if (v7_5 == 2) {
                    v7_6 = "无障碍服务已开启，可监听所有通话事件";
                } else {
                    if (v7_5 == 3) {
                        v7_6 = "已是默认拨号应用，可监听所有通话事件";
                    } else {
                        if (v7_5 == 4) {
                            v7_6 = "无障碍服务未开启，仅能监听来电接通";
                        } else {
                            if (v7_5 == 5) {
                                v7_6 = "图图智控已连接，可监听所有通话事件";
                            } else {
                                v7_6 = "未初始化";
                            }
                        }
                    }
                }
            }
        } else {
            v7_6 = "定制版本，企业广播主导 + PhoneStateListener 挂断兜底";
        }
        com.yunke.lib_common.util.LogUtil.i("CallingService", "通话监听状态: ".concat(v7_6));
        return;
    }

    public final void Q0()
    {
        java.util.concurrent.ExecutorService v0_5 = new StringBuilder("初始化小蜜  3   ");
        v0_5.append(this);
        com.yunke.lib_common.util.LogUtil.w("CallingService", v0_5.toString());
        l45.z = new com.yunke.lib_call.service.CallingService$initXiaomiConnection$1(this);
        com.yunke.lib_common.util.LogUtil.w("XiaomiSocket", "初始化小蜜Socket，audioSource=3");
        l45.h = this;
        if (l45.a == null) {
            l45.a = new okhttp3.OkHttpClient();
        }
        if (l45.a != null) {
            l45.i = 0;
            l45.j = 0;
            l45.k = 0;
            l45.l = 0;
            l45.w.submit(new nx3(27));
        } else {
            com.yunke.lib_common.util.LogUtil.w("XiaomiSocket", "startRecording but client is null");
        }
        this.I0();
        return;
    }

    public final void R()
    {
        java.util.ArrayList v0_0 = this.i;
        try {
            if (v0_0 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(v0_0.w, kotlinx.coroutines.Dispatchers.getIO(), 0, new tb0(2, 0), 2, 0);
            }
        } catch (Exception) {
        }
        java.util.ArrayList v0_2;
        if (this.h == null) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        String v1_1 = new StringBuilder("initCallData  开启录音(");
        v1_1.append(v0_2);
        v1_1.append(")，获取话术数据");
        com.yunke.lib_common.util.LogUtil.w("CallingService", v1_1.toString());
        this.m.clear();
        com.yunke.lib_call.service.CallingService.Q0 = new java.util.ArrayList();
        this.K();
        com.yunke.lib_common.util.LogUtil.w("CallingService", "pb启动模式  是否在通话前启动=true");
        return;
    }

    public final void R0()
    {
        try {
            if (com.yunke.lib_call.service.CallingService.Y()) {
                if (!vm.l()) {
                    boolean v0_3 = tm2.F(p70.j.getType());
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode())) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode())) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode())) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                                                    j4 v5_1 = this.x;
                                                    if (v5_1 != null) {
                                                        v5_1.a();
                                                    }
                                                    return;
                                                } else {
                                                    vm.p(0, 0, 4);
                                                    return;
                                                }
                                            } else {
                                                di4.p();
                                                return;
                                            }
                                        } else {
                                            g53.n();
                                            return;
                                        }
                                    } else {
                                        l45.g();
                                        return;
                                    }
                                } else {
                                }
                            }
                            q55.d();
                            return;
                        } else {
                        }
                    }
                    h71.c();
                    return;
                } else {
                    vm.p(0, 0, 4);
                    return;
                }
            } else {
                this.T0();
                return;
            }
        } catch (j4 v5_2) {
            ec4.n("stopAiSession 异常: ", v5_2.getMessage(), "CallingService");
            return;
        }
    }

    public final void S()
    {
        livekit.org.webrtc.audio.JavaAudioDeviceModule v0_6 = new com.yunke.lib_call.service.CallingService$initOpenAIConnection$1(this);
        if (g53.g) {
            f53 v1_8;
            g53.H = this.getApplicationContext();
            g53.d();
            com.yunke.lib_common.util.LogUtil.w("OpenAIRtcManage", "init OpenAI Realtime WebRTC");
            g53.e = this;
            g53.f = v0_6;
            livekit.org.webrtc.audio.JavaAudioDeviceModule v0_5 = 0;
            g53.g = 0;
            g53.i = 0;
            g53.j = 0;
            g53.o = 0;
            g53.k = 0;
            g53.l = 0;
            g53.m = 0;
            g53.n = 0;
            g53.p = 0;
            g53.q = 0;
            g53.s = 0;
            g53.t = 0;
            g53.u = 0;
            g53.v = 0;
            g53.w = 0;
            g53.x = 0;
            g53.y = 0;
            g53.z = 0;
            g53.A = 0;
            g53.R.set(0);
            g53.S.set(0);
            if (s63.r()) {
                v1_8 = 1;
            } else {
                f53 v1_6 = com.yunke.lib_http.account.AccountManage.INSTANCE;
                if ((!v1_6.isPhoneBridgeMode()) && (!v1_6.isOutbotEarphoneMode())) {
                    v1_8 = 0;
                }
            }
            f53 v1_10;
            g53.r = v1_8;
            if (!g53.r) {
                v1_10 = "回声抑制门: 保持启用（外呼宝 USB 声卡通路，无 AEC 有线路回声）";
            } else {
                v1_10 = "回声抑制门: 本通禁用（HFP 硬件 AEC / 工作手机 AIDL 分路无线路回声），恢复 AI 播报期打断";
            }
            com.yunke.lib_common.util.LogUtil.w("OpenAIRtcManage", v1_10);
            un4.a = 0;
            j70.l();
            g53.h = (g53.h + 1);
            int v4_2 = new StringBuilder("init: sessionGeneration=");
            v4_2.append(g53.h);
            com.yunke.lib_common.util.LogUtil.w("OpenAIRtcManage", v4_2.toString());
            livekit.org.webrtc.audio.JavaAudioDeviceModule v0_1 = livekit.org.webrtc.audio.JavaAudioDeviceModule.builder(this).setSampleRate(24000).setAudioAttributes(new android.media.AudioAttributes$Builder().setUsage(0).setContentType(0).build()).setUseHardwareAcousticEchoCanceler(0).setUseHardwareNoiseSuppressor(v0_5).setEnableVolumeLogger(v0_5).setAudioRecordErrorCallback(new e53()).setAudioTrackErrorCallback(new f53()).createAudioDeviceModule();
            g53.D = v0_1;
            if (v0_1 != null) {
                v0_1.setMicrophoneMute(1);
            }
            livekit.org.webrtc.audio.JavaAudioDeviceModule v0_2 = g53.D;
            if (v0_2 != null) {
                v0_2.setSpeakerMute(1);
            }
            livekit.org.webrtc.PeerConnectionFactory.initialize(livekit.org.webrtc.PeerConnectionFactory$InitializationOptions.builder(this).setFieldTrials("").createInitializationOptions());
            g53.b = livekit.org.webrtc.PeerConnectionFactory.builder().setAudioDeviceModule(g53.D).createPeerConnectionFactory();
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("OpenAIRtcManage", "init: 已有活跃会话，跳过重复初始化");
            g53.e = this;
            g53.f = v0_6;
            return;
        }
    }

    public final void S0()
    {
        long v0_0 = "unknown";
        this.y0(0);
        long v2_0;
        long v2_8 = Thread.currentThread().getStackTrace();
        if (v2_8.length <= 2) {
            v2_0 = "unknown";
        } else {
            boolean v3_1 = v2_8[2].getClassName();
            v3_1.getClass();
            boolean v3_2 = kotlin.text.StringsKt.e0(v3_1, 46);
            String v5_2 = v2_8[2].getMethodName();
            long v2_2 = v2_8[2].getLineNumber();
            String v4_1 = new StringBuilder();
            v4_1.append(v3_2);
            v4_1.append(".");
            v4_1.append(v5_2);
            v4_1.append(":");
            v4_1.append(v2_2);
            v2_0 = v4_1.toString();
        }
        long v2_5 = kotlin.Result.constructor-impl(v2_0);
        if (!kotlin.Result.isFailure-impl(v2_5)) {
            v0_0 = v2_5;
        }
        long v0_1 = ((String) v0_0);
        long v2_7 = android.os.SystemClock.elapsedRealtime();
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_1, this.v0)) || ((v2_7 - this.u0) >= 1000)) {
            String v4_8;
            String v4_7 = this.w0;
            if (v4_7 <= null) {
                v4_8 = "";
            } else {
                String v5_3 = this.v0;
                String v6_2 = new StringBuilder("  (repeated ");
                v6_2.append(v4_7);
                v6_2.append("× from ");
                v6_2.append(v5_3);
                v6_2.append(")");
                v4_8 = v6_2.toString();
            }
            ec4.o("stopScriptAudioTrackPlayer  caller=", v0_1, v4_8, "CallingService");
            this.u0 = v2_7;
            this.v0 = v0_1;
            this.w0 = 0;
        } else {
            this.w0 = (this.w0 + 1);
        }
        si v8_1 = this.g;
        if ((v8_1 != null) && (!v8_1.k)) {
            v8_1.i.incrementAndGet();
            v8_1.e = 0;
            v8_1.h.clear();
            v8_1.f = 0;
            v8_1.g = 0;
            v8_1.c();
        }
        return;
    }

    public final void T()
    {
        if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(this)) {
            kotlinx.coroutines.BuildersKt.launch$default(this.c, 0, 0, new h90(this, 0), 3, 0);
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "initSipConfig: 网络不可用，跳过SIP配置获取");
            return;
        }
    }

    public final void T0()
    {
        this.m0 = 0;
        lt2 v0_5 = this.h;
        if (v0_5 != null) {
            ((lt2) ((xc4) v0_5.c)).g();
        }
        lt2 v0_9 = this.h;
        if (v0_9 != null) {
            ((lt2) ((xc4) v0_9.c)).b();
        }
        lt2 v0_4 = this.o;
        if (v0_4 != null) {
            v0_4.g();
        }
        lt2 v1_1 = this.o;
        if (v1_1 != null) {
            v1_1.b();
        }
        return;
    }

    public final void U()
    {
        String v1_1 = new s70(this, 25);
        if (this.h != null) {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "获取语音识别initSpeechToText()     mSpeechToTextManager != null  ");
            String v5_4 = this.h;
            if (v5_4 != null) {
                v5_4.j(3, v1_1);
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "获取语音识别initSpeechToText()     初始化  mSpeechToTextManager    ");
            lt2 v4 = this.o;
            v4.getClass();
            String v2_2 = new fj2(this, v4);
            this.h = v2_2;
            v2_2.n(this);
            this.m0 = 0;
            String v5_1 = this.h;
            if (v5_1 != null) {
                v5_1.j(3, v1_1);
                return;
            }
        }
        return;
    }

    public final void U0(String p3)
    {
        com.yunke.lib_common.util.LogUtil.i("CallingService", "callConnected  开始通话  switchSpeech=".concat(p3));
        this.m0 = 0;
        if (this.o == null) {
            this.o = new lt2();
        }
        String v3_2 = this.h;
        if ((v3_2 == null) || (!((lt2) ((xc4) v3_2.c)).c)) {
            if (v3_2 != null) {
                ((lt2) ((xc4) v3_2.c)).b();
            }
            com.yunke.lib_common.util.LogUtil.i("CallingService", "callConnected  初始化语音识别  initSpeechToText");
            this.U();
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "复用已初始化的阿里 ASR，直接 startListening");
            String v3_9 = this.h;
            if (v3_9 != null) {
                v3_9.n(this);
            }
            this.L0();
            return;
        }
    }

    public final void V()
    {
        String v1_6 = new com.yunke.lib_call.service.CallingService$initXiaoouConnection$1(this);
        v55.V = v1_6;
        b55.U = v1_6;
        String v1_24 = q40.h;
        String v2_12 = java.util.concurrent.TimeUnit.SECONDS;
        String v3_7 = java.util.concurrent.TimeUnit.MILLISECONDS;
        if (!com.yunke.module_api.bean.WorkModelEnum.Companion.isXiaoOu2(tm2.F(p70.j.getType()))) {
            com.yunke.lib_common.util.LogUtil.w("XiaoouSocket", "初始化小欧Socket，audioSource=3");
            v55.h = this;
            if ((v55.b == null) || ((v55.d == null) || ((v55.e == null) || (v55.m)))) {
                String v28_1;
                String v18_1;
                String v1_25;
                v55.m().f();
                v55.Q.setLength(0);
                v55.R = "";
                v55.S = "";
                v55.T = "";
                v55.U = "";
                v1_24.A();
                long v6_7 = k55.f;
                k55.f = 0;
                if (v6_7 != 0) {
                    v1_24.u(v6_7);
                    v1_25 = "XiaoouSocket";
                    v28_1 = "Xiaoou WebSocket URL: ";
                    v18_1 = "?model=";
                    String v10_3 = v6_7.f;
                    int v4_10 = ec4.f(v6_7.a, "已合并预生成用量 text_in=", " audio_out=");
                    v4_10.append(v10_3);
                    com.yunke.lib_common.util.LogUtil.w("XiaoouGreeting", v4_10.toString());
                } else {
                    v1_25 = "XiaoouSocket";
                    v28_1 = "Xiaoou WebSocket URL: ";
                    v18_1 = "?model=";
                }
                un4.a = 0;
                v55.b = new okhttp3.OkHttpClient$Builder().connectTimeout(15000, v3_7).readTimeout(0, v3_7).writeTimeout(15000, v3_7).pingInterval(15, v2_12).build();
                String v2_3 = g55.a.e();
                String v3_1 = g55.c();
                int v4_3 = g55.f();
                if ((!kotlin.text.StringsKt.isBlank(v2_3)) && ((kotlin.text.StringsKt.V(v2_3, "wss://")) || ((kotlin.text.StringsKt.V(v2_3, "ws://")) || ((kotlin.text.StringsKt.V(v2_3, "https://")) || (kotlin.text.StringsKt.V(v2_3, "http://")))))) {
                    u55 v0_8;
                    if (!kotlin.text.StringsKt.p(v2_3, 63)) {
                        v0_8 = ec4.c(v2_3, v18_1, v4_3);
                    } else {
                        v0_8 = ec4.c(v2_3, "&model=", v4_3);
                    }
                    com.yunke.lib_common.util.LogUtil.w(v1_25, s12.k(v28_1, v0_8, ", model=", v4_3, ", connectTimeoutMs=15000"));
                    u55 v0_9 = new okhttp3.Request$Builder().url(v0_8);
                    String v1_4 = new StringBuilder("Bearer ");
                    v1_4.append(v3_1);
                    v55.d = v0_9.addHeader("Authorization", v1_4.toString()).build();
                    v55.e = new u55();
                    return;
                } else {
                    s12.v("Xiaoou WebSocket baseUrl 非法: baseUrl=\'", v2_3, "\', model=", v4_3, v1_25);
                    v55.r = 0;
                    v55.q = 0;
                    v55.x("小欧连接地址无效，请检查配置后重试");
                    return;
                }
            } else {
                com.yunke.lib_common.util.LogUtil.w("XiaoouSocket", "init: 预连接会话进行中，仅更新 listener");
                return;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("Xiaoou2Socket", "初始化小欧2.0 Socket，audioSource=3");
            b55.h = this;
            if ((b55.b == null) || ((b55.d == null) || ((b55.e == null) || (b55.m)))) {
                String v27_0;
                String v28_0;
                int v26;
                b55.Q.setLength(0);
                b55.R = "";
                b55.S = "";
                b55.T = "";
                v1_24.A();
                long v6_2 = k55.f;
                k55.f = 0;
                if (v6_2 != 0) {
                    v1_24.u(v6_2);
                    v26 = "Xiaoou2Socket";
                    v27_0 = ", model=";
                    v28_0 = "Xiaoou WebSocket URL: ";
                    String v9_1 = v6_2.f;
                    String v1_7 = ec4.f(v6_2.a, "已合并预生成用量 text_in=", " audio_out=");
                    v1_7.append(v9_1);
                    com.yunke.lib_common.util.LogUtil.w("XiaoouGreeting", v1_7.toString());
                } else {
                    v26 = "Xiaoou2Socket";
                    v27_0 = ", model=";
                    v28_0 = "Xiaoou WebSocket URL: ";
                }
                int v4_7;
                String v2_10;
                u55 v0_15;
                un4.a = 0;
                b55.b = new okhttp3.OkHttpClient$Builder().connectTimeout(15000, v3_7).readTimeout(0, v3_7).writeTimeout(15000, v3_7).pingInterval(15, v2_12).build();
                String v1_17 = g55.a.e();
                String v2_9 = g55.c();
                String v3_5 = g55.f();
                if (kotlin.text.StringsKt.isBlank(v1_17)) {
                    v4_7 = v26;
                    v0_15 = "\', model=";
                    v2_10 = "Xiaoou WebSocket baseUrl 非法: baseUrl=\'";
                } else {
                    if ((kotlin.text.StringsKt.V(v1_17, "wss://")) || ((kotlin.text.StringsKt.V(v1_17, "ws://")) || ((kotlin.text.StringsKt.V(v1_17, "https://")) || (kotlin.text.StringsKt.V(v1_17, "http://"))))) {
                        u55 v0_22;
                        if (!kotlin.text.StringsKt.p(v1_17, 63)) {
                            v0_22 = ec4.c(v1_17, "?model=", v3_5);
                        } else {
                            v0_22 = ec4.c(v1_17, "&model=", v3_5);
                        }
                        com.yunke.lib_common.util.LogUtil.w(v26, s12.k(v28_0, v0_22, v27_0, v3_5, ", connectTimeoutMs=15000"));
                        u55 v0_24 = new okhttp3.Request$Builder().url(v0_22);
                        String v1_22 = new StringBuilder("Bearer ");
                        v1_22.append(v2_9);
                        b55.d = v0_24.addHeader("Authorization", v1_22.toString()).build();
                        b55.e = new a55();
                        return;
                    } else {
                        v0_15 = "\', model=";
                        v2_10 = "Xiaoou WebSocket baseUrl 非法: baseUrl=\'";
                        v4_7 = v26;
                    }
                }
                s12.v(v2_10, v1_17, v0_15, v3_5, v4_7);
                b55.r = 0;
                b55.q = 0;
                b55.v("小欧连接地址无效，请检查配置后重试");
                return;
            } else {
                com.yunke.lib_common.util.LogUtil.w("Xiaoou2Socket", "init: 预连接会话进行中，仅更新 listener");
                return;
            }
        }
    }

    public final void V0()
    {
        String v1_0 = this.W;
        if (v1_0 != null) {
            try {
                this.unregisterReceiver(v1_0);
                com.yunke.lib_common.util.LogUtil.i("CallingService", "MotoCallBroadcastReceiver 已注销");
            } catch (String v1_2) {
                ec4.w("注销 MotoCallBroadcastReceiver 失败: ", v1_2.getMessage(), "CallingService");
            }
            this.W = 0;
        }
        return;
    }

    public final boolean X()
    {
        if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(this)) {
            return 1;
        } else {
            String v0_3 = this.getString(com.yunke.lib_common.R$string.not_network_tips);
            v0_3.getClass();
            this.b(v0_3);
            return 0;
        }
    }

    public final void a(byte[] p2)
    {
        this.c(p2, 0);
        return;
    }

    public final Object a0(kotlin.coroutines.jvm.internal.ContinuationImpl p9)
    {
        com.yunke.lib_call.service.c v0_2;
        if (!(p9 instanceof com.yunke.lib_call.service.c)) {
            v0_2 = new com.yunke.lib_call.service.c(this, p9);
        } else {
            v0_2 = ((com.yunke.lib_call.service.c) p9);
            long v1_2 = ((com.yunke.lib_call.service.c) p9).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.service.c) p9).label = (v1_2 - -2147483648);
            }
        }
        Object v8_1 = v0_2.result;
        String v9_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v0_2.label;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if (com.yunke.lib_call.accessibility.CallAccessibilityService.o == null) {
                com.yunke.lib_common.util.LogUtil.w("CallingService", "Moto downlink kick: 无障碍服务未运行，跳过 a11y 通路");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                v0_2.label = 1;
                if (kotlinx.coroutines.DelayKt.delay(150, v0_2) != v9_1) {
                    try {
                        Object v8_6 = y35.Q(1);
                    } catch (Object v8_7) {
                        ec4.w("Moto downlink kick: a11y click(true) error: ", v8_7.getMessage(), "CallingService");
                        v8_6 = 0;
                    }
                    ec4.p("Moto downlink kick: a11y 点击开扬声器 result=", "CallingService", v8_6);
                    if (v8_6 != null) {
                        v0_2.I$0 = v8_6;
                        v0_2.label = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) == v9_1) {
                            return v9_1;
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v1_1 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        try {
            boolean v4_1 = y35.Q(0);
        } catch (Object v8_13) {
            ec4.w("Moto downlink kick: a11y click(false) error: ", v8_13.getMessage(), "CallingService");
        }
        Object v8_15 = new StringBuilder;
        v8_15("Moto downlink kick: a11y 点击关扬声器 result=");
        v8_15.append(v4_1);
        com.yunke.lib_common.util.LogUtil.w("CallingService", v8_15.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_1);
    }

    public final void b(String p7)
    {
        p7.getClass();
        this.S0();
        this.u();
        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new e80(this, p7, 0), 2, 0);
        return;
    }

    public final void b0()
    {
        long v0 = System.currentTimeMillis();
        if ((v0 - this.f0) > 1000) {
            int v2_6 = this.g0;
            String v3_5 = this.h0;
            int v5 = this.i0;
            int v6 = this.j0;
            if ((((v2_6 + v3_5) + v5) + v6) > 0) {
                boolean v4_2 = this.P;
                v04 v7 = this.j;
                boolean v8 = this.B0;
                int v2_1 = ee.o("handlePlaybackSend 丢帧统计(近1s): !isOpenCall=", v2_6, v3_5, ", !isAITelephone=", ", intercept=");
                ax3.B(v2_1, v5, ", knowledgeBypass=", v6, " (activeLocalOpeningPlayback=");
                v2_1.append(v4_2);
                v2_1.append(", mScriptTypeEnum=");
                v2_1.append(v7);
                v2_1.append(", isInterceptAI=");
                v2_1.append(v8);
                v2_1.append(")");
                com.yunke.lib_common.util.LogUtil.w("CallingService", v2_1.toString());
            }
            this.g0 = 0;
            this.h0 = 0;
            this.i0 = 0;
            this.j0 = 0;
            this.f0 = v0;
        }
        return;
    }

    public final void c(byte[] p25, boolean p26)
    {
        long v2_0 = p25;
        if ((yr4.b) && ((p25 != 0) && ((yr4.b) && ((p25.length != 0) && (yr4.b))))) {
            Throwable v0_8 = yr4.c(p25);
            if (v0_8.length != 0) {
                Object v5_8 = yr4.e;
                if (v5_8 != null) {
                    v5_8.write(v0_8);
                }
                yr4.f = (yr4.f + v0_8.length);
            } else {
            }
        }
        Object v5_15 = 0;
        if (p70.l > 0) {
            com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
            if ((!com.yunke.lib_call.remote.RemoteSessionManager.d()) || (com.yunke.lib_call.remote.RemoteSessionManager.e())) {
                Throwable v0_51;
                if (this.N) {
                    v0_51 = p25;
                } else {
                    if (p25 == 0) {
                        v0_51 = 0;
                    } else {
                        v0_51 = new byte[p25.length];
                    }
                }
                if (v0_51 != null) {
                    if (v0_51.length == 0) {
                        int v7_16 = v0_51.length;
                        long v8_7 = com.yunke.lib_call.service.CallingService.Y();
                        long v9_18 = new StringBuilder("phoneBridge传入音频数据  size=");
                        v9_18.append(v7_16);
                        v9_18.append("  是否使用大模型=");
                        v9_18.append(v8_7);
                        com.yunke.lib_common.util.LogUtil.w("CallingService", v9_18.toString());
                    }
                    if (p26 == null) {
                        byte[] v4_4 = g75.L(v0_51);
                        if (v4_4 != null) {
                            v0_51 = v4_4;
                        }
                    }
                    if (!this.N) {
                        if (p26 == null) {
                            if (p25 == 0) {
                                v2_0 = v0_51;
                            } else {
                                byte[] v4_6 = g75.L(p25);
                                if (v4_6 != null) {
                                    v2_0 = v4_6;
                                }
                            }
                        } else {
                            if (p25 == 0) {
                            }
                        }
                    }
                    long v8_2;
                    byte[] v4_1 = java.util.Arrays.copyOf(v0_51, v0_51.length);
                    gi.d(v4_1);
                    if (!this.N) {
                        Throwable v0_90 = java.util.Arrays.copyOf(v2_0, v2_0.length);
                        if ((v0_90.length >= 2) && (gi.a == fi.c)) {
                            long v8_1 = gi.i;
                            if (v8_1 != 1065353216) {
                                gi.a(v0_90, (v0_90.length & -2), v8_1);
                            }
                        }
                        v8_2 = v0_90;
                    } else {
                        v8_2 = v4_1;
                    }
                    int v25_1;
                    long v18;
                    int v19_0;
                    ms4 v26_1;
                    com.yunke.lib_call.window.MicLevelMeter.INSTANCE.feed(v4_1, v4_1.length);
                    Throwable v0_1 = v4_1.length;
                    int v12_0 = 0;
                    if ((v0_1 >= 2) && ((v0_1 <= v4_1.length) && ((v0_1 % 2) == 0))) {
                        long v14_2 = (v0_1 / 2);
                        long v15_0 = new short[v14_2];
                        java.nio.ByteBuffer.wrap(v4_1, 0, v0_1).order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(v15_0);
                        Throwable v0_6 = 0;
                        int v3_1 = 0;
                        Object v17_0 = 0;
                        while (v0_6 < v14_2) {
                            Object v5_13 = v15_0[v0_6];
                            v17_0 = ((((double) v5_13) * ((double) v5_13)) + v17_0);
                            if (Math.abs(v5_13) > 200) {
                                v3_1++;
                            }
                            v0_6++;
                        }
                        v19_0 = v5_15;
                        v25_1 = 1141473280;
                        Throwable v0_7 = ((float) Math.sqrt((v17_0 / ((double) v14_2))));
                        int v3_3 = (((float) v3_1) / ((float) v14_2));
                        Object v5_6 = ((Number) ns4.e.invoke()).longValue();
                        if (v0_7 > ns4.c) {
                            ns4.c = v0_7;
                        }
                        if ((v0_7 <= 1141473280) || (v3_3 <= 1036831949)) {
                            v18 = v8_2;
                            v26_1 = 0;
                        } else {
                            long v9_13 = (((((long) v14_2) * 1000) + 8000) / 16000);
                            long v14_7 = (v5_6 - 30000);
                            try {
                                while(true) {
                                    int v11_0 = ns4.a;
                                    v11_0.removeFirst();
                                    v12_0 = v26_1;
                                    v8_2 = v18;
                                }
                                v18 = v8_2;
                                v26_1 = v12_0;
                                ns4.a.addLast(new ms4(v5_6, v9_13));
                                ns4.b = (ns4.b + v9_13);
                            } catch (Throwable v0_15) {
                                throw v0_15;
                            }
                            if (v11_0.isEmpty()) {
                            } else {
                                v26_1 = v12_0;
                                v18 = v8_2;
                                if (((ms4) v11_0.first()).a < v14_7) {
                                }
                            }
                        }
                        int v7_6 = ns4.d;
                        if ((v7_6 == v19_0) || ((v5_6 - v7_6) >= 5000)) {
                            ns4.d = v5_6;
                            Object v5_9 = ns4.a(5000);
                            Throwable v0_12 = String.format("%.1f", java.util.Arrays.copyOf(new Object[] {Float.valueOf(v0_7)}), 1));
                            int v3_7 = String.format("%.1f", java.util.Arrays.copyOf(new Object[] {Float.valueOf(ns4.c)}), 1));
                            Object v5_12 = ec4.f(v5_9, "上行能量: 最近5秒语音=", "ms 总语音=");
                            v5_12.append(ns4.b);
                            v5_12.append("ms 当前RMS=");
                            v5_12.append(v0_12);
                            s12.y(v5_12, " 最大RMS=", v3_7, "UplinkEnergyMonitor");
                        }
                    } else {
                        v19_0 = 0;
                        v18 = v8_2;
                        v26_1 = 0;
                        v25_1 = 1141473280;
                    }
                    com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
                    if ((com.yunke.lib_call.remote.RemoteSessionManager.q) && (com.yunke.lib_call.remote.RemoteSessionManager.q)) {
                        Throwable v0_20 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                        if (v0_20 != null) {
                            int v3_8 = v0_20.t;
                            Object v5_17 = v0_20.b;
                            v5_17.getClass();
                            int v6_3 = new StringBuilder("yunke/remote/");
                            v6_3.append(v5_17);
                            v6_3.append("/audio/up");
                            v0_20.k(v2_0, v3_8, v6_3.toString(), v0_20.l);
                        }
                    }
                    long v2_1;
                    if (!com.yunke.lib_call.remote.RemoteSessionManager.d()) {
                        v2_1 = v26_1;
                    } else {
                        com.yunke.lib_call.remote.RemoteSessionManager.l(v2_0);
                        j35.d(v18);
                        if (com.yunke.lib_call.remote.RemoteSessionManager.e()) {
                            v2_1 = 1;
                        } else {
                            return;
                        }
                    }
                    long v21_0;
                    if (!com.yunke.lib_call.service.CallingService.Y()) {
                        v21_0 = v2_1;
                        Throwable v0_25 = this.o;
                        if (v0_25 != null) {
                            v0_25.i.offer(java.util.Arrays.copyOf(v4_1, v4_1.length), 100, java.util.concurrent.TimeUnit.MILLISECONDS);
                        }
                    } else {
                        if (!vm.l()) {
                            Throwable v0_31 = tm2.F(p70.j.getType());
                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_31, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_31, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode()))) {
                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_31, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_31, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode()))) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_31, com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode())) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_31, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_31, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_31, com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                                                    Throwable v0_35 = this.x;
                                                    if ((v0_35 != null) && ((!v0_35.b) && (!Thread.currentThread().isInterrupted()))) {
                                                        java.util.concurrent.ExecutorService v1_6 = v4_1.length;
                                                        ax3.z(v1_6, "读取bytesRead=", "AICallManageTESTByte");
                                                        if (v1_6 > null) {
                                                            java.util.concurrent.ExecutorService v1_8 = java.util.Arrays.copyOf(v4_1, v4_1.length);
                                                            if (!v0_35.f.offer(v1_8, 100, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                                                                java.util.concurrent.ExecutorService v1_10 = Integer.valueOf(v1_8.length);
                                                                int v3_36 = new StringBuilder("警告：音频队列已满，丢弃数据包（");
                                                                v3_36.append(v1_10);
                                                                v3_36.append(" bytes）");
                                                                com.yunke.lib_common.util.LogUtil.w("ARtcCallManage", v3_36.toString());
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    vm.n(v4_1.length, v4_1);
                                                }
                                            } else {
                                                Throwable v0_41 = v4_1.length;
                                                if ((!di4.k) && ((di4.n) && ((di4.l) && ((!di4.q) && ((!di4.r.b) && (v0_41 > null)))))) {
                                                    Object v5_21 = di4.A;
                                                    if (v5_21 > v19_0) {
                                                        if (System.currentTimeMillis() >= v5_21) {
                                                            di4.A = v19_0;
                                                            j70.l();
                                                            com.yunke.lib_common.util.LogUtil.w("TantanSocket", "开场白打断延迟结束，恢复上行");
                                                        } else {
                                                            v21_0 = v2_1;
                                                            if (v21_0 == 0) {
                                                                j35.d(v18);
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    if (v0_41 != v4_1.length) {
                                                        v4_1 = java.util.Arrays.copyOf(v4_1, v0_41);
                                                    }
                                                    Throwable v0_43 = di4.d;
                                                    if (v0_43 != null) {
                                                        di4.G.execute(new fb0(26, v0_43, v4_1));
                                                    }
                                                }
                                            }
                                        } else {
                                            Throwable v0_44 = v4_1.length;
                                            if ((!g53.g) && ((g53.i) && ((g53.o) && (!g53.n)))) {
                                                int v3_40;
                                                java.util.concurrent.ExecutorService v1_28 = g53.d;
                                                if (v1_28 == null) {
                                                    v3_40 = 0;
                                                } else {
                                                    v3_40 = v1_28.state();
                                                }
                                                if (v3_40 == livekit.org.webrtc.DataChannel$State.OPEN) {
                                                    Object v5_22 = g53.p;
                                                    if (v5_22 > v19_0) {
                                                        if (System.currentTimeMillis() >= v5_22) {
                                                            g53.p = v19_0;
                                                            j70.l();
                                                        }
                                                    }
                                                    g53.G.submit(new i71(v0_44, v4_1));
                                                }
                                            }
                                        }
                                    } else {
                                        Throwable v0_46 = v4_1.length;
                                        if ((v0_46 > null) && (!l45.j)) {
                                            l45.y.submit(new i71(v4_1, v0_46, 3));
                                        }
                                    }
                                } else {
                                    Throwable v0_47 = v4_1.length;
                                    if (!com.yunke.module_api.bean.WorkModelEnum.Companion.isXiaoOu2(tm2.F(p70.j.getType()))) {
                                        if ((v0_47 > null) && ((!v55.m) && ((v55.c != null) && ((v55.p) && ((v55.x) && (!v55.j)))))) {
                                            Throwable v0_50 = Math.min(v4_1.length, v0_47);
                                            Object v5_24 = v55.y;
                                            if (v5_24 > v19_0) {
                                                if (System.currentTimeMillis() >= v5_24) {
                                                    v55.y = v19_0;
                                                    j70.l();
                                                }
                                            }
                                            v55.P.submit(new i71(v4_1, v0_50, 5));
                                        }
                                    } else {
                                        if ((v0_47 > null) && ((!b55.m) && ((b55.c != null) && ((b55.p) && ((b55.x) && (!b55.j)))))) {
                                            Throwable v0_52 = Math.min(v4_1.length, v0_47);
                                            Object v5_26 = b55.y;
                                            if (v5_26 > v19_0) {
                                                if (System.currentTimeMillis() >= v5_26) {
                                                    b55.y = v19_0;
                                                    j70.l();
                                                }
                                            }
                                            b55.P.submit(new i71(v4_1, v0_52, 4));
                                        }
                                    }
                                }
                            } else {
                                java.util.concurrent.ExecutorService v1_57 = v4_1.length;
                                if (com.yunke.module_api.bean.WorkModelEnum.Companion.isDouDou2(tm2.F(p70.j.getType()))) {
                                    if (i61.g().length() <= 0) {
                                        v21_0 = v2_1;
                                        com.yunke.lib_common.util.LogUtil.w("DouBaoSessionFacade", "全双工已开启但 API_KEY 为空，回退半双工");
                                    } else {
                                        if (!q61.p) {
                                            Object v5_28 = q61.E;
                                            if (v5_28 > v19_0) {
                                                if (System.currentTimeMillis() >= v5_28) {
                                                    q61.E = v19_0;
                                                    j70.l();
                                                    q61.e();
                                                    q61.X(v26_1);
                                                } else {
                                                    q61.X(1);
                                                }
                                            }
                                            if (lk.c) {
                                                Throwable v0_65 = lk.e;
                                                if (v0_65 != null) {
                                                    int v3_51 = lk.f;
                                                    if (v3_51 != 0) {
                                                        Object v5_30 = Math.min(v1_57, v4_1.length);
                                                        if (v5_30 > null) {
                                                            long v8_6 = System.currentTimeMillis();
                                                            int v10_6 = 640;
                                                            int v6_9 = ((lk.h + v5_30) / 640);
                                                            int v11_2 = v26_1;
                                                            while (v11_2 < v5_30) {
                                                                int v12_5 = Math.min((640 - lk.h), (v5_30 - v11_2));
                                                                long v14_9 = lk.g;
                                                                System.arraycopy(v4_1, v11_2, v14_9, lk.h, v12_5);
                                                                long v15_3 = (lk.h + v12_5);
                                                                lk.h = v15_3;
                                                                int v11_3 = (v11_2 + v12_5);
                                                                if (v15_3 < v10_6) {
                                                                    break;
                                                                }
                                                                int v7_18;
                                                                lk.h = v26_1;
                                                                v6_9--;
                                                                int v12_6 = v11_3;
                                                                byte[] v23 = v14_9;
                                                                int v10_11 = kotlin.ranges.RangesKt.coerceAtMost(Math.max((v8_6 - (((long) v6_9) * 20)), (lk.i + 1)), v8_6);
                                                                lk.i = v10_11;
                                                                lk.d.getClass();
                                                                if ((v3_51.c <= v19_0) || (v10_11 >= (v3_51.c + 250))) {
                                                                    int v13_12;
                                                                    if (lk.a == null) {
                                                                        v13_12 = v26_1;
                                                                    } else {
                                                                        int v13_9 = q61.h;
                                                                        if (v13_9 != 0) {
                                                                            if (!v13_9.i()) {
                                                                                if (v13_9.g() <= v19_0) {
                                                                                } else {
                                                                                }
                                                                            }
                                                                            v13_12 = 1;
                                                                        } else {
                                                                        }
                                                                    }
                                                                    v0_65.q = v13_12;
                                                                    v23.getClass();
                                                                    int v13_13 = v26_1;
                                                                    long v14_11 = v19_0;
                                                                    try {
                                                                        while (v13_13 < 320) {
                                                                            int v7_19 = (v13_13 * 2);
                                                                            v21_0 = v2_1;
                                                                            v14_11 += ((long) Math.abs(((v23[v7_19] & 255) | (v23[(v7_19 + 1)] << 8))));
                                                                            v13_13++;
                                                                            v2_1 = v21_0;
                                                                        }
                                                                    } catch (Throwable v0_66) {
                                                                        ec4.w("feedUplink error: ", v0_66.getMessage(), "Backchannel");
                                                                    }
                                                                    v21_0 = v2_1;
                                                                    v7_18 = v3_51;
                                                                    v0_65.b(v10_11, (((float) v14_11) / 1134559232));
                                                                } else {
                                                                    v0_65.h = v10_11;
                                                                    v21_0 = v2_1;
                                                                    v7_18 = v3_51;
                                                                }
                                                                v3_51 = v7_18;
                                                                v11_2 = v12_6;
                                                                v2_1 = v21_0;
                                                                v10_6 = 640;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            v21_0 = v2_1;
                                            if ((q61.e0) && (!q61.f0)) {
                                                Throwable v0_72 = Math.min(v1_57, v4_1.length);
                                                if (v0_72 >= 2) {
                                                    long v2_13 = (v0_72 / 2);
                                                    if (v2_13 > 0) {
                                                        int v12_7 = v26_1;
                                                        int v10_13 = 0;
                                                        while(true) {
                                                            int v3_55 = (v12_7 + 1);
                                                            if (v3_55 >= v0_72) {
                                                                break;
                                                            }
                                                            v10_13 += (((double) ((short) (((v4_1[v3_55] & 255) << 8) | (v4_1[v12_7] & 255)))) * ((double) ((short) (((v4_1[v3_55] & 255) << 8) | (v4_1[v12_7] & 255)))));
                                                            v12_7 += 2;
                                                        }
                                                        if (((float) Math.sqrt((v10_13 / ((double) v2_13)))) > v25_1) {
                                                            long v2_16 = System.currentTimeMillis();
                                                            try {
                                                                if (q61.e0) {
                                                                    if (!q61.f0) {
                                                                        q61.g0 = v2_16;
                                                                        q61.K(q61.O(), "voice");
                                                                    } else {
                                                                    }
                                                                }
                                                            } catch (Throwable v0_78) {
                                                                throw v0_78;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            q61.c.submit(new g4(java.util.Arrays.copyOf(v4_1, v1_57), 26));
                                        }
                                    }
                                } else {
                                    v21_0 = v2_1;
                                }
                                if (!l71.n) {
                                    long v2_20 = l71.t;
                                    if (v2_20 > v19_0) {
                                        if (System.currentTimeMillis() >= v2_20) {
                                            l71.t = v19_0;
                                            j70.l();
                                        }
                                    }
                                    l71.c0.submit(new i71(v4_1, v1_57, v26_1));
                                }
                            }
                        } else {
                            vm.n(v4_1.length, v4_1);
                        }
                    }
                }
            } else {
                if (p25 != 0) {
                    Throwable v0_85;
                    if (p26 == null) {
                        v0_85 = g75.L(p25);
                        if (v0_85 == null) {
                            v0_85 = p25;
                        }
                    }
                    java.util.concurrent.ExecutorService v1_60 = java.util.Arrays.copyOf(v0_85, v0_85.length);
                    gi.d(v1_60);
                    com.yunke.lib_call.remote.RemoteSessionManager.l(v0_85);
                    j35.d(v1_60);
                    com.yunke.lib_call.window.MicLevelMeter.INSTANCE.feed(v1_60, v1_60.length);
                    return;
                }
            }
        }
        return;
    }

    public final void c0(boolean p2)
    {
        if (p2 != 0) {
            if (this.N) {
                int v2_6 = this.G0;
                if (((v2_6 == 0) || (v2_6.isShowing() != 1)) && (this.G0 == null)) {
                    int v2_3 = new com.yunke.lib_call.window.MessageWindow(this, new com.yunke.lib_call.service.CallingService$networkTips$1(this));
                    this.G0 = v2_3;
                    v2_3.show();
                    int v2_4 = this.G0;
                    if (v2_4 != 0) {
                        String v0_3 = this.getString(com.yunke.lib_common.R$string.hang_up_call);
                        v0_3.getClass();
                        v2_4.setConfirmText(v0_3);
                    }
                    int v2_5 = this.G0;
                    if (v2_5 != 0) {
                        String v0_5 = this.getString(com.yunke.lib_common.R$string.back_to_manual);
                        v0_5.getClass();
                        v2_5.setResetText(v0_5);
                    }
                    int v2_7 = this.G0;
                    if (v2_7 != 0) {
                        v2_7.setContent("当前网络异常,请检查网络\nAI对话中断,是否需要转人工?");
                    }
                    com.yunke.lib_call.window.MessageWindow v1_1 = this.G0;
                    if (v1_1 != null) {
                        v1_1.setCountDownTimer(15);
                    }
                }
                return;
            } else {
                com.yunke.lib_common.util.LogUtil.w("CallingService", "networkTips   网络异常提示   已转人工      不显示");
                return;
            }
        } else {
            int v2_10 = this.G0;
            if (v2_10 != 0) {
                v2_10.dismiss();
            }
            this.G0 = 0;
            return;
        }
    }

    public final void d(int p11, String p12, boolean p13)
    {
        p12.getClass();
        if (p70.l()) {
            if ((!zz4.v) && (!zz4.w)) {
                v04 v3 = v04.a;
                if ((this.j != v3) || (!tm2.i(p70.j.getType()).getTransferHumanAfterOpening())) {
                    StringBuilder v0_5 = v2.a();
                    String v2_1 = ec4.j("客户说话：", p12, " isFinal=", "   是否支持打断 ", p13);
                    v2_1.append(v0_5);
                    com.yunke.lib_common.util.LogUtil.w("CallingService", v2_1.toString());
                    this.t();
                    kotlinx.coroutines.CoroutineScope v4_4 = this.c;
                    if (p13 == 0) {
                        kotlinx.coroutines.BuildersKt.launch$default(v4_4, kotlinx.coroutines.Dispatchers.getMain(), 0, new w90(p11, p12, 0), 2, 0);
                        if (v2.a()) {
                            if (this.j != v3) {
                                if (p12.length() >= 2) {
                                    ec4.p("判断是否有聆听话术  isFirstInterrupt=", "CallingService", this.r);
                                    if (!this.r) {
                                        this.S0();
                                    } else {
                                        this.r = 0;
                                        androidx.lifecycle.MutableLiveData v10_7 = this.i;
                                        if (v10_7 != null) {
                                            com.yunke.module_db.bean.ScriptRecordDbBean v11_19 = tm2.i(p70.j.getType()).getFriendlyListen();
                                            java.util.ArrayList v12_3 = v10_7.A;
                                            int v13_2 = v12_3.size();
                                            StringBuilder v0_11 = new StringBuilder("callConnected  开始通话  是否开启聆听好友=");
                                            v0_11.append(v11_19);
                                            v0_11.append("  listenerScriptList=");
                                            v0_11.append(v13_2);
                                            com.yunke.lib_common.util.LogUtil.i("CallingService", v0_11.toString());
                                            if ((tm2.i(p70.j.getType()).getFriendlyListen()) && (!v12_3.isEmpty())) {
                                                v10_7.d.postValue(kc0.n(v12_3));
                                                return;
                                            }
                                        }
                                    }
                                }
                            } else {
                                String v2_0 = tm2.k(p70.j.getType());
                                com.yunke.module_db.bean.ScriptRecordDbBean v11_3 = v2_0 cmp 0;
                                if ((v11_3 <= null) || (this.D0 != null)) {
                                    if ((v11_3 <= null) && (p12.length() >= 2)) {
                                        this.S0();
                                        return;
                                    }
                                } else {
                                    com.yunke.module_db.bean.ScriptRecordDbBean v11_6 = new StringBuilder("正在播放开场白  打断延迟=");
                                    v11_6.append(v2_0);
                                    com.yunke.lib_common.util.LogUtil.w("CallingService", v11_6.toString());
                                    this.u();
                                    this.D0 = kotlinx.coroutines.BuildersKt.launch$default(this.e, kotlinx.coroutines.Dispatchers.getIO(), 0, new z80(v2_0, this, 0), 2, 0);
                                    return;
                                }
                            }
                        }
                        return;
                    } else {
                        kotlinx.coroutines.BuildersKt.launch$default(v4_4, kotlinx.coroutines.Dispatchers.getMain(), 0, new v90(this, p12, p11, 0), 2, 0);
                        return;
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("CallingService", "开场白后切人工模式，忽略ASR结果  result=".concat(p12));
                    return;
                }
            } else {
                androidx.lifecycle.MutableLiveData v10_3 = new StringBuilder;
                v10_3("挂断阶段拦截 onTranscriberResult: ");
                v10_3.append(p12);
                v10_3.append(" isFinal=");
                v10_3.append(p13);
                com.yunke.lib_common.util.LogUtil.w("CallingService", v10_3.toString());
                return;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "还没有接听，不匹配话术  result=".concat(p12));
            return;
        }
    }

    public final void d0(androidx.lifecycle.LiveData p3, kotlin.jvm.functions.Function1 p4)
    {
        if (p3 != null) {
            k2 v0_1 = new k2(1, p4);
            p3.observeForever(v0_1);
            this.M.add(new l2(6, p3, v0_1));
            return;
        } else {
            return;
        }
    }

    public final void e(com.yunke.lib_speech.bean.CodeEnum p9, String p10)
    {
        p9.getClass();
        String v0_1 = x70.$EnumSwitchMapping$3[p9.ordinal()];
        int v2_2 = this.s;
        if (v0_1 == 1) {
            ax3.z(this.t, "初始化失败,重新初始化  retryCount=", "CallingService");
            boolean v9_2 = this.t;
            if (v9_2 < v2_2) {
                this.t = (v9_2 + 1);
                kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new ea0(this, 0), 2, 0);
            }
        } else {
            if (v0_1 == 2) {
                ax3.z(this.t, "asr token失败   retryCount=", "CallingService");
                boolean v9_5 = this.t;
                if (v9_5 < v2_2) {
                    this.t = (v9_5 + 1);
                    boolean v9_7 = this.h;
                    if (v9_7) {
                        v9_7.f();
                    }
                    boolean v9_11;
                    this.h = 0;
                    this.o = 0;
                    this.o = new lt2();
                    if (this.h == null) {
                        v9_11 = 0;
                    } else {
                        v9_11 = 1;
                    }
                    StringBuilder v10_4 = new StringBuilder("重新获取token  getToken()     ");
                    v10_4.append(v9_11);
                    com.yunke.lib_common.util.LogUtil.w("CallingService", v10_4.toString());
                    if (this.X()) {
                        this.L(1);
                        return;
                    }
                }
            } else {
                if (v0_1 == 3) {
                    ec4.w("启动失败 ", p10, "CallingService");
                    if ((p10 != null) && (p10.length() > 0)) {
                        com.yunke.lib_call.service.CallingService.G(this, p10, 0, 0, 30);
                        return;
                    }
                } else {
                    if (v0_1 == 4) {
                        boolean v9_17 = new StringBuilder("连续麦克风异常，弹窗提示并挂断电话 ");
                        v9_17.append(p10);
                        com.yunke.lib_common.util.LogUtil.w("CallingService", v9_17.toString());
                        this.D("ASR连续麦克风异常，挂断电话");
                        if (p10 == null) {
                            p10 = "麦克风异常，无法采集通话音频，请检查设备后重试";
                        }
                        com.yunke.lib_call.service.CallingService.G(this, p10, 0, 0, 30);
                        return;
                    } else {
                        if (v0_1 == 5) {
                            ec4.w("ASR业务错误 ", p10, "CallingService");
                            return;
                        } else {
                            String v8_3 = new StringBuilder;
                            v8_3("语音识别错误，code=");
                            v8_3.append(p9);
                            com.yunke.lib_common.util.LogUtil.w("CallingService", v8_3.toString());
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    public boolean e0(String p1)
    {
        return 0;
    }

    public final void f()
    {
        if (hy.a == r60.c) {
            kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new c80(this, 0), 2, 0);
            return;
        } else {
            kotlinx.coroutines.CoroutineScope v1_2 = new StringBuilder("accept() 来电已结束，取消自动接听 status=");
            v1_2.append(hy.a);
            com.yunke.lib_common.util.LogUtil.w("CallingService", v1_2.toString());
            this.s("accept_call_not_incoming");
            return;
        }
    }

    public final void f0(boolean p3)
    {
        com.yunke.lib_common.util.LogUtil.w("CallingService", "豆包意图识别：用户说话，取消退出意图挂断");
        this.z0 = 0;
        zz4.u = 0;
        q55.c(0);
        if ((!this.A0) || (p3)) {
            this.v();
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "当前挂断任务由关键词触发，跳过取消");
            return;
        }
    }

    public final void g0(long p6, boolean p8)
    {
        this.z0 = p8;
        if ((!this.A0) || (this.p0 == null)) {
            long v2_1;
            if (p6 <= 0) {
                v2_1 = 2000;
            } else {
                v2_1 = (500 + p6);
            }
            StringBuilder v0_2 = new StringBuilder("豆包意图识别：用户退出意图，retryable=");
            v0_2.append(p8);
            v0_2.append("，待播放音频=");
            v0_2.append(p6);
            v0_2.append("ms，等待播完挂断(兜底=");
            v0_2.append(v2_1);
            v0_2.append("ms)");
            com.yunke.lib_common.util.LogUtil.w("CallingService", v0_2.toString());
            this.A("豆包意图识别：用户退出意图", v2_1, 0);
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "豆包意图识别：用户退出意图，但已有关键词挂断任务在等待，跳过退出意图挂断");
            return;
        }
    }

    public final void h0(boolean p2)
    {
        this.B0 = p2;
        if (p2 != null) {
            this.F0 = 0;
            if ((!this.P) || (this.j != v04.a)) {
                this.S0();
                pr1 v1_1 = this.C;
                if (v1_1 != null) {
                    pr1 v1_2 = v1_1.b;
                    if (v1_2 != null) {
                        v1_2.c();
                    }
                }
            }
        }
        return;
    }

    public final void i0()
    {
        android.app.Notification v0_0 = com.yunke.lib_common.util.AppUtil.INSTANCE;
        int v1_3 = v0_0.getAppName(com.yunke.lib_call.CallApp.INSTANCE.getContext());
        String v2 = "";
        if (v1_3 == 0) {
            v1_3 = "";
        }
        android.app.Notification v0_1;
        android.app.PendingIntent v3_0 = new android.content.Intent(this, this.getClass());
        v3_0.setAction("action_ai_task_detail");
        android.app.PendingIntent v3_1 = android.app.PendingIntent.getService(this, 0, v3_0, 201326592);
        android.app.Notification v6_0 = this.a;
        nu2 v4_4 = new android.app.NotificationChannel(v6_0, v1_3, 0);
        v4_4.enableLights(1);
        v4_4.setShowBadge(1);
        v4_4.setLockscreenVisibility(1);
        int v8_1 = this.getSystemService("notification");
        v8_1.getClass();
        ((android.app.NotificationManager) v8_1).createNotificationChannel(v4_4);
        if (this.w.length() <= 0) {
            v0_1 = v0_0.getAppName(this);
        } else {
            v0_1 = "AI任务";
        }
        nu2 v4_7 = this.w;
        if (v4_7.length() != 0) {
            v2 = v4_7;
        }
        nu2 v4_9 = new nu2(this, v1_3);
        v4_9.o = v6_0;
        android.app.Notification v6_1 = v4_9.q;
        v6_1.icon = com.yunke.module_call.R$mipmap.ic_app_logo_r;
        v4_9.e = nu2.b(v0_1);
        v4_9.f = nu2.b(v2);
        v4_9.g = v3_1;
        v4_9.c(16, 1);
        v4_9.i = 0;
        v4_9.c(2, 1);
        v6_1.defaults = 8;
        v4_9.c(8, 1);
        android.app.Notification v0_7 = v4_9.a();
        v0_7.getClass();
        this.startForeground(1, v0_7);
        return;
    }

    public final void j0()
    {
        String v0_13;
        String v2_3 = 0;
        if (this.j != v04.a) {
            v0_13 = 0;
        } else {
            v0_13 = 1;
        }
        if (v0_13 != null) {
            this.y0(0);
            this.j = v04.c;
            j70.l();
        }
        this.r = 1;
        if (!tm2.i(p70.j.getType()).getAutoHangupAfterOpening()) {
            if (!v2.b()) {
                if ((v0_13 == null) || (!tm2.i(p70.j.getType()).getTransferHumanAfterOpening())) {
                    if (this.X()) {
                        if ((this.j == v04.b) && (tm2.i(p70.j.getType()).getTransferHumanAfterDefaultReply())) {
                            v2_3 = 1;
                        }
                        String v0_14 = this.j;
                        StringBuilder v1_9 = new StringBuilder("回复播放完成，切换到人工 mScriptTypeEnum=");
                        v1_9.append(v0_14);
                        v1_9.append("     isDefReply=");
                        v1_9.append(v2_3);
                        v1_9.append(" ");
                        com.yunke.lib_common.util.LogUtil.w("CallingService", v1_9.toString());
                        if (v2_3 == null) {
                            this.t();
                            this.I0();
                            return;
                        } else {
                            String v0_19 = this.getString(com.yunke.lib_common.R$string.after_the_default_reply_ends);
                            v0_19.getClass();
                            this.b(v0_19);
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("CallingService", "播放完开场白后切换人工接听");
                    String v0_22 = this.getString(com.yunke.lib_common.R$string.manual_after_opening_script);
                    v0_22.getClass();
                    this.b(v0_22);
                    return;
                }
            } else {
                String v0_24 = this.getString(com.yunke.lib_common.R$string.opening_statement_ends_playing);
                v0_24.getClass();
                this.b(v0_24);
                return;
            }
        } else {
            if (he2.d) {
                String v0_29 = tm2.i(p70.j.getType()).getDynamicOpeningHangUpDelaySec();
                if (v0_29 > null) {
                    ee.y(v0_29, "动态开场白播放完成，延迟 ", "s 后挂断", "CallingService");
                    this.z((((long) v0_29) * 1000), "播放完动态开场白后");
                    return;
                }
            }
            this.D("播放完开场白后  挂断");
            return;
        }
    }

    public final void k0(String p4)
    {
        v04 v0_5;
        p4.getClass();
        if ((!this.P) && (this.j != v04.a)) {
            v0_5 = 0;
        } else {
            v0_5 = 1;
        }
        this.y0(0);
        StringBuilder v1_1 = new StringBuilder("onPlayError: ");
        v1_1.append(p4);
        v1_1.append("  wasOpening=");
        ec4.v(v1_1, v0_5, "CallingService");
        v04 v4_4 = p70.j.getType();
        if ((v0_5 != null) && ((!tm2.i(v4_4).getAutoHangupAfterOpening()) && ((!tm2.i(v4_4).getTransferHumanAfterOpening()) && (!v2.b())))) {
            if (this.j == v04.a) {
                this.j = v04.c;
            }
            j70.l();
            this.t();
            this.I0();
        }
        return;
    }

    public final void l()
    {
        String v0_0 = p70.i();
        String v2_2 = new StringBuilder("phone=");
        v2_2.append(v0_0);
        v2_2.append("   是否人工介入=");
        v2_2.append(hy.g);
        com.yunke.lib_common.util.LogUtil.w("CallingService", v2_2.toString());
        if (!kotlin.text.StringsKt.isBlank(v0_0)) {
            long v3_0 = android.os.SystemClock.elapsedRealtime();
            long v5_1 = (v3_0 - this.K);
            if (v5_1 >= 5000) {
                this.K = v3_0;
                this.q(v0_0);
                return;
            } else {
                ec4.l(v5_1, "人工介入回拨去重：", "ms 内已触发过，跳过双拨", "CallingService");
                return;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.e("CallingService", "人工介入回拨失败：号码为空");
            return;
        }
    }

    public void l0(String p1)
    {
        p1.getClass();
        return;
    }

    public final void m(k70 p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new d80(p7, this, 0), 2, 0);
        return;
    }

    public void m0(String p1)
    {
        p1.getClass();
        return;
    }

    public final void n()
    {
        String v3_1 = 1;
        try {
            yr4.d("callConnected", 1);
            yr4.o = 0;
        } catch (boolean v0_4) {
            throw v0_4;
        }
        if (this.N) {
            boolean v0_11 = this.Z;
            if (v0_11) {
                boolean v0_18 = v0_11.e;
                if (!v0_18.isCompleted()) {
                    com.yunke.lib_common.util.LogUtil.w("AnswerStrategy", "onCallConnected() signal -> activeSignal.complete");
                    v0_18.complete(kotlin.Unit.INSTANCE);
                }
            }
            boolean v0_40 = this.a0;
            if ((v0_40) && (v0_40.isActive() == 1)) {
                boolean v0_50 = this.a0;
                if (v0_50) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_50, 0, 1, 0);
                }
            }
            this.a0 = 0;
            this.Z = 0;
            yi.d("callConnected");
            af2.f0("callConnected 新通话接通", 0);
            g2.r(0, "callConnected 新通话接通");
            this.B0 = 0;
            this.z0 = 0;
            boolean v0_65 = this.y;
            if (!v0_65) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("addWxHelper");
                v0_65 = 0;
            }
            kotlinx.coroutines.CoroutineScope v5_15 = v0_65.f;
            if (v5_15 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v5_15, 0, 1, 0);
            }
            v0_65.f = 0;
            v0_65.n = 0;
            v0_65.g = 0;
            v0_65.h = 0;
            v0_65.l = 0;
            v0_65.k();
            boolean v0_81 = this.i;
            if (v0_81) {
                v0_81.E = 0;
                v0_81.B.clear();
                com.yunke.lib_common.util.LogUtil.w("CallingViewModel", "下一个电话开始了，清空聊天内容");
            }
            boolean v0_84 = this.n0;
            if (v0_84) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_84, 0, 1, 0);
            }
            this.n0 = 0;
            this.r("callConnected");
            kotlinx.coroutines.MainCoroutineDispatcher v6_12 = new StringBuilder("callConnected  开始通话  查询开场白  是否开通AI外呼=");
            v6_12.append(v2.a);
            v6_12.append(" ");
            com.yunke.lib_common.util.LogUtil.w("CallingService", v6_12.toString());
            if (v2.a) {
                if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(this)) {
                    boolean v0_90 = this.i;
                    if (v0_90) {
                        v0_90.l(p70.f());
                    }
                    boolean v0_92 = this.i;
                    if (v0_92) {
                        v0_92.m(p70.f());
                    }
                    this.t = 1;
                    com.yunke.lib_common.util.LogUtil.i("CallingService", "callConnected  开始通话  retryCount=1");
                    if ((com.yunke.lib_http.account.AccountManage.INSTANCE.isBleOutbotAudioMode()) && ((!hy.o) && (!(this instanceof com.yunke.lib_call.simulator.SimulatorCallingService)))) {
                        boolean v0_7 = pq.o.l(this);
                        if (v0_7.a.Q()) {
                            kotlinx.coroutines.CoroutineScope v5_3 = v0_7.a;
                            if (v5_3.M) {
                                if (!v5_3.O()) {
                                    com.yunke.lib_common.util.LogUtil.e("CallingService", "callConnected  蓝牙音频通路不健康，尝试自愈: ".concat(v5_3.h()));
                                    try {
                                        boolean v0_13 = v5_3.E0();
                                    } catch (boolean v0_14) {
                                        ec4.n("callConnected  tryHealAudioTx 异常: ", v0_14.getMessage(), "CallingService");
                                        v0_13 = 0;
                                    }
                                    if ((v0_13) && (v5_3.O())) {
                                        com.yunke.lib_common.util.LogUtil.w("CallingService", "callConnected  蓝牙音频通路自愈成功: ".concat(v5_3.h()));
                                    } else {
                                        com.yunke.lib_common.util.LogUtil.e("CallingService", "callConnected  蓝牙音频通路自愈失败，不启动AI流程，直接转人工: ".concat(v5_3.h()));
                                        p70.o(1, "外呼宝音频异常");
                                        this.b("外呼宝音频异常，已转人工");
                                        au2.b();
                                        return;
                                    }
                                }
                                boolean v0_19 = this.r0;
                                if (v0_19) {
                                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_19, 0, 1, 0);
                                }
                                this.r0 = 0;
                                this.r0 = kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getIO(), 0, new oa0(this, 0), 2, 0);
                                boolean v0_25;
                                this.E("接通");
                                boolean v0_22 = this.C;
                                if ((!v0_22) || ((v0_22.b instanceof com.yunke.lib_call.earphone.EarphoneAudioManage) != 1)) {
                                    v0_25 = 0;
                                } else {
                                    v0_25 = 1;
                                }
                                if ((v0_25) && (!(this instanceof com.yunke.lib_call.simulator.SimulatorCallingService))) {
                                    if ((!com.yunke.lib_http.account.AccountManage.INSTANCE.isOutbotEarphoneMode()) || (!fc1.O.o(this).h())) {
                                        boolean v0_32 = 0;
                                    } else {
                                        v0_32 = 1;
                                    }
                                    if (!v0_32) {
                                        com.yunke.lib_common.util.LogUtil.e("CallingService", "callConnected  外呼宝耳机未就绪，不启动AI流程，直接转人工");
                                        p70.o(1, "AI工作耳机未连接");
                                        this.b("AI工作耳机未连接，已转人工");
                                        au2.b();
                                        return;
                                    }
                                }
                                this.N = 1;
                                this.O = 0;
                                vm.r(1);
                                g75.s = 0;
                                g75.t = 0;
                                g75.u = 0;
                                g75.v = 0;
                                g75.w = 0;
                                g75.x = 0;
                                g75.q = 0;
                                g75.r = 0;
                                com.yunke.lib_common.util.LogUtil.w("NoiseReducer", "降噪器状态已重置");
                                gi.a = fi.a;
                                gi.b = 1065353216;
                                gi.c = 0;
                                gi.d = 0;
                                gi.e = 0;
                                kotlin.collections.ArraysKt.r(0, gi.f);
                                gi.g = 0;
                                gi.h = 0;
                                gi.i = 1065353216;
                                gi.j = 0;
                                gi.k = 0;
                                gi.l = 0;
                                gi.m = 0;
                                if (gi.b != 1065353216) {
                                    gi.c(1065353216);
                                }
                                boolean v0_44;
                                com.yunke.lib_common.util.LogUtil.i("AudioGainCalibrator", "reset");
                                com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
                                com.yunke.lib_call.remote.RemoteSessionManager.k();
                                this.l0(p70.h);
                                this.f.d();
                                boolean v0_41 = this.C;
                                if ((!v0_41) || ((v0_41.b instanceof com.yunke.lib_call.earphone.EarphoneAudioManage) != 1)) {
                                    v0_44 = 0;
                                } else {
                                    v0_44 = 1;
                                }
                                if (v0_44) {
                                    com.yunke.lib_common.util.LogUtil.w("CallingService", "callConnected  外呼宝耳机：通话接通，建立注入会话");
                                    boolean v0_46 = this.C;
                                    if (v0_46) {
                                        v0_46.f();
                                    }
                                }
                                boolean v0_49;
                                boolean v0_47 = r22.G;
                                if (!v0_47) {
                                    v0_49 = qx.b;
                                } else {
                                    int v7_11;
                                    int v7_8 = r22.G;
                                    if ((v7_8 == 0) || ((v7_8.k) || (((System.currentTimeMillis() - v7_8.g) > 60000) || ((v7_8.h.length() <= 0) && ((v7_8.e != 3) || (v7_8.i.length() != 0)))))) {
                                        v7_11 = 0;
                                    } else {
                                        v7_11 = 1;
                                    }
                                    if (v7_11 == 0) {
                                    } else {
                                        int v7_12 = v0_47.e;
                                        if ((v7_12 != 3) && (v7_12 != 4)) {
                                        } else {
                                            int v7_13;
                                            if (v7_12 != 3) {
                                                v7_13 = 0;
                                            } else {
                                                v7_13 = 1;
                                            }
                                            int v9_10;
                                            if (v7_13 == 0) {
                                                v9_10 = "AXB中转";
                                            } else {
                                                v9_10 = "双向呼叫";
                                            }
                                            int v10_1 = v0_47.a;
                                            StringBuilder v11_3 = new StringBuilder();
                                            v11_3.append(v9_10);
                                            v11_3.append("：APP侧已接通(callId=");
                                            v11_3.append(v10_1);
                                            v11_3.append(")，等待客户侧接通（卡信广播）");
                                            com.yunke.lib_common.util.LogUtil.w("BridgeCallController", v11_3.toString());
                                            ya0 v8_6 = v0_47.h;
                                            if (v8_6.length() > 0) {
                                                v0_47.i = v8_6;
                                            }
                                            boolean v0_51;
                                            v0_47.h = "";
                                            if (v7_13 == 0) {
                                                v0_51 = "中转已接通";
                                            } else {
                                                v0_51 = "回拨已接通";
                                            }
                                            if (ay.d != null) {
                                                com.yunke.lib_common.util.LogUtil.w("BridgeCallController", "桥接接通 watchdog 取消：".concat(v0_51));
                                            }
                                            boolean v0_53 = ay.d;
                                            if (v0_53) {
                                                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_53, 0, 1, 0);
                                            }
                                            ay.d = 0;
                                            ay.e = 1;
                                            v0_49 = qx.a;
                                        }
                                    }
                                }
                                boolean v0_54 = v0_49.ordinal();
                                if (!v0_54) {
                                    if (!(this instanceof com.yunke.lib_call.simulator.SimulatorCallingService)) {
                                        this.M0();
                                        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new j80(this, 0), 2, 0);
                                        q40.J(this);
                                        return;
                                    } else {
                                        com.yunke.lib_common.util.LogUtil.w("CallingService", "callConnected 模拟电话忽略桥接 WaitCallee");
                                    }
                                } else {
                                    if (v0_54 != 1) {
                                        wq1.q();
                                        return;
                                    }
                                }
                                if (s63.r()) {
                                    com.yunke.lib_common.util.LogUtil.w("CallingService", "callConnected  外呼宝蓝牙版：CALL=1 接通，启动 BLE 音频发送流");
                                    boolean v0_60 = this.C;
                                    if (v0_60) {
                                        v0_60.f();
                                    }
                                }
                                int v7_21;
                                this.r("reschedule");
                                ya0 v8_9 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT;
                                if (p70.j != v8_9) {
                                    v7_21 = 0;
                                } else {
                                    v7_21 = 1;
                                }
                                ya0 v8_15;
                                ya0 v8_13 = kotlin.ranges.RangesKt.coerceAtLeast(tm2.n(v8_9.getType()).getAiStartDelaySec(), 0);
                                if (v8_13 > null) {
                                    v8_15 = (((long) v8_13) * 1000);
                                } else {
                                    v8_15 = 0;
                                }
                                if (h75.x().length() <= 0) {
                                    v3_1 = 0;
                                }
                                if ((v7_21 == 0) || ((v3_1 == null) || (v8_15 <= 0))) {
                                    int v10_5 = 0;
                                } else {
                                    v10_5 = v8_15;
                                }
                                if (v10_5 > 0) {
                                    kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new za0(this, 0), 2, 0);
                                    q40.J(this);
                                    ec4.t(s12.n(v10_5, "callConnected  接通后延迟 ", "ms 再启动AI（分机=", h75.x()), "）", "CallingService");
                                    this.o0 = kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new ab0(v10_5, this, 0), 2, 0);
                                } else {
                                    if ((v8_15 > 0) && ((v7_21 == 0) || (v3_1 == null))) {
                                        kotlinx.coroutines.CoroutineScope v5_13 = com.yunke.lib_common.util.PhoneUtil.INSTANCE.fullDialNumber(p70.f(), h75.x());
                                        kotlinx.coroutines.MainCoroutineDispatcher v6_7 = new StringBuilder("callConnected  已配置AI启动延迟 ");
                                        v6_7.append(v8_15);
                                        v6_7.append("ms 但本通不延迟，立即启动 callType=");
                                        v6_7.append(p70.j);
                                        v6_7.append(" hasExt=");
                                        v6_7.append(v3_1);
                                        v6_7.append(" phone=");
                                        v6_7.append(v5_13);
                                        com.yunke.lib_common.util.LogUtil.w("CallingService", v6_7.toString());
                                    }
                                    this.H0();
                                    if (!com.yunke.lib_call.service.CallingService.C0()) {
                                        this.E0();
                                    } else {
                                        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new ya0(this, 0), 2, 0);
                                    }
                                }
                                return;
                            }
                        }
                        com.yunke.lib_common.util.LogUtil.e("CallingService", "callConnected  蓝牙模式但云客AI声卡未连接，不启动AI流程，直接转人工");
                        p70.o(1, "外呼宝未连接");
                        this.b("外呼宝未连接，已转人工");
                        au2.b();
                        return;
                    }
                } else {
                    this.F("当前网络异常", 0, new g70(13), this.getString(com.yunke.lib_common.R$string.retry), new q70(this, 0));
                    au2.b();
                    return;
                }
            } else {
                au2.b();
                u63.a.b(this, "未开通AI外呼，人工通话");
                return;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "callConnected  已转人工，不启动AI流程");
            u63.a.b(this, "接通时已是人工");
            return;
        }
    }

    public void n0(int p1, String p2, boolean p3)
    {
        p2.getClass();
        return;
    }

    public final void o()
    {
        this.d0 = 0;
        com.yunke.lib_common.util.LogUtil.w("CallingService", "callDisconnected() 开始处理挂断");
        this.m0(p70.h);
        this.E.c();
        String v0_7 = this.r0;
        if (v0_7 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_7, 0, 1, 0);
        }
        this.r0 = 0;
        String v0_18 = this.f;
        kotlinx.coroutines.CoroutineScope v10_0 = v0_18.b;
        if (v10_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v10_0, 0, 1, 0);
        }
        v0_18.b = 0;
        v0_18.f = 0;
        v0_18.e = 0;
        v0_18.d = 0;
        v0_18.c = 0;
        this.S0();
        this.u();
        he2.b = 0;
        he2.d = 0;
        String v0_39 = he2.c;
        if (v0_39 != null) {
            if (!v0_39.exists()) {
                String v0_55 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } else {
                v0_39.delete();
            }
            kotlin.Result.box-impl(v0_55);
        }
        he2.c = 0;
        uk1.n = 0;
        u81.k = (u81.k + 1);
        String v0_72 = u81.g;
        if (v0_72 != null) {
            v0_72.interrupt();
        }
        u81.g = 0;
        u81.h = 0;
        u81.i = 0;
        u81.j = 0;
        u81.b = 0;
        u81.c = 0;
        u81.f = 0;
        k55.i = (k55.i + 1);
        String v0_75 = k55.g;
        if (v0_75 != null) {
            v0_75.interrupt();
        }
        k55.g = 0;
        k55.h = 0;
        k55.b = 0;
        k55.c = 0;
        k55.e = 0;
        ot3.d = (ot3.d + 1);
        String v0_79 = ot3.c;
        if (v0_79 != null) {
            v0_79.interrupt();
        }
        ot3.c = 0;
        ot3.a = 0;
        ot3.b = 0;
        com.yunke.lib_common.util.VibrationUtils.INSTANCE.cancel(this);
        tn4.a.b(this);
        g2.q = 1;
        com.yunke.lib_common.util.LogUtil.w("AITaskManage", "[AI队列] markCallReleasing 底层开始释放");
        this.s("callDisconnected");
        String v0_83 = g2.c;
        if (v0_83 != null) {
            int v12_13 = v0_83.getCellphone();
            k80 v13_0 = v0_83.getId();
            int v14_1 = new StringBuilder("[AI队列] onCallDisconnected 清理当前任务 current=");
            v14_1.append(v12_13);
            v14_1.append(" subTaskId=");
            v14_1.append(v13_0);
            com.yunke.lib_common.util.LogUtil.w("AITaskManage", v14_1.toString());
            g2.k = new j1(v0_83.getCellphone(), v0_83.getId(), System.currentTimeMillis());
        }
        g2.d = 0;
        g2.l = 0;
        g2.m = 0;
        g2.c = 0;
        this.B0 = 0;
        this.z0 = 0;
        String v0_3 = this.i;
        if (v0_3 != null) {
            String v2_3 = v0_3.K;
            if (v2_3 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v2_3, 0, 1, 0);
            }
            v0_3.K = 0;
        }
        this.v();
        String v0_4 = this.n0;
        if (v0_4 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_4, 0, 1, 0);
        }
        this.n0 = 0;
        if (a73.c != null) {
            ec4.w("取消：callDisconnected phone=", a73.d, "OutboundBroadcastWatchdog");
        }
        String v0_8 = a73.c;
        if (v0_8 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_8, 0, 1, 0);
        }
        a73.c = 0;
        a73.d = 0;
        this.r("callDisconnected");
        ay.e = 0;
        if (ay.d != null) {
            com.yunke.lib_common.util.LogUtil.w("BridgeCallController", "桥接接通 watchdog 取消：通话结束");
        }
        String v0_11 = ay.d;
        if (v0_11 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_11, 0, 1, 0);
        }
        ay.d = 0;
        com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
        com.yunke.lib_call.remote.RemoteSessionManager.j();
        b30.b();
        String v0_13 = b30.f;
        if (v0_13 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_13, 0, 1, 0);
        }
        b30.f = 0;
        String v0_14 = b30.d;
        String v2_7 = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
        if (v0_14 != null) {
            b30.d = 0;
            kotlinx.coroutines.BuildersKt.launch$default(b30.b, 0, 0, new y20(v0_14, v2_7, 0), 3, 0);
        } else {
            if (b30.c.get()) {
                if (v2_7.length() != 0) {
                }
            }
        }
        String v0_15 = p70.o;
        if (v0_15 == null) {
            String v0_17 = 1;
        } else {
            if (v0_15.length() != 0) {
                v0_17 = 0;
            }
        }
        if (v0_17 != null) {
            String v17_1 = "";
            String v20 = "callDisconnected";
            org.json.JSONObject v19 = "callDisconnected() 异常: ";
            String v22_0 = "CallingService";
        } else {
            String v0_19 = p70.o;
            if (v0_19 == null) {
                v0_19 = "";
            }
            String v2_8 = this.i;
            if (v2_8 == null) {
                String v2_11 = "";
            } else {
                String v2_9 = v2_8.E;
                if (v2_9 == null) {
                    String v2_10 = "";
                } else {
                    v2_10 = v2_9.toString();
                    if (v2_10 == null) {
                    }
                }
                v2_11 = kotlin.text.StringsKt.P(v2_10, "&;", "\n");
                if (v2_11 == null) {
                }
            }
            int v14_3 = p70.m;
            int v16_1 = 0;
            kotlinx.coroutines.CoroutineScope v10_1 = p70.n;
            if (v14_3 > 0) {
                if (v10_1 >= v14_3) {
                    v16_1 = (v10_1 - v14_3);
                }
            }
            int v8_1 = v16_1;
            int v6_0 = p70.f();
            v17_1 = "";
            int v3_1 = com.yunke.lib_call.remote.RemoteSessionManager.g;
            if (v3_1 == 0) {
                v20 = "callDisconnected";
                v19 = "callDisconnected() 异常: ";
                v22_0 = "CallingService";
            } else {
                v19 = "callDisconnected() 异常: ";
                xb0 v5_1 = new org.json.JSONObject();
                v20 = "callDisconnected";
                v22_0 = "CallingService";
                v5_1.put("type", com.yunke.lib_call.remote.ResponseType.TASK_SUMMARY.getValue());
                v5_1.put("taskId", v0_19);
                if (v6_0 != 0) {
                    v5_1.put("phone", v6_0);
                }
                v5_1.put("callStartTime", p70.l);
                v5_1.put("connectedTime", v14_3);
                v5_1.put("endTime", v10_1);
                v5_1.put("callDurationMs", v8_1);
                v5_1.put("dialogText", v2_11);
                v5_1.put("timestamp", System.currentTimeMillis());
                String v0_27 = v5_1.toString();
                v0_27.getClass();
                String v2_12 = v3_1.b;
                v2_12.getClass();
                int v4_3 = new StringBuilder("yunke/remote/");
                v4_3.append(v2_12);
                v4_3.append("/status");
                String v2_14 = v4_3.toString();
                String v0_28 = v0_27.getBytes(kotlin.text.Charsets.UTF_8);
                v0_28.getClass();
                v3_1.g(v2_14, v0_28);
            }
            com.yunke.lib_call.remote.RemoteSessionManager.b();
        }
        String v0_29 = p70.m();
        this.q0 = v0_29;
        if (v0_29 == null) {
            String v9_1 = v22_0;
        } else {
            String v0_30 = this.i;
            if (v0_30 == null) {
                int v6_2 = v17_1;
            } else {
                String v0_31 = v0_30.E;
                if (v0_31 == null) {
                    String v0_32 = "";
                } else {
                    v0_32 = v0_31.toString();
                    if (v0_32 == null) {
                    }
                }
                String v0_33 = kotlin.text.StringsKt.P(v0_32, "&;", "\n");
                if (v0_33 != null) {
                    v6_2 = v0_33;
                }
            }
            v9_1 = v22_0;
            com.yunke.lib_common.util.LogUtil.i(v9_1, "自定义任务通话结束，开始分析结果");
            String v0_36 = new zq(27);
            kotlinx.coroutines.CoroutineScope v10_3 = js0.d;
            kotlinx.coroutines.MainCoroutineDispatcher v11_1 = ((cs0) v10_3.getValue());
            com.yunke.lib_common.util.LogUtil.i("CustomTaskManager", "开始分析通话结果");
            js0.b.setValue(ks0.f);
            v10_3.setValue(cs0.a(((cs0) v10_3.getValue()), 0, 0, 0, v6_2, 0, 23));
            js0.h = v0_36;
            kotlinx.coroutines.BuildersKt.launch$default(js0.a, 0, 0, new hs0(v6_2, v11_1, 0), 3, 0);
            p70.s = 0;
            p70.t = 0;
            com.yunke.lib_common.util.LogUtil.i("CallingDataManage", "清除自定义任务信息");
        }
        y35.w0(this);
        try {
            this.F = 0;
            this.t();
            String v0_41 = this.C0;
        } catch (String v0_69) {
            g2.Q();
            throw v0_69;
        }
        if (v0_41 == null) {
            int v3_6 = 0;
        } else {
            v3_6 = 0;
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_41, 0, 1, 0);
        }
        this.C0 = v3_6;
        this.F0 = 0;
        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new k80(this, v3_6), 2, 0);
        this.l.clear();
        String v0_43 = this.i;
        if (v0_43 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(v0_43.w, 0, 0, new xb0(v0_43, 0), 3, 0);
        }
        if (!com.yunke.lib_call.service.CallingService.Y()) {
            this.T0();
        } else {
            if (!vm.l()) {
                String v0_48 = tm2.F(p70.j.getType());
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_48, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_48, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode())) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_48, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_48, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode())) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_48, com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode())) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_48, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_48, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_48, com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                                                String v0_52 = this.x;
                                                if (v0_52 == null) {
                                                    this.t0 = 0;
                                                    this.x = 0;
                                                    this.s0 = 0;
                                                    if (this.H0) {
                                                        this.H0 = 0;
                                                        pq.o.l(this).i(new t70(3));
                                                    } else {
                                                    }
                                                    u63.a.c(this, "通话结束兜底", 0);
                                                    Object v1 = yr4.c;
                                                    try {
                                                        String v0_63 = yr4.d(v20, 0);
                                                    } catch (String v0_64) {
                                                        throw v0_64;
                                                    }
                                                    if (v0_63 == null) {
                                                        v0_63 = 0;
                                                    } else {
                                                        yr4.o = v0_63;
                                                    }
                                                    if (v0_63 != null) {
                                                        yr4.e(v0_63);
                                                    } else {
                                                    }
                                                    j35.g();
                                                    zz4.u = 0;
                                                    zz4.v = 0;
                                                    zz4.w = 0;
                                                    zz4.x = 0;
                                                    q55.c(0);
                                                    com.yunke.lib_common.util.LogUtil.w(v9_1, "callDisconnected() 处理完成");
                                                    g2.Q();
                                                    return;
                                                } else {
                                                    v0_52.a();
                                                }
                                            } else {
                                                com.yunke.lib_common.util.LogUtil.w(v9_1, "百融挂断：回收预连接（未在 recording）");
                                                vm.p(p70.B, 0, 4);
                                            }
                                        } else {
                                            di4.p();
                                        }
                                    } else {
                                        g53.n();
                                    }
                                } else {
                                    l45.g();
                                }
                            } else {
                            }
                        }
                        q55.d();
                    } else {
                    }
                }
                h71.c();
            } else {
                com.yunke.lib_common.util.LogUtil.w(v9_1, "百融呼叫结束");
                vm.p(p70.B, 0, 4);
            }
        }
    }

    public void o0(String p1)
    {
        return;
    }

    public final android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public final void onChatMessage(String p18, int p19, boolean p20, String p21)
    {
        int v5_1;
        p18.getClass();
        Object v6 = 0;
        if ((!zz4.v) && (!zz4.w)) {
            v5_1 = 0;
        } else {
            v5_1 = 1;
        }
        this.F0 = 0;
        boolean v8_5 = if0.a;
        if (p19 != v8_5.a()) {
            int v5_18 = if0.b;
            if (p19 == v5_18.a()) {
                if (!p20) {
                    kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new n90(p18, p21, 0), 2, 0);
                } else {
                    com.yunke.lib_call.service.CallingService.w0();
                    com.yunke.lib_common.util.LogUtil.w("CallingService", "用户提问：   text=".concat(p18));
                    this.J(new k70(p18, p21, v5_18));
                    if (i61.i(p18)) {
                        p70.C = 1;
                        kotlin.Unit v4_32 = this.i;
                        if (v4_32 != null) {
                            int v5_30;
                            int v5_29 = p70.j(p70.h);
                            if (v5_29 == 0) {
                                v5_30 = 0;
                            } else {
                                v5_30 = v5_29.getId();
                            }
                            ec4.w("识别到是AI机器人，上报挂断 taskSubId=", v5_30, "CallingViewModel");
                            if (v5_30 != 0) {
                                kotlinx.coroutines.BuildersKt.launch$default(v4_32.w, kotlinx.coroutines.Dispatchers.getIO(), 0, new jc0(v5_30, 0), 2, 0);
                            }
                        }
                        kotlin.Unit v4_33 = System.currentTimeMillis();
                        boolean v8_27 = new StringBuilder("触发了后端配置的关键字，挂断电话   当前时间=");
                        v8_27.append(v4_33);
                        this.D(v8_27.toString());
                    }
                }
            }
        } else {
            if (!p20) {
                kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new m90(p18, p21, 0), 2, 0);
                if (v5_1 == 0) {
                    this.v();
                }
            } else {
                com.yunke.lib_common.util.LogUtil.w("CallingService", "AI回复：   text=".concat(p18));
                this.J(new k70(p18, p21, v8_5));
                if ((!g91.d()) && (p18.length() != 0)) {
                    kotlin.Unit v4_2 = k4.c;
                    boolean v8_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v4_2));
                    boolean v9_1 = v4_2.size();
                    String v10_0 = 0;
                    while (v10_0 < v9_1) {
                        String v11_0 = v4_2.get(v10_0);
                        v10_0++;
                        String v11_1 = ((String) v11_0);
                        if (!kotlin.text.StringsKt.q(p18, v11_1)) {
                            v8_1.add(kotlin.Unit.INSTANCE);
                        } else {
                            ec4.o("检测到大模型说了", v11_1, "，挂断电话", "ARtcManage");
                            if (!this.z0) {
                                zz4.u = 1;
                                q55.c(1);
                                di4.r.a = 1;
                            } else {
                                com.yunke.lib_common.util.LogUtil.w("CallingService", "退出意图可回退期间，AI告别关键词不设isHangUp，保持上行真实音频");
                            }
                            boolean v8_4 = (((long) this.z0(p18)) * 1000);
                            if (!com.yunke.lib_call.service.CallingService.B0()) {
                                String v10_2 = System.currentTimeMillis();
                                int v5_9 = ec4.g(v8_4, "检测到AI告别关键词，延迟挂断电话 text=", p18, "  time=");
                                v5_9.append("   当前时间=");
                                v5_9.append(v10_2);
                                com.yunke.lib_common.util.LogUtil.w("CallingService", v5_9.toString());
                                this.z(v8_4, "AI告别关键词");
                            } else {
                                String v10_3 = System.currentTimeMillis();
                                int v5_12 = ec4.g(v8_4, "检测到AI告别关键词，等待音频播放完成后挂断 text=", p18, "  兜底超时=");
                                v5_12.append("ms   当前时间=");
                                v5_12.append(v10_3);
                                com.yunke.lib_common.util.LogUtil.w("CallingService", v5_12.toString());
                                this.A("AI告别关键词", v8_4, 0);
                            }
                            this.A0 = 1;
                            if (p20) {
                                com.yunke.lib_call.service.CallingService.w0();
                            }
                            if (!kotlin.text.StringsKt.isBlank(p18)) {
                                kotlin.Unit v4_12 = this.getString(com.yunke.lib_common.R$string.data_matching);
                                v4_12.getClass();
                                int v5_17 = this.getString(com.yunke.lib_common.R$string.knowledge_base_querying_please_wait);
                                v5_17.getClass();
                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(p18, v4_12)) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p18, v5_17)) && (!kotlin.text.StringsKt.Y(p18, "[知识库命中]")))) {
                                    if (p19 == if0.a.a()) {
                                        v6 = 1;
                                    }
                                    boolean v8_6;
                                    kotlin.Unit v4_19 = System.currentTimeMillis();
                                    if (v6 == null) {
                                        v8_6 = this.R;
                                    } else {
                                        v8_6 = this.Q;
                                    }
                                    String v10_5;
                                    if (v6 == null) {
                                        v10_5 = this.T;
                                    } else {
                                        v10_5 = this.S;
                                    }
                                    if ((p20) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p18, v10_5)) && (((v4_19 - v8_6) >= this.U) || ((p18.length() - v10_5.length()) >= 3)))) {
                                        if (v6 == null) {
                                            this.R = v4_19;
                                            this.T = p18;
                                        } else {
                                            this.Q = v4_19;
                                            this.S = p18;
                                        }
                                        kotlin.Unit v4_20;
                                        if (v6 == null) {
                                            v4_20 = "user";
                                        } else {
                                            v4_20 = "ai";
                                        }
                                        com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
                                        if (!kotlin.text.StringsKt.isBlank(p18)) {
                                            int v5_21 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                            if ((v5_21 != 0) && (v5_21.f() == 1)) {
                                                int v7_0 = com.yunke.lib_call.remote.RemoteSessionManager.m.incrementAndGet();
                                                int v5_24 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                                if (v5_24 != 0) {
                                                    boolean v9_6 = new org.json.JSONObject();
                                                    v9_6.put("type", com.yunke.lib_call.remote.ResponseType.DIALOG.getValue());
                                                    v9_6.put("role", v4_20);
                                                    v9_6.put("text", p18);
                                                    v9_6.put("isFinal", p20);
                                                    v9_6.put("seq", v7_0);
                                                    v9_6.put("timestamp", System.currentTimeMillis());
                                                    kotlin.Unit v4_25 = v9_6.toString();
                                                    v4_25.getClass();
                                                    int v7_2 = v5_24.b;
                                                    v7_2.getClass();
                                                    boolean v8_14 = new StringBuilder("yunke/remote/");
                                                    v8_14.append(v7_2);
                                                    v8_14.append("/status");
                                                    int v7_4 = v8_14.toString();
                                                    kotlin.Unit v4_26 = v4_25.getBytes(kotlin.text.Charsets.UTF_8);
                                                    v4_26.getClass();
                                                    v5_24.g(v7_4, v4_26);
                                                }
                                            }
                                        }
                                        kotlin.Unit v4_28 = kotlin.text.StringsKt.trim(p18).toString();
                                        if (v4_28.length() != 0) {
                                            int v5_26;
                                            if (v6 == null) {
                                                v5_26 = "customer";
                                            } else {
                                                v5_26 = "ai";
                                            }
                                            int v7_5 = d30.b;
                                            boolean v8_17 = ((c30) v7_5.lastOrNull());
                                            if ((v8_17) && (kotlin.jvm.internal.Intrinsics.areEqual(v8_17.a, v5_26))) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_28, v8_17.b)) {
                                                    if (!kotlin.text.StringsKt.Y(v4_28, v8_17.b)) {
                                                        v7_5.addLast(new c30(v5_26, v4_28, System.currentTimeMillis()));
                                                        while(true) {
                                                            kotlin.Unit v4_29 = d30.b;
                                                            if (v4_29.size() <= 30) {
                                                                break;
                                                            }
                                                            v4_29.removeFirst();
                                                        }
                                                        this.n0(p19, p18, p20);
                                                        return;
                                                    } else {
                                                    }
                                                }
                                                v7_5.removeLast();
                                            }
                                        }
                                    }
                                }
                            }
                            this.n0(p19, p18, p20);
                            return;
                        }
                    }
                }
                if ((v5_1 == 0) && ((this.A0) && (this.p0 != null))) {
                    com.yunke.lib_common.util.LogUtil.w("CallingService", "AI终态非告别回复，取消上一轮告别关键词挂断 text=".concat(p18));
                    this.v();
                }
            }
        }
    }

    public void onCreate()
    {
        super.onCreate();
        this.p = this;
        com.yunke.lib_common.util.LogUtil.w("CallingService", "CallingService  通话服务启动  onCreate() ");
        com.yunke.lib_common.log.ProcessExitRecorder.INSTANCE.updateScene("CallingService.onCreate");
        tp.b = this.getApplicationContext();
        if (!tp.c) {
            tp.c = 1;
            String v0_18 = tp.a;
            int v3_0 = tp.j;
            v0_18.removeCallbacks(v3_0);
            v0_18.postDelayed(v3_0, 30000);
        }
        if (this.A == null) {
            this.A = kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getIO(), 0, new xa0(this, 0), 2, 0);
        }
        String v0_75;
        this.i0();
        r22.U(this);
        String v0_63 = this.getSystemService("telecom");
        v0_63.getClass();
        this.b = ((android.telecom.TelecomManager) v0_63);
        String v0_66 = new kc0();
        this.i = v0_66;
        v0_66.D = this;
        kotlinx.coroutines.BuildersKt.launch$default(v0_66.w, 0, 0, new ic0(this, 0), 3, 0);
        this.y = new i8(this, this.c, this.m, new qh(this, 4));
        String v0_71 = new si();
        this.g = v0_71;
        v0_71.a = this;
        this.o = new lt2();
        String v0_74 = this.i;
        if (v0_74 == null) {
            v0_75 = 0;
        } else {
            v0_75 = v0_74.g;
        }
        String v0_77;
        this.d0(v0_75, new s70(this, 1));
        String v0_76 = this.i;
        if (v0_76 == null) {
            v0_77 = 0;
        } else {
            v0_77 = v0_76.a;
        }
        String v0_79;
        this.d0(v0_77, new s70(this, 9));
        String v0_78 = this.i;
        if (v0_78 == null) {
            v0_79 = 0;
        } else {
            v0_79 = v0_78.b;
        }
        String v0_81;
        this.d0(v0_79, new s70(this, 16));
        String v0_80 = this.i;
        if (v0_80 == null) {
            v0_81 = 0;
        } else {
            v0_81 = v0_80.d;
        }
        String v0_2;
        this.d0(v0_81, new s70(this, 17));
        String v0_1 = this.i;
        if (v0_1 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v0_1.e;
        }
        String v0_4;
        this.d0(v0_2, new s70(this, 18));
        String v0_3 = this.i;
        if (v0_3 == null) {
            v0_4 = 0;
        } else {
            v0_4 = v0_3.c;
        }
        String v0_6;
        this.d0(v0_4, new s70(this, 19));
        String v0_5 = this.i;
        if (v0_5 == null) {
            v0_6 = 0;
        } else {
            v0_6 = v0_5.h;
        }
        String v0_9;
        this.d0(v0_6, new s70(this, 20));
        String v0_8 = this.i;
        if (v0_8 == null) {
            v0_9 = 0;
        } else {
            v0_9 = v0_8.f;
        }
        String v0_11;
        this.d0(v0_9, new s70(this, 21));
        String v0_10 = this.i;
        if (v0_10 == null) {
            v0_11 = 0;
        } else {
            v0_11 = v0_10.i;
        }
        String v0_13;
        this.d0(v0_11, new s70(this, 22));
        String v0_12 = this.i;
        if (v0_12 == null) {
            v0_13 = 0;
        } else {
            v0_13 = v0_12.j;
        }
        String v0_15;
        this.d0(v0_13, new t70(2));
        String v0_14 = this.i;
        if (v0_14 == null) {
            v0_15 = 0;
        } else {
            v0_15 = v0_14.k;
        }
        String v0_17;
        this.d0(v0_15, new zq(28));
        String v0_16 = this.i;
        if (v0_16 == null) {
            v0_17 = 0;
        } else {
            v0_17 = v0_16.l;
        }
        String v0_20;
        this.d0(v0_17, new s70(this, 2));
        String v0_19 = this.i;
        if (v0_19 == null) {
            v0_20 = 0;
        } else {
            v0_20 = v0_19.m;
        }
        String v0_22;
        this.d0(v0_20, new s70(this, 3));
        String v0_21 = this.i;
        if (v0_21 == null) {
            v0_22 = 0;
        } else {
            v0_22 = v0_21.p;
        }
        String v0_24;
        this.d0(v0_22, new s70(this, 4));
        String v0_23 = this.i;
        if (v0_23 == null) {
            v0_24 = 0;
        } else {
            v0_24 = v0_23.q;
        }
        String v0_26;
        this.d0(v0_24, new s70(this, 5));
        String v0_25 = this.i;
        if (v0_25 == null) {
            v0_26 = 0;
        } else {
            v0_26 = v0_25.n;
        }
        String v0_28;
        this.d0(v0_26, new s70(this, 6));
        String v0_27 = this.i;
        if (v0_27 == null) {
            v0_28 = 0;
        } else {
            v0_28 = v0_27.o;
        }
        String v0_31;
        this.d0(v0_28, new s70(this, 7));
        String v0_30 = this.i;
        if (v0_30 == null) {
            v0_31 = 0;
        } else {
            v0_31 = v0_30.r;
        }
        String v0_34;
        this.d0(v0_31, new s70(this, 8));
        String v0_33 = this.i;
        if (v0_33 == null) {
            v0_34 = 0;
        } else {
            v0_34 = v0_33.L;
        }
        String v0_36;
        this.d0(v0_34, new zq(29));
        String v0_35 = this.i;
        if (v0_35 == null) {
            v0_36 = 0;
        } else {
            v0_36 = v0_35.M;
        }
        String v0_38;
        this.d0(v0_36, new t70(0));
        String v0_37 = this.i;
        if (v0_37 == null) {
            v0_38 = 0;
        } else {
            v0_38 = v0_37.N;
        }
        this.d0(v0_38, new t70(1));
        String v0_39 = this.i;
        if (v0_39 != null) {
            v0_39.u = new s70(this, 10);
        }
        String v0_40 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
        this.d0(v0_40.with("event_sip_mode_changed"), new s70(this, 11));
        this.d0(v0_40.with("event_sip_account_changed"), new s70(this, 12));
        this.d0(v0_40.with("event_device_mode_changed"), new s70(this, 13));
        String v0_42 = this.i;
        if (v0_42 != null) {
            String v0_43 = v0_42.s;
            if (v0_43 != null) {
                this.d0(v0_43, new s70(this, 14));
            }
        }
        String v0_44 = this.i;
        if (v0_44 != null) {
            String v0_45 = v0_44.t;
            if (v0_45 != null) {
                this.d0(v0_45, new s70(this, 15));
            }
        }
        String v0_46 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if (!v0_46.isTutuMode()) {
            this.P();
            this.Q();
        } else {
            kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getIO(), 0, new p90(this, 0), 2, 0);
        }
        hu4.a.c(this);
        com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
        com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", "RemoteSessionManager 初始化");
        com.yunke.lib_call.remote.RemoteSessionManager.i = new s70(this, 0);
        vu3.m = new g70(1);
        vu3.n = new g70(2);
        com.yunke.lib_call.remote.RemoteSessionManager.n();
        if (v0_46.isPublicDomain()) {
            v0_46.setOnLoggedIn(new g70(3));
            v0_46.setOnLoggedOut(new g70(4));
            y65.e = this.getApplicationContext();
            if (v0_46.isLogin()) {
                y65.c();
            }
        } else {
            com.yunke.lib_common.util.LogUtil.i("CallingService", "私部环境，不启动 YunkePushMqttClient，暂用 RemoteMqttManager");
        }
        com.yunke.lib_common.util.LogUtil.i("CallingService", "远程接管模块初始化完成");
        this.O();
        this.T();
        com.yunke.lib_common.util.LogUtil.w("CallingService", com.yunke.lib_common.util.AppUtil.getDeviceInfo());
        this.B();
        String v0_52 = this.e0;
        if (v0_52 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_52, 0, 1, 0);
        }
        this.e0 = kotlinx.coroutines.flow.FlowKt.launchIn(kotlinx.coroutines.flow.FlowKt.onEach(yi.d, new l90(this, 0)), this.c);
        String v0_56 = this.c;
        de v1_4 = this.V;
        v0_56.getClass();
        v1_4.getClass();
        ay.c = v0_56;
        ay.b = v1_4;
        String v0_57 = this.c;
        de v1_6 = new de(this, 3);
        v0_57.getClass();
        a73.b = v0_57;
        a73.a = v1_6;
        kotlinx.coroutines.CoroutineScope v7_2 = this.c;
        v7_2.getClass();
        String v0_58 = e32.a;
        if (v0_58 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_58, 0, 1, 0);
        }
        e32.a = kotlinx.coroutines.BuildersKt.launch$default(v7_2, 0, 0, new d32(2, 0), 3, 0);
        r94.a.b(this);
        p94.d(this);
        m94.c(this, "服务启动");
        return;
    }

    public void onDestroy()
    {
        java.util.concurrent.TimeUnit v3 = java.util.concurrent.TimeUnit.SECONDS;
        com.yunke.lib_common.util.LogUtil.w("CallingService", " CallingService 通话服务挂了  onDestroy()  ");
        this.L = 1;
        tp.c = 0;
        tp.a.removeCallbacks(tp.j);
        kotlinx.coroutines.channels.Channel v0_4 = this.y;
        if (v0_4 != null) {
            v0_4.h();
        }
        if (ay.d != null) {
            com.yunke.lib_common.util.LogUtil.w("BridgeCallController", "桥接接通 watchdog 取消：detach");
        }
        kotlinx.coroutines.channels.Channel v0_19 = ay.d;
        if (v0_19 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_19, 0, 1, 0);
        }
        ay.d = 0;
        ay.e = 0;
        ay.b = 0;
        ay.c = 0;
        if (a73.c != null) {
            ec4.w("取消：detach phone=", a73.d, "OutboundBroadcastWatchdog");
        }
        kotlinx.coroutines.channels.Channel v0_50 = a73.c;
        if (v0_50 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_50, 0, 1, 0);
        }
        a73.c = 0;
        a73.d = 0;
        a73.b = 0;
        a73.a = 0;
        kotlinx.coroutines.channels.Channel v0_71 = this.M;
        if (!v0_71.isEmpty()) {
            int v8_10 = kotlin.collections.CollectionsKt.toList(v0_71);
            v0_71.clear();
            int v8_12 = ((Iterable) v8_10).iterator();
            while (v8_12.hasNext()) {
                try {
                    Object vtmp8 = ((kotlin.jvm.functions.Function0) v8_12.next()).invoke();
                    kotlinx.coroutines.channels.Channel v0_76 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (kotlinx.coroutines.channels.Channel v0_77) {
                    v0_76 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_77));
                }
                kotlinx.coroutines.channels.Channel v0_79 = kotlin.Result.exceptionOrNull-impl(v0_76);
                if (v0_79 != null) {
                    ec4.w("removeObserver failed: ", v0_79.getMessage(), "CallingService");
                }
            }
        }
        this.B();
        this.C();
        this.s("service onDestroy");
        kotlinx.coroutines.channels.Channel v0_82 = this.e0;
        if (v0_82 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_82, 0, 1, 0);
        }
        this.e0 = 0;
        kotlinx.coroutines.channels.Channel v0_83 = this.y;
        if (v0_83 != null) {
            v0_83.h();
        }
        kotlinx.coroutines.CoroutineScopeKt.cancel$default(this.c, 0, 1, 0);
        this.V0();
        com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
        com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", "停止远程接管服务");
        kotlinx.coroutines.channels.Channel v0_88 = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
        if ((v0_88 != null) && (v0_88.length() != 0)) {
            if ((vu3.b == qu3.a) || (vu3.b == qu3.c)) {
                if ((vu3.f.isShutdown()) || (vu3.f.isTerminated())) {
                    com.yunke.lib_common.util.LogUtil.w("RemoteStatusReporter", "executor 已关闭，跳过下线通知");
                } else {
                    vu3.f.execute(new h51(v0_88, 6));
                }
            }
            if ((vu3.b == qu3.b) || (vu3.b == qu3.c)) {
                kotlinx.coroutines.BuildersKt.launch$default(vu3.c, 0, 0, new uu3(2, 0), 3, 0);
            }
        }
        vu3.h = 0;
        kotlinx.coroutines.channels.Channel v0_7 = vu3.g;
        if (v0_7 != null) {
            vu3.e.removeCallbacks(v0_7);
        }
        vu3.g = 0;
        com.yunke.lib_common.util.LogUtil.i("RemoteStatusReporter", "停止心跳上报");
        com.yunke.lib_call.remote.RemoteSessionManager.q = 0;
        kotlinx.coroutines.channels.Channel v0_9 = com.yunke.lib_call.remote.RemoteSessionManager.r;
        if (v0_9 != null) {
            v0_9.e();
        }
        com.yunke.lib_call.remote.RemoteSessionManager.r = 0;
        kotlinx.coroutines.channels.Channel v0_11 = com.yunke.lib_call.remote.RemoteSessionManager.s;
        if (v0_11 != null) {
            v0_11.e();
        }
        int v16;
        com.yunke.lib_call.remote.RemoteSessionManager.s = 0;
        com.yunke.lib_call.remote.RemoteSessionManager.t = 0;
        com.yunke.lib_call.remote.RemoteSessionManager.u = 0;
        int v8_4 = com.yunke.lib_call.remote.RemoteSessionManager.g;
        if (v8_4 == 0) {
            v16 = 0;
        } else {
            int v12_2 = v8_4.f;
            q90 v13_2 = v8_4.g;
            int v14_1 = v8_4.e;
            int v15_1 = v8_4.d;
            com.yunke.lib_common.util.LogUtil.i("RemoteMqttManager", "断开 MQTT 连接: 资源释放");
            v8_4.q();
            try {
                kotlinx.coroutines.CoroutineScope v10_11 = v8_4.c;
            } catch (kotlinx.coroutines.channels.Channel v0_15) {
                kotlinx.coroutines.channels.Channel v0_16 = v0_15.getMessage();
                kotlinx.coroutines.CoroutineScope v10_14 = new StringBuilder("断开连接异常: ");
                v10_14.append(v0_16);
                com.yunke.lib_common.util.LogUtil.e("RemoteMqttManager", v10_14.toString());
                v15_1.set(0);
                v14_1.set(0);
                v13_2.set(0);
                v12_2.set(0);
                v8_4.h = 0;
                v8_4.c();
                v8_4.s = 0;
                v8_4.t = 0;
                v8_4.u = 0;
                v8_4.w = 0;
                try {
                    v8_4.v.shutdownNow();
                } catch (kotlinx.coroutines.channels.Channel v0_21) {
                    ec4.n("关闭音频线程池异常: ", v0_21.getMessage(), "RemoteMqttManager");
                }
                v16 = 0;
            } catch (kotlinx.coroutines.channels.Channel v0_18) {
                v15_1.set(0);
                v14_1.set(0);
                v13_2.set(0);
                v12_2.set(0);
                v8_4.h = 0;
                v8_4.c();
                throw v0_18;
            }
            if ((v10_11 == null) || (v10_11.isConnected() != 1)) {
            } else {
                v8_4.l("资源释放");
                kotlinx.coroutines.channels.Channel v0_14 = v8_4.c;
                if (v0_14 == null) {
                } else {
                    v0_14.disconnect();
                }
            }
        }
        com.yunke.lib_call.remote.RemoteSessionManager.g = v16;
        com.yunke.lib_call.remote.RemoteSessionManager.j = v16;
        com.yunke.lib_call.remote.RemoteSessionManager.k = -1;
        com.yunke.lib_call.remote.RemoteSessionManager.l = 0;
        com.yunke.lib_call.remote.RemoteSessionManager.n.set(0);
        com.yunke.lib_call.remote.RemoteSessionManager.b();
        com.yunke.lib_call.remote.RemoteSessionManager.b.setValue(com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Idle.a);
        vu3.h = 0;
        kotlinx.coroutines.channels.Channel v0_26 = vu3.g;
        if (v0_26 != null) {
            vu3.e.removeCallbacks(v0_26);
        }
        vu3.g = 0;
        com.yunke.lib_common.util.LogUtil.i("RemoteStatusReporter", "停止心跳上报");
        vu3.m = 0;
        vu3.n = 0;
        vu3.f.shutdownNow();
        kotlinx.coroutines.channels.Channel v0_29 = com.yunke.lib_call.remote.RemoteSessionManager.p;
        if (v0_29 != null) {
            v0_29.e();
        }
        com.yunke.lib_call.remote.RemoteSessionManager.p = 0;
        com.yunke.lib_call.remote.RemoteSessionManager.i = 0;
        kotlinx.coroutines.channels.Channel v0_30 = this.X;
        if (v0_30 != null) {
            v0_30.b();
        }
        this.X = 0;
        this.Y = 0;
        o34.c = 0;
        uk1.A = 0;
        uk1.B = 0;
        uk1.C = "";
        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new q90(2, 0), 2, 0);
        kotlinx.coroutines.channels.Channel v0_32 = this.C;
        if (v0_32 != null) {
            v0_32.d();
        }
        this.C = 0;
        kotlinx.coroutines.channels.Channel v0_33 = this.i;
        if (v0_33 != null) {
            g4 v7_8 = v0_33.K;
            if (v7_8 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v7_8, 0, 1, 0);
            }
            v0_33.K = 0;
            v0_33.u = 0;
            v0_33.E = 0;
            v0_33.B.clear();
            com.yunke.lib_common.util.LogUtil.w("CallingViewModel", "下一个电话开始了，清空聊天内容");
            kotlinx.coroutines.CoroutineScopeKt.cancel$default(v0_33.w, 0, 1, 0);
        }
        kotlinx.coroutines.channels.Channel v0_36 = this.g;
        if (v0_36 != null) {
            v0_36.k = 1;
            if (!v0_36.k) {
                v0_36.i.incrementAndGet();
                v0_36.e = 0;
                v0_36.h.clear();
                v0_36.f = 0;
                v0_36.g = 0;
                v0_36.c();
            }
            v0_36.j.execute(new g4(v0_36, 7));
            v0_36.a = 0;
            try {
                v0_36.j.shutdown();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (kotlinx.coroutines.channels.Channel v0_40) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_40));
            }
        }
        this.g = 0;
        kotlinx.coroutines.channels.Channel v0_42 = this.h;
        if (v0_42 != null) {
            v0_42.f();
        }
        this.h = 0;
        this.o = 0;
        try {
            this.n.shutdown();
        } catch (InterruptedException) {
            this.n.shutdownNow();
            Thread.currentThread().interrupt();
            try {
                j35.a.shutdown();
            } catch (InterruptedException) {
                j35.a.shutdownNow();
                Thread.currentThread().interrupt();
                kotlinx.coroutines.channels.Channel v0_61 = this.A;
                if (v0_61 != null) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_61, 0, 1, 0);
                }
                this.A = 0;
                this.I0.cancel();
                this.I0.getClass();
                this.l.clear();
                try {
                    j70.g();
                    try {
                        h75.d0();
                        try {
                            kotlinx.coroutines.channels.SendChannel$DefaultImpls.close$default(this.B, 0, 1, 0);
                        } catch (Exception) {
                        }
                        super.onDestroy();
                        return;
                    } catch (kotlinx.coroutines.channels.Channel v0_67) {
                        ec4.w("释放通话监听管理器异常: ", v0_67.getMessage(), "CallingService");
                    }
                } catch (kotlinx.coroutines.channels.Channel v0_65) {
                    ec4.w("强制清理窗口异常: ", v0_65.getMessage(), "CallingService");
                }
            }
            if (j35.a.awaitTermination(5, v3)) {
            } else {
                j35.a.shutdownNow();
                if (j35.a.awaitTermination(5, v3)) {
                } else {
                    com.yunke.lib_common.util.LogUtil.w("WriteAudioFileManage", "ExecutorService did not terminate");
                }
            }
        }
        if (this.n.awaitTermination(5, v3)) {
        } else {
            this.n.shutdownNow();
            if (this.n.awaitTermination(5, v3)) {
            } else {
                com.yunke.lib_common.util.LogUtil.w("CallingService", "ExecutorService did not terminate");
            }
        }
    }

    public final void onPlayProgress(byte[] p20)
    {
        String v17;
        byte[] v2_24;
        String v0_0 = p20;
        p20.getClass();
        if (!tm2.g0()) {
            byte[] v2_34 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            if (!v2_34.isTutuMode()) {
                String v7_1 = this.C;
                if ((v7_1 == null) || ((v7_1.b instanceof com.yunke.lib_call.earphone.EarphoneAudioManage) != 1)) {
                    if (!v2_34.isBleOutbotAudioMode()) {
                        v17 = 1000;
                        v2_24 = p70.l();
                        if (v2_24 != null) {
                            if ((p20.length % 2) != 0) {
                                ku3 v3_24 = (this.y0 + 1);
                                this.y0 = v3_24;
                                String v7_14 = p20.length;
                                java.util.concurrent.atomic.AtomicInteger v8_0 = new StringBuilder("PCM 非 16bit 对齐(第 ");
                                v8_0.append(v3_24);
                                v8_0.append(" 次): 收到 ");
                                v8_0.append(v7_14);
                                v8_0.append("B，丢弃落单 1 字节以恢复对齐，避免后续样本整体错位");
                                com.yunke.lib_common.util.LogUtil.w("CallingService", v8_0.toString());
                                if (p20.length <= 1) {
                                    v0_0 = 0;
                                } else {
                                    v0_0 = java.util.Arrays.copyOf(p20, (p20.length - 1));
                                }
                            }
                            if ((v0_0 != null) && (this.N)) {
                                this.B.trySend-JP2dKIU(v0_0);
                                com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
                                if ((com.yunke.lib_call.remote.RemoteSessionManager.q) && (com.yunke.lib_call.remote.RemoteSessionManager.q)) {
                                    byte[] v2_13 = tm2.F(p70.j.getType());
                                    String v7_2 = 24000;
                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_13, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_13, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode()))) {
                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_13, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_13, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode()))) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_13, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) {
                                                v7_2 = 16000;
                                            }
                                        } else {
                                            v7_2 = i61.p(p70.j.getType());
                                        }
                                    }
                                    byte[] v2_19;
                                    if (v7_2 != 16000) {
                                        byte[] v2_17 = com.yunke.lib_call.remote.RemoteSessionManager.t;
                                        if ((v2_17 == null) || (com.yunke.lib_call.remote.RemoteSessionManager.u != v7_2)) {
                                            v2_17 = new u42(v7_2);
                                            com.yunke.lib_call.remote.RemoteSessionManager.t = v2_17;
                                            com.yunke.lib_call.remote.RemoteSessionManager.u = v7_2;
                                        }
                                        v2_19 = v2_17.a(v0_0);
                                    } else {
                                        v2_19 = v0_0;
                                    }
                                    if (v2_19.length != 0) {
                                        ku3 v3_16 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                        if (v3_16 != null) {
                                            cu3 v4_1 = v3_16.u;
                                            String v7_5 = v3_16.b;
                                            v7_5.getClass();
                                            java.util.concurrent.atomic.AtomicInteger v8_3 = new StringBuilder("yunke/remote/");
                                            v8_3.append(v7_5);
                                            v8_3.append("/audio/ai_up");
                                            v3_16.k(v2_19, v4_1, v8_3.toString(), v3_16.m);
                                        }
                                    }
                                }
                                this.k0 = (this.k0 + 1);
                                byte[] v2_23 = System.currentTimeMillis();
                                if ((v2_23 - this.l0) > v17) {
                                    String v6_2 = this.k0;
                                    String v0_2 = v0_0.length;
                                    String v7_9 = new StringBuilder("sendAudioData: TTS播放回调 ");
                                    v7_9.append(v6_2);
                                    v7_9.append(" frames, bytes=");
                                    v7_9.append(v0_2);
                                    com.yunke.lib_common.util.LogUtil.i("CallingService", v7_9.toString());
                                    this.k0 = 0;
                                    this.l0 = v2_23;
                                    return;
                                }
                            }
                        }
                        return;
                    } else {
                        java.util.concurrent.atomic.AtomicInteger v8_7;
                        String v10_0 = p70.l;
                        byte[] v2_26 = pq.o.l(this);
                        String v7_11 = v2_26.a.Q();
                        byte[] v2_27 = v2_26.a;
                        boolean v12 = v2_27.M;
                        byte[] v2_28 = v2_27.l0;
                        if ((v10_0 <= 0) || ((v7_11 == null) || ((!v12) || (v2_28 == null)))) {
                            v8_7 = 0;
                        } else {
                            v8_7 = 1;
                        }
                        if (v8_7 != null) {
                            v17 = 1000;
                        } else {
                            long v13 = System.currentTimeMillis();
                            if ((v13 - this.x0) <= 1000) {
                                v17 = 1000;
                            } else {
                                cu3 v4_4 = p20.length;
                                v17 = 1000;
                                String v9_2 = new StringBuilder("onPlayProgress BLE未就绪丢弃: startCallTime=");
                                v9_2.append(v10_0);
                                v9_2.append(", connected=");
                                v9_2.append(v7_11);
                                v9_2.append(", authed=");
                                v9_2.append(v12);
                                v9_2.append(", streamStarted=");
                                v9_2.append(v2_28);
                                v9_2.append(", bytes=");
                                v9_2.append(v4_4);
                                com.yunke.lib_common.util.LogUtil.w("CallingService", v9_2.toString());
                                this.x0 = v13;
                            }
                        }
                        v2_24 = v8_7;
                    }
                } else {
                    if (p70.l <= 0) {
                        v2_24 = 0;
                        v17 = 1000;
                    }
                }
            } else {
                if (p70.l <= 0) {
                }
            }
            v2_24 = 1;
        } else {
            v2_24 = p70.l();
        }
    }

    public final void onReplaceLastAiHistory(java.util.List p7, String p8)
    {
        p7.getClass();
        p8.getClass();
        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new s90(p8, p7, this, 0), 2, 0);
        return;
    }

    public final int onStartCommand(android.content.Intent p33, int p34, int p35)
    {
        boolean v0_55;
        com.yunke.lib_call.service.CallingService v1_0 = this;
        if (p33 == null) {
            v0_55 = 0;
        } else {
            v0_55 = p33.getAction();
        }
        if (v0_55) {
            boolean v3_23 = "";
            switch (v0_55.hashCode()) {
                case -2029200905:
                    if (v0_55.equals("action_refresh_data")) {
                        com.yunke.lib_common.util.LogUtil.i("CallingService", "收到通知，刷新数据");
                        this.M();
                    }
                    break;
                case -2005454117:
                    if (v0_55.equals("action_remote_suspend_ai")) {
                        if (!this.O) {
                            if (com.yunke.lib_call.service.CallingService.W()) {
                                this.O = 1;
                                this.N = 0;
                                vm.r(0);
                                this.f.b();
                                this.E.c();
                                this.S0();
                                this.u();
                                this.r("PC远程接管");
                                p70.o(3, "PC远程接管");
                                this.R0();
                                boolean v0_26 = this.C;
                                if (v0_26) {
                                    int v2_26;
                                    boolean v0_27 = v0_26.b;
                                    if (!(v0_27 instanceof com.yunke.lib_call.manage.PBAudioManage)) {
                                        v2_26 = 0;
                                    } else {
                                        v2_26 = ((com.yunke.lib_call.manage.PBAudioManage) v0_27);
                                    }
                                    if (v2_26 != 0) {
                                        com.yunke.lib_common.util.LogUtil.w("AIAudioManage", "PC接管：暂停 AI 环境音（PhoneBridge）");
                                        v2_26.g(0);
                                    }
                                }
                                y35.A0(this);
                            } else {
                                com.yunke.lib_common.util.LogUtil.w("CallingService", "suspendAiForRemoteTakeover 当前无进行中的通话，无需暂停AI");
                            }
                        } else {
                            com.yunke.lib_common.util.LogUtil.w("CallingService", "suspendAiForRemoteTakeover 已暂停过，忽略重复指令");
                        }
                    }
                    break;
                case -1940350840:
                    if (v0_55.equals("action_put_callrecord")) {
                        String v4_7;
                        int v2_21 = p33.getLongExtra("intent_long", 0);
                        boolean v0_16 = p33.getBooleanExtra("intent_boolean", 1);
                        String v4_5 = new StringBuilder("提交挂机弹屏数据  dbID=");
                        v4_5.append(v2_21);
                        v4_5.append("   是否直接提交  isSubmit=");
                        v4_5.append(v0_16);
                        com.yunke.lib_common.util.LogUtil.w("CallingService", v4_5.toString());
                        if (!v0_16) {
                            v4_7 = 20000;
                        } else {
                            v4_7 = 3000;
                        }
                        boolean v3_20 = v4_7;
                        this.y(new u70(v2_21, v3_20, this), v3_20);
                    }
                    break;
                case -1747797561:
                    if (v0_55.equals("action_is_open_call")) {
                        boolean v0_1 = p33.getBooleanExtra("intent_boolean", 1);
                        this.N = v0_1;
                        vm.r(v0_1);
                        int v2_1 = this.f;
                        if (v0_1) {
                            if (v2_1.f) {
                                v2_1.f = 0;
                                kb0 v11_1 = kotlin.ranges.RangesKt.coerceAtLeast(v2_1.e, 0);
                                v2_1.e = 0;
                                v2_1.d = (System.currentTimeMillis() + v11_1);
                                ec4.l(v11_1, "恢复最大通话时长计时，剩余 ", "ms", "MaxCallDurationLimiter");
                                v2_1.e();
                            }
                        } else {
                            v2_1.b();
                        }
                        if (v0_1) {
                            if (!tm2.b0()) {
                                this.E.b(this);
                            }
                        } else {
                            this.E.c();
                            this.S0();
                            this.u();
                            this.r("转人工");
                            p70.o(3, "人工介入");
                            com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
                            if (!com.yunke.lib_call.remote.RemoteSessionManager.d()) {
                                this.R0();
                            }
                        }
                        com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
                        if (!com.yunke.lib_call.remote.RemoteSessionManager.d()) {
                            int v2_11 = this.C;
                            if (v2_11 != 0) {
                                int v2_12 = v2_11.b;
                                if (v2_12 != 0) {
                                    v2_12.b(this.N);
                                }
                            }
                            if (!v0_1) {
                                y35.z0(this, 0);
                                boolean v3_6 = com.yunke.lib_call.dialer.DialerInCallService.b;
                                if (v3_6) {
                                    com.yunke.lib_common.util.LogUtil.i("DialerInCallService", "设置静音: false");
                                    v3_6.setMuted(0);
                                }
                            }
                            int v5_1;
                            boolean v3_7 = com.yunke.lib_http.account.AccountManage.INSTANCE;
                            if (!v3_7.isBluetoothMode()) {
                                v5_1 = 1;
                                if ((!v0_1) && ((v3_7.isOutbotBtMode()) || (v3_7.isPhoneBridgeMode()))) {
                                    this.A0(1);
                                }
                            } else {
                                v5_1 = 1;
                                this.A0((this.N ^ 1));
                            }
                            if (v0_1) {
                                u63.a.c(this, "切回AI", 0);
                            } else {
                                u63.a.c(this, "转人工接管", v5_1);
                                if (!hy.o) {
                                    boolean v0_9 = com.yunke.lib_call.dialer.DialerInCallService.b;
                                    if (v0_9) {
                                        if (!v0_9.getCalls().isEmpty()) {
                                            int v10_0;
                                            boolean v3 = tm2.a;
                                            if ((!tm2.M()) || (!o2.e())) {
                                                v10_0 = 0;
                                            } else {
                                                v10_0 = 1;
                                            }
                                            boolean v3_17 = new StringBuilder("转人工，拉起通话界面 suppressHangupPopup=");
                                            v3_17.append(v10_0);
                                            com.yunke.lib_common.util.LogUtil.w("DialerInCallService", v3_17.toString());
                                            if ((v0_9.i()) && (v10_0 != 0)) {
                                                j70.r = 1;
                                            }
                                        } else {
                                            com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "转人工拉起通话界面：当前无通话，跳过");
                                        }
                                    }
                                }
                            }
                        } else {
                            ec4.p("ACTION_IS_OPEN_CALL  PC远程接管态，跳过本机音频路由切换 isOpenCall=", "CallingService", this.N);
                            if (!v0_1) {
                                boolean v0_13 = this.C;
                                if (v0_13) {
                                    int v2_18;
                                    boolean v0_14 = v0_13.b;
                                    if (!(v0_14 instanceof com.yunke.lib_call.manage.PBAudioManage)) {
                                        v2_18 = 0;
                                    } else {
                                        v2_18 = ((com.yunke.lib_call.manage.PBAudioManage) v0_14);
                                    }
                                    if (v2_18 != 0) {
                                        com.yunke.lib_common.util.LogUtil.w("AIAudioManage", "PC接管：暂停 AI 环境音（PhoneBridge）");
                                        v2_18.g(0);
                                    }
                                }
                            }
                        }
                    }
                    break;
                case -1576300836:
                    if (v0_55.equals("action_get_data")) {
                        this.i0();
                        this.M();
                    }
                    break;
                case -1534366576:
                    if (v0_55.equals("action_download_assistant")) {
                        int v2_118;
                        boolean v0_167 = this.p;
                        if (!v0_167) {
                            v2_118 = "";
                        } else {
                            boolean v0_168 = v0_167.getString(com.yunke.lib_common.R$string.download_and_install_it_now);
                            if (v0_168) {
                                v2_118 = v0_168;
                            }
                        }
                        boolean v3_54;
                        boolean v0_170 = this.p;
                        if (!v0_170) {
                            v3_54 = 0;
                        } else {
                            v3_54 = v0_170.getString(com.yunke.lib_common.R$string.download);
                        }
                        int v5_39;
                        String v4_46 = new q70(this, 1);
                        boolean v0_172 = this.p;
                        if (!v0_172) {
                            v5_39 = 0;
                        } else {
                            v5_39 = v0_172.getString(com.yunke.lib_common.R$string.cancel);
                        }
                        j70.w(this, v2_118, v3_54, v4_46, v5_39, new g70(5));
                    }
                    break;
                case -1412432061:
                    if (v0_55.equals("action_on_destroy")) {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "应用退出,销毁loading");
                        this.B();
                        this.C();
                    }
                    break;
                case -1379929239:
                    if (v0_55.equals("action_exit_app")) {
                        this.H();
                        throw 0;
                    }
                    break;
                case -1243052143:
                    if (v0_55.equals("action_call_connected")) {
                        this.i0();
                        this.n();
                    }
                    break;
                case -1239384824:
                    if (v0_55.equals("action_outgoing_call")) {
                        if (a73.c != null) {
                            ec4.w("取消：收到去电广播 phone=", a73.d, "OutboundBroadcastWatchdog");
                        }
                        int v5_34;
                        boolean v0_154 = a73.c;
                        if (!v0_154) {
                            v5_34 = 0;
                        } else {
                            v5_34 = 0;
                            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_154, 0, 1, 0);
                        }
                        a73.c = v5_34;
                        a73.d = v5_34;
                        this.K0 = v5_34;
                        this.L0.clear();
                        this.i0();
                        p70.r(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT);
                        boolean v0_158 = p33.getStringExtra("intent_string");
                        if (v0_158) {
                            int v2_103;
                            if (kotlin.text.StringsKt.isBlank(v0_158)) {
                                v2_103 = 0;
                            } else {
                                v2_103 = v0_158;
                            }
                            if (v2_103 != 0) {
                                boolean v0_159 = r22.N(v2_103, 0);
                                if (!v0_159) {
                                    v0_159 = v2_103;
                                }
                                boolean v3_52 = com.yunke.lib_common.util.PhoneUtil.INSTANCE.mainNumber(v0_159);
                                ec4.t(qq0.m("outGoingCall 去电号码 relay=", v2_103, " resolved=", v0_159, " main="), v3_52, "CallingService");
                                if ((p70.h.length() <= 0) || (!p70.w)) {
                                    p70.v(v0_159);
                                } else {
                                    p70.A(v0_159);
                                }
                                String v4_44 = g2.b.size();
                                int v5_37 = new StringBuilder("outgoing call=");
                                v5_37.append(v3_52);
                                v5_37.append(" status=");
                                v5_37.append(hy.a);
                                v5_37.append(" queue=");
                                v5_37.append(v4_44);
                                com.yunke.lib_common.log.ProcessExitRecorder.INSTANCE.updateScene(v5_37.toString());
                            }
                        }
                        this.p0();
                        this.w();
                    }
                    break;
                case -813303555:
                    if (v0_55.equals("action_send_sms_and_wx")) {
                        boolean v0_150 = this.y;
                        if (!v0_150) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("addWxHelper");
                            v0_150 = 0;
                        }
                        v0_150.d(p33.getStringExtra("intent_string"), p33.getStringExtra("intent_report_id"));
                    }
                    break;
                case -716811888:
                    if (v0_55.equals("action_ordinary_telephone")) {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "人工介入");
                        this.l();
                    }
                    break;
                case -701435412:
                    if (v0_55.equals("action_reinit_call_monitor")) {
                        int v2_95;
                        com.yunke.lib_common.util.LogUtil.i("CallingService", "收到重新初始化通话监听请求");
                        boolean v0_142 = com.yunke.lib_http.account.AccountManage.INSTANCE;
                        if (!v0_142.isTutuMode()) {
                            if (!v0_142.isOutbotEarphoneMode()) {
                                if (!v0_142.isBluetoothMode()) {
                                    v2_95 = "工作手机模式";
                                } else {
                                    v2_95 = "蓝牙模式";
                                }
                            } else {
                                v2_95 = "外呼宝耳机模式";
                            }
                        } else {
                            v2_95 = "图图智控模式";
                        }
                        com.yunke.lib_common.util.LogUtil.i("CallingService", "重新初始化通话监听，当前模式: ".concat(v2_95));
                        this.V0();
                        h75.d0();
                        uk1.A = 0;
                        uk1.B = 0;
                        uk1.C = "";
                        int v2_97 = this.X;
                        if (v2_97 != 0) {
                            v2_97.b();
                        }
                        this.X = 0;
                        this.Y = 0;
                        o34.c = 0;
                        a75.e = v0_142.isNormalAppMode();
                        if (!v0_142.isTutuMode()) {
                            this.Q();
                            boolean v0_145 = this.C;
                            if (v0_145) {
                                v0_145.d();
                            }
                            this.P();
                            com.yunke.lib_common.util.LogUtil.i("CallingService", "通话监听重新初始化完成");
                        } else {
                            kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getIO(), 0, new ca0(this, 0), 2, 0);
                        }
                    }
                    break;
                case -527522784:
                    if (v0_55.equals("action_get_script_list")) {
                        com.yunke.lib_common.util.LogUtil.i("CallingService", "收到通知，刷新话术列表");
                        boolean v0_138 = this.i;
                        if (v0_138) {
                            kotlinx.coroutines.BuildersKt.launch$default(v0_138.w, 0, 0, new xb0(v0_138, 0), 3, 0);
                        }
                        boolean v0_139 = this.i;
                        if (v0_139) {
                            kotlinx.coroutines.BuildersKt.launch$default(v0_139.w, 0, 0, new yb0(v0_139, 0), 3, 0);
                        }
                    }
                    break;
                case -202583876:
                    if (v0_55.equals("action_bridge_connected")) {
                        this.i0();
                        ec4.p("收到卡信广播：客户侧已接通 awaiting=", "CallingService", ay.e);
                        boolean v0_130 = r22.G;
                        if (v0_130) {
                            v0_130.k = 1;
                        }
                        if (ay.e) {
                            ay.e = 0;
                            boolean v0_132 = ay.b;
                            if (v0_132) {
                                int v5_30;
                                boolean v0_134 = ((com.yunke.lib_call.service.CallingService$bridgeCallback$1) v0_132).a;
                                v0_134.getClass();
                                com.yunke.lib_common.util.LogUtil.w("CallingService", "onBridgeConnected  客户侧已接通，启动录音与AI对话流程");
                                int v2_86 = v0_134.n0;
                                if (v2_86 == 0) {
                                    v5_30 = 0;
                                } else {
                                    v5_30 = 0;
                                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v2_86, 0, 1, 0);
                                }
                                v0_134.n0 = v5_30;
                                v0_134.f.d();
                                v0_134.H0();
                                v0_134.E0();
                            }
                        }
                    }
                    break;
                case 204733405:
                    if (v0_55.equals("action_ai_task_detail")) {
                        if (this.u.length() > 0) {
                            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_task_list").postLiveData("服务收到消息");
                            boolean v0_125 = com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/AITaskDetailActivity");
                            int v2_82 = new android.os.Bundle();
                            v2_82.putString("taskId", this.u);
                            v2_82.putString("title", this.v);
                            v0_125.with(v2_82).navigation(this);
                        }
                        boolean v0_127 = h75.t;
                        if (v0_127) {
                            v0_127.dismiss();
                        }
                        h75.t = 0;
                        this.i0();
                        this.u = "";
                        this.v = "";
                        this.w = "";
                    }
                    break;
                case 436235443:
                    if (v0_55.equals("action_call_disconnected")) {
                        this.i0();
                        if (!p33.getBooleanExtra("intent_unanswered_incoming_cleanup", 0)) {
                            int v2_72;
                            boolean v0_80 = p33.getBooleanExtra("intent_boolean", 1);
                            if (!p33.hasExtra("intent_in_ai_window")) {
                                v2_72 = 0;
                            } else {
                                v2_72 = Boolean.valueOf(p33.getBooleanExtra("intent_in_ai_window", 0));
                            }
                            this.o();
                            this.I(v0_80, v2_72);
                        } else {
                            int v2_74;
                            if (p33.getLongExtra("intent_long", 0) != 1) {
                                v2_74 = 0;
                            } else {
                                v2_74 = 1;
                            }
                            if ((hy.a != r60.e) || (hy.e != com.yunke.module_api.bean.CallTypeEnum.CALL_IN)) {
                                String v4_32 = new StringBuilder("未接来电清理放弃：状态已变化 status=");
                                v4_32.append(hy.a);
                                v4_32.append(" callType=");
                                v4_32.append(hy.e);
                                com.yunke.lib_common.util.LogUtil.w("CallingService", v4_32.toString());
                                if (v2_74 != 0) {
                                    g2.a("未接来电清理放弃，已有新通话");
                                }
                            } else {
                                boolean v0_91 = p70.f();
                                if (v0_91.length() == 0) {
                                    boolean v0_92 = p70.i();
                                    if (v0_92) {
                                        v3_23 = v0_92;
                                    }
                                    v0_91 = v3_23;
                                }
                                boolean v0_93 = com.yunke.lib_call.postcall.DefaultDataReportService.a.h(new f(v0_91, 14));
                                kotlinx.coroutines.BuildersKt.launch$default(com.yunke.lib_call.postcall.DefaultDataReportService.b, 0, 0, new j21(v0_93, 0), 3, 0);
                                qq0.s("未接来电非任务上报已提交 reportId=", v0_93.getReportId(), " phone=", v0_93.getPhone(), "CallingService");
                                if (this.d0) {
                                    this.d0 = 0;
                                    com.yunke.lib_common.util.LogUtil.w("CallingService", "未接来电：清理来电音频和预连接");
                                    this.N = 0;
                                    this.s("unanswered_incoming");
                                    this.E.c();
                                    this.S0();
                                    this.u();
                                    this.r("unanswered_incoming");
                                    he2.b = 0;
                                    he2.d = 0;
                                    boolean v0_99 = he2.c;
                                    if (v0_99) {
                                        if (!v0_99.exists()) {
                                            boolean v0_102 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                        } else {
                                            v0_99.delete();
                                        }
                                        kotlin.Result.box-impl(v0_102);
                                    }
                                    he2.c = 0;
                                    uk1.n = 0;
                                    u81.k = (u81.k + 1);
                                    boolean v0_106 = u81.g;
                                    if (v0_106) {
                                        v0_106.interrupt();
                                    }
                                    u81.g = 0;
                                    u81.h = 0;
                                    u81.i = 0;
                                    u81.j = 0;
                                    u81.b = 0;
                                    u81.c = 0;
                                    u81.f = 0;
                                    k55.i = (k55.i + 1);
                                    boolean v0_109 = k55.g;
                                    if (v0_109) {
                                        v0_109.interrupt();
                                    }
                                    k55.g = 0;
                                    k55.h = 0;
                                    k55.b = 0;
                                    k55.c = 0;
                                    k55.e = 0;
                                    vm.h();
                                    l45.b();
                                    q55.b();
                                    this.R0();
                                    this.t0 = 0;
                                    this.x = 0;
                                    this.s0 = 0;
                                    boolean v0_110 = this.C;
                                    if (v0_110) {
                                        boolean v0_111 = v0_110.b;
                                        if (v0_111) {
                                            v0_111.stop();
                                        }
                                    }
                                    com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
                                    if (com.yunke.lib_call.remote.RemoteSessionManager.d()) {
                                        com.yunke.lib_call.remote.RemoteSessionManager.j();
                                    }
                                } else {
                                    com.yunke.lib_common.util.LogUtil.w("CallingService", "未接来电：拨号流程未启动，不清理音频");
                                }
                                if (p70.j == com.yunke.module_api.bean.CallTypeEnum.CALL_IN) {
                                    p70.r(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT);
                                    com.yunke.lib_common.util.LogUtil.w("CallingService", "未接来电清理完成，方向恢复为去电");
                                }
                                if (v2_74 != 0) {
                                    g2.v();
                                    gs1.e();
                                }
                            }
                        }
                    }
                    break;
                case 570172259:
                    if (v0_55.equals("action_call_end")) {
                        this.D("手动挂断");
                    }
                    break;
                case 575522308:
                    if (v0_55.equals("action_switch_speech")) {
                        boolean v0_74 = p33.getStringExtra("type");
                        if (v0_74) {
                            v3_23 = v0_74;
                        }
                        this.U0(v3_23);
                    }
                    break;
                case 744212859:
                    if (v0_55.equals("action_add_wechat_task_finish")) {
                        boolean v0_64 = this.y;
                        if (!v0_64) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("addWxHelper");
                            v0_64 = 0;
                        }
                        if ((v0_64.g) || (v0_64.h)) {
                            int v5_17 = (System.currentTimeMillis() - v0_64.i);
                            if (v5_17 >= 15000) {
                                String v6_6;
                                int v2_54 = v0_64.f;
                                if (v2_54 == 0) {
                                    v6_6 = 0;
                                } else {
                                    v6_6 = 0;
                                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v2_54, 0, 1, 0);
                                }
                                v0_64.f = v6_6;
                                int v2_55 = v0_64.m;
                                if (v2_55 != 0) {
                                    v3_23 = v2_55;
                                }
                                int v5_22;
                                com.yunke.lib_call.postcall.DefaultDataReportService.a.getClass();
                                int v2_57 = com.yunke.lib_call.postcall.DefaultDataReportService.m(v3_23);
                                if (v2_57 == 0) {
                                    v5_22 = 0;
                                } else {
                                    int v2_58 = v2_57.d;
                                    if (v2_58 != 0) {
                                        v5_22 = ((cu2) com.yunke.lib_common.util.GSonUtil.fromJson(v2_58.getNormalTagJson(), cu2));
                                        if (v5_22 == 0) {
                                            int v10_6 = String.valueOf(v2_58.getTipType());
                                            int v5_24 = v2_58.getGroupId();
                                            if (v5_24.length() == 0) {
                                                v5_24 = v2_58.getPlanCustomerGroupId();
                                            }
                                            v5_22 = new cu2(v10_6, 24, v5_24, v2_58.getWechatNumber(), 0);
                                        }
                                    }
                                }
                                s12.y(s12.o("加微助手执行  isExecutionAddWx=", v0_64.g, " isExecutionAddQyWx=", v0_64.h, " reportId="), v3_23, " msg=工作台发的广播", "AddWxHelper");
                                if (!v0_64.g) {
                                    if (!v0_64.h) {
                                        com.yunke.lib_common.util.LogUtil.w("AddWxHelper", "keepDialing 两个加微标志均为 false，疑似重复/迟到推进，忽略 msg=工作台发的广播");
                                    } else {
                                        v0_64.h = 0;
                                        v0_64.k();
                                        v0_64.i(v5_22, v3_23);
                                    }
                                } else {
                                    v0_64.g = 0;
                                    v0_64.k();
                                    kotlinx.coroutines.BuildersKt.launch$default(v0_64.b, kotlinx.coroutines.Dispatchers.getMain(), 0, new b8(v0_64, v3_23, v5_22, 0), 2, 0);
                                }
                            } else {
                                int v2_66 = v0_64.g;
                                boolean v0_68 = v0_64.h;
                                boolean v3_28 = new StringBuilder("收到 addwechattask.finish 广播，距加微发起仅 ");
                                v3_28.append(v5_17);
                                v3_28.append("ms < 15000ms，疑似过早/无关通知，忽略 isExecutionAddWx=");
                                v3_28.append(v2_66);
                                v3_28.append(" isExecutionAddQyWx=");
                                v3_28.append(v0_68);
                                com.yunke.lib_common.util.LogUtil.w("AddWxHelper", v3_28.toString());
                            }
                        } else {
                            com.yunke.lib_common.util.LogUtil.w("AddWxHelper", "收到 addwechattask.finish 广播，但当前无加微在等待，忽略");
                        }
                    }
                    break;
                case 966167416:
                    if (v0_55.equals("action_execute_task")) {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "收到工作台执行任务通知--");
                        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getIO(), 0, new u90(this, 0), 2, 0);
                    }
                    break;
                case 1019246055:
                    if (v0_55.equals("action_answer")) {
                        this.i0();
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "收到PC远程接听指令，直接接听电话");
                        this.f();
                    }
                    break;
                case 1182784238:
                    if (v0_55.equals("action_check_phone")) {
                        boolean v0_53;
                        this.L = 0;
                        if (p33 == null) {
                            v0_53 = 0;
                        } else {
                            v0_53 = p33.getStringExtra("intent_number");
                        }
                        int v2_44;
                        if (p33 == null) {
                            v2_44 = 0;
                        } else {
                            v2_44 = p33.getStringExtra("intent_sub_task_id");
                        }
                        String v4_10;
                        if (p33 == null) {
                            v4_10 = 0;
                        } else {
                            v4_10 = p33.getStringExtra("intent_task_id");
                        }
                        int v5_7;
                        if (p33 == null) {
                            v5_7 = 0;
                        } else {
                            v5_7 = p33.getStringExtra("intent_data_id");
                        }
                        String v6_2;
                        if (p33 == null) {
                            v6_2 = 0;
                        } else {
                            v6_2 = Integer.valueOf(p33.getIntExtra("intent_task_source", 0));
                        }
                        if ((v2_44 == 0) || (v2_44.length() <= 0)) {
                            kotlinx.coroutines.CoroutineScope v8_10 = 0;
                        } else {
                            v8_10 = 1;
                        }
                        kotlinx.coroutines.CoroutineScope v8_11 = s12.o("是否检测拨打次数 ", v8_10, "  是否检测防封号=", tm2.N(), " ,   taskId=");
                        qq0.x(v8_11, v4_10, " , phone=", v0_53, ",  subTaskId=");
                        qq0.x(v8_11, v2_44, ",  subTaskId=", v5_7, ",  taskSource=");
                        v8_11.append(v6_2);
                        com.yunke.lib_common.util.LogUtil.w("CallingService", v8_11.toString());
                        if ((!tm2.g0()) && ((!s63.r()) && (!com.yunke.lib_http.account.AccountManage.INSTANCE.isTutuMode()))) {
                            String v4_22 = jb3.h(v1_0, jb3.e(q40.B(jb3.d(tm2.w(), this), v1_0), v1_0));
                            if (v4_22 != null) {
                                int v5_11 = new StringBuilder("拨打前蜂窝不可用，跳过号码检测与拨号 reason=");
                                v5_11.append(v4_22);
                                v5_11.append(" phone=");
                                v5_11.append(v0_53);
                                com.yunke.lib_common.util.LogUtil.e("CallingService", v5_11.toString());
                                if (v0_53) {
                                    v3_23 = v0_53;
                                }
                                this.N(new kb3(v3_23, v4_22, v2_44));
                                return super.onStartCommand(p33, p34, p35);
                            }
                        }
                        String v4_23 = this.i;
                        if (v4_23 != null) {
                            if (v0_53) {
                                v3_23 = v0_53;
                            }
                            kotlinx.coroutines.BuildersKt.launch$default(v4_23.w, kotlinx.coroutines.Dispatchers.getIO(), 0, new kb0(v4_23, v2_44, v3_23, 0), 2, 0);
                        }
                    }
                case 1370147379:
                    if (v0_55.equals("action_ai_task")) {
                        p33.getClass();
                        boolean v0_48 = p33.getStringExtra("taskId");
                        if (!v0_48) {
                            v0_48 = "";
                        }
                        this.u = v0_48;
                        boolean v0_50 = p33.getStringExtra("name");
                        if (!v0_50) {
                            v0_50 = "";
                        }
                        this.v = v0_50;
                        boolean v0_51 = p33.getStringExtra("title");
                        if (v0_51) {
                            v3_23 = v0_51;
                        }
                        this.w = v3_23;
                        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new la0(this, p33, 0), 2, 0);
                        this.i0();
                    }
                    break;
                case 1501612244:
                    if (v0_55.equals("action_send_sms_error")) {
                        boolean v0_46 = p33.getStringExtra("intent_string");
                        if (!v0_46) {
                            v0_46 = "";
                        }
                        int v15_0;
                        int v2_32 = p33.getStringExtra("intent_number");
                        if (v2_32 != 0) {
                            v15_0 = v2_32;
                        } else {
                            v15_0 = "";
                        }
                        int v2_34 = p33.getStringExtra("intent_sms_content");
                        if (v2_34 != 0) {
                            v3_23 = v2_34;
                        }
                        int v2_36 = qq0.m("收到发送短信失败 phone=", v15_0, " content=", v3_23, " reason=");
                        v2_36.append(v0_46);
                        com.yunke.lib_common.util.LogUtil.e("CallingService", v2_36.toString());
                        int v2_38 = this.i;
                        if (v2_38 != 0) {
                            kotlinx.coroutines.BuildersKt.launch$default(v2_38.w, kotlinx.coroutines.Dispatchers.getIO(), 0, new ec0(v15_0, v3_23, 2, v0_46, 0), 2, 0);
                        }
                    }
                    break;
                case 1583419769:
                    if (v0_55.equals("action_init")) {
                        this.i0();
                    }
                    break;
                case 1730770116:
                    if (v0_55.equals("action_login_ready")) {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "收到登录信息就绪通知，补刷依赖账号的初始化");
                        try {
                            this.i0();
                            this.T();
                            this.O();
                            this.M();
                            m94.c(this, "登录信息就绪");
                            boolean v0_39 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (boolean v0_40) {
                            v0_39 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_40));
                        }
                        boolean v0_42 = kotlin.Result.exceptionOrNull-impl(v0_39);
                        if (v0_42) {
                            ec4.w("refreshAfterLoginReady 发生异常: ", v0_42.getMessage(), "CallingService");
                        }
                    }
                    break;
                case 1798792369:
                    if (v0_55.equals("action_asr_token")) {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "ASR转文字失败  重新获取token   需要重新初始化");
                        this.L(1);
                    }
                    break;
                case 1840173309:
                    if (v0_55.equals("action_heart")) {
                        this.i0();
                    }
                    break;
                case 2101776979:
                    if (v0_55.equals("action_stop_ai_audio")) {
                        int v2_110 = p33.getBooleanExtra("intent_boolean", 0);
                        ec4.p("ACTION_STOP_AI_AUDIO：仅清理 AI 音频/PhoneBridge continueDial=", "CallingService", v2_110);
                        try {
                            this.S0();
                            this.u();
                            boolean v0_169 = this.C;
                        } catch (boolean v0_2) {
                            ec4.n("ACTION_STOP_AI_AUDIO 异常: ", v0_2.getMessage(), "CallingService");
                            if (v2_110 != 0) {
                                com.yunke.lib_common.util.LogUtil.w("CallingService", "ACTION_STOP_AI_AUDIO：音频已停，继续拨打下一路");
                                hy.e("普通电话");
                            }
                        }
                        if (v0_169) {
                            boolean v0_174 = v0_169.b;
                            if (v0_174) {
                                v0_174.stop();
                            }
                        }
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "ACTION_STOP_AI_AUDIO：已执行音频清理");
                    }
                    break;
                case 2143657102:
                    if (v0_55.equals("action_incoming_call")) {
                        if (hy.a == r60.c) {
                            ul.b();
                            this.i0();
                            String v4_26 = new StringBuilder("incomingCall  来电之后延迟3s接听 当前版本=");
                            v4_26.append(v2.b);
                            v4_26.append(" 是否开启AI外呼 =");
                            v4_26.append(v2.a);
                            v4_26.append("  ");
                            com.yunke.lib_common.util.LogUtil.w("CallingService", v4_26.toString());
                            this.o0(p33.getStringExtra("intent_string"));
                            if (v2.a) {
                                p70.r(com.yunke.module_api.bean.CallTypeEnum.CALL_IN);
                                boolean v0_94 = p33.getStringExtra("intent_string");
                                if (v0_94) {
                                    int v2_76;
                                    if (kotlin.text.StringsKt.isBlank(v0_94)) {
                                        v2_76 = 0;
                                    } else {
                                        v2_76 = v0_94;
                                    }
                                    if (v2_76 != 0) {
                                        boolean v0_118 = r22.N(v2_76, 1);
                                        if (!v0_118) {
                                            v0_118 = v2_76;
                                        }
                                        qq0.s("incomingCall 来电号码 relay=", v2_76, " resolved=", v0_118, "CallingService");
                                        p70.t(v0_118);
                                    }
                                }
                                this.w();
                            }
                        } else {
                            int v2_91 = new StringBuilder("incomingCall 来电已结束，忽略迟到的接听编排 status=");
                            v2_91.append(hy.a);
                            com.yunke.lib_common.util.LogUtil.w("CallingService", v2_91.toString());
                            this.s("incoming_already_ended");
                        }
                    }
                    break;
                default:
            }
        }
        return super.onStartCommand(p33, p34, p35);
    }

    public final void p(String p5)
    {
        if (a73.c != null) {
            ec4.w("取消：callException phone=", a73.d, "OutboundBroadcastWatchdog");
        }
        jj v0_16 = a73.c;
        String v2_1 = 0;
        if (v0_16 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_16, 0, 1, 0);
        }
        a73.c = 0;
        a73.d = 0;
        jj v0_1 = this.C;
        if ((v0_1 != null) && ((v0_1.b instanceof com.yunke.lib_call.earphone.EarphoneAudioManage) == 1)) {
            Class vtmp4 = p5.getClass();
            jj v0_5 = qd1.c;
            if (v0_5 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_5, 0, 1, 0);
            }
            if (qd1.d.getValue() == ud1.a) {
                jj v0_8 = jd1.m;
                if (v0_8 != null) {
                    jj v0_9 = v0_8.f;
                    if (v0_9 != null) {
                        v0_9.d("拨号异常：".concat(p5));
                    }
                }
            }
        }
        jj v0_11 = new StringBuilder("callException ");
        v0_11.append(p5);
        j70.f(v0_11.toString());
        if (g2.b.isEmpty()) {
            String v4_1 = this.y;
            if (v4_1 != null) {
                v2_1 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("addWxHelper");
            }
            v2_1.j("加微流程暂停外呼");
        } else {
            if (!wy3.d()) {
                wy3.f("拨打异常_回退delayExecute");
                com.yunke.lib_common.util.LogUtil.w("CallingService", "拨打异常：普通外呼态由 delayExecute 续拨");
                g2.T(p5);
                g2.x(Math.max(1000, tm2.m(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType())), "拨打异常");
            } else {
                com.yunke.lib_common.util.LogUtil.w("CallingService", "拨打异常：定时外呼态由 ScheduledTaskManage 统一调度续拨");
                g2.T(p5);
                wy3.M();
            }
        }
        com.yunke.lib_common.util.ToastUtils.INSTANCE.show(com.yunke.lib_call.CallApp.INSTANCE.getContext(), p5, 0);
        return;
    }

    public void p0()
    {
        return;
    }

    public final void q(String p17)
    {
        int v5_15 = com.yunke.lib_common.util.PhoneUtil.INSTANCE;
        int v6_9 = v5_15.parseExtDial(p17);
        int v7_0 = v6_9.getExtDial();
        kotlinx.coroutines.CoroutineScope v9_0 = "";
        if (v7_0.length() == 0) {
            int v7_9 = p70.j(v6_9.getMain());
            if (v7_9 == 0) {
                v7_0 = 0;
            } else {
                v7_0 = v7_9.getExtDial();
            }
            if (v7_0 == 0) {
                v7_0 = "";
            }
        }
        String v8_2 = v5_15.fullDialNumber(v6_9.getMain(), v7_0);
        int v11_4 = v6_9.getMain();
        p80 v12_2 = com.yunke.lib_common.util.AppUtil.getPhoneType();
        int v11_5 = qq0.m("callPhone 开始拨打 phone=", v8_2, " main=", v11_4, " ext=");
        v11_5.append(v7_0);
        v11_5.append(" brand=");
        v11_5.append(v12_2);
        com.yunke.lib_common.util.LogUtil.w("CallingService", v11_5.toString());
        int v13_7 = g2.b.size();
        int v14_4 = new StringBuilder("callPhone phone=");
        v14_4.append(v8_2);
        v14_4.append(" queue=");
        v14_4.append(v13_7);
        com.yunke.lib_common.log.ProcessExitRecorder.INSTANCE.updateScene(v14_4.toString());
        v8_2.getClass();
        kotlinx.coroutines.MainCoroutineDispatcher v10_6 = g2.d;
        if ((v10_6 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(v5_15.normalizePhone(v10_6.a), v5_15.normalizePhone(v8_2)))) {
            int v11_12;
            g2.d = 0;
            g2.l = System.currentTimeMillis();
            int v11_11 = g2.c;
            if (v11_11 == 0) {
                v11_12 = v10_6.b;
            } else {
                v11_12 = v11_11.getId();
                if (v11_12 == 0) {
                }
            }
            g2.m = v11_12;
            qq0.s("[AI队列] 前置检测完成并进入拨号 phone=", v8_2, " subTaskId=", v10_6.b, "AITaskManage");
        }
        if (!this.e0(v8_2)) {
            g2.d0(v6_9.getMain());
            if (ay.d != null) {
                com.yunke.lib_common.util.LogUtil.w("BridgeCallController", "桥接接通 watchdog 取消：新拨号");
            }
            kotlinx.coroutines.MainCoroutineDispatcher v10_0 = ay.d;
            if (v10_0 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v10_0, 0, 1, 0);
            }
            ay.d = 0;
            kotlinx.coroutines.MainCoroutineDispatcher v10_1 = 0;
            ay.e = 0;
            r22.G = 0;
            p70.v(v6_9.getMain());
            int v6_1 = v5_15.mainNumber(v6_9.getMain());
            int v7_2 = kotlin.text.StringsKt.trim(v7_0).toString();
            if (v7_2 != 0) {
                v9_0 = v7_2;
            }
            int v14_0;
            if (v9_0.length() != 0) {
                v14_0 = "CallingService";
                h75.s = new i41(v5_15.normalizePhone(v6_1), v9_0, System.currentTimeMillis());
                qq0.s("bind main=", v6_1, " ext=", v9_0, "DialExtManage");
            } else {
                h75.s = 0;
                ec4.w("bind 本通无分机 main=", v6_1, "DialExtManage");
                v14_0 = "CallingService";
            }
            int v5_3 = com.yunke.lib_call.accessibility.CallAccessibilityService.o;
            if (v5_3 != 0) {
                v5_3.a = p60.a;
                v5_3.c = 0;
                v5_3.b = 0;
                com.yunke.lib_common.util.LogUtil.i("CallAccessibilityService", "重置无障碍服务通话状态为 IDLE");
            }
            if (!tm2.g0()) {
                if (!s63.r()) {
                    kotlinx.coroutines.CoroutineScope v0_2 = com.yunke.lib_http.account.AccountManage.INSTANCE;
                    if ((v0_2.isOutbotBtMode()) && (s63.k())) {
                        com.yunke.lib_common.util.LogUtil.w(v14_0, "★ 外呼宝 OUTBOT_BT + USB(UAC)：回退本机传统拨号 phone=".concat(v8_2));
                    }
                    if (!v0_2.isTutuMode()) {
                        int v11_2;
                        kotlinx.coroutines.MainCoroutineDispatcher v2_5 = this.C;
                        if ((v2_5 == null) || ((v2_5.b instanceof com.yunke.lib_call.earphone.EarphoneAudioManage) != 1)) {
                            v11_2 = 0;
                        } else {
                            v11_2 = 1;
                        }
                        if ((v11_2 == 0) || (hy.g)) {
                            if ((!v0_2.isBleOutbotAudioMode()) || ((s63.r()) || (hy.g))) {
                                this.u0(v8_2);
                                return;
                            } else {
                                kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new q80(this, v8_2, 0), 2, 0);
                                return;
                            }
                        } else {
                            kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new p80(this, v8_2, 0), 2, 0);
                            return;
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.w(v14_0, "★ 图图智控模式：发起拨号 phone=".concat(v8_2));
                        kotlinx.coroutines.CoroutineScope v0_9 = this.X;
                        if ((v0_9 != null) && (v0_9.d.get())) {
                            kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getIO(), 0, new o80(this, v8_2, 0), 2, 0);
                            return;
                        } else {
                            com.yunke.lib_common.util.LogUtil.e(v14_0, "★ 图图智控未连接，无法拨号");
                            this.p("图图智控未连接，无法拨号");
                            return;
                        }
                    }
                } else {
                    if (hy.g) {
                        this.t0(v8_2);
                        return;
                    } else {
                        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new m80(this, v8_2, 0), 2, 0);
                        return;
                    }
                }
            } else {
                com.yunke.lib_common.util.LogUtil.w(v14_0, "★ SIP模式：发起SIP呼叫 phone=".concat(v8_2));
                int v5_11 = this.C;
                if (v5_11 != 0) {
                    v5_11.a(this);
                }
                int v5_14;
                int v5_12 = this.C;
                if (v5_12 == 0) {
                    v5_14 = 0;
                } else {
                    int v5_13 = v5_12.b;
                    if (!(v5_13 instanceof com.yunke.lib_call.manage.SIPAudioManage)) {
                    } else {
                        v5_14 = ((com.yunke.lib_call.manage.SIPAudioManage) v5_13);
                    }
                }
                if (v5_14 == 0) {
                    com.yunke.lib_common.util.LogUtil.e(v14_0, "★ SIP拨号走兜底：音频通路不是SIPAudioManage，本通AI音频不会进SIP上行！".concat(r22.j()));
                    v10_1 = q52.I.j(this).f(v8_2);
                } else {
                    int v3_7 = v5_14.a;
                    if (v3_7 == 0) {
                        com.yunke.lib_common.util.LogUtil.w("SIPAudioManage", "call: LinphoneManager 未初始化，无法拨号 phone=".concat(v8_2));
                    } else {
                        v10_1 = v3_7.f(v8_2);
                    }
                }
                if (v10_1 == null) {
                    com.yunke.lib_common.util.LogUtil.w(v14_0, "★ SIP呼叫未拨出，按拨打异常处理 phone=".concat(v8_2));
                    this.p("SIP线路未就绪，正在重连，本通已跳过");
                    return;
                } else {
                    com.yunke.lib_common.util.LogUtil.w(v14_0, "★ SIP呼叫已发起 phone=".concat(v8_2));
                    return;
                }
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "callPhone 已被子类/模拟路径接管 phone=".concat(v8_2));
            return;
        }
    }

    public final void q0(String p17)
    {
        kotlinx.coroutines.Job v0_5 = hy.a;
        if (v0_5 == r60.d) {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "AI 关键词触发转人工，弹出无倒计时提示 reason=".concat(p17));
            if (vu3.b != qu3.b) {
                kotlinx.coroutines.Job v0_4 = b30.c;
                if (v0_4.compareAndSet(0, 1)) {
                    String v5_1 = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
                    if (v5_1.length() != 0) {
                        try {
                            kotlinx.coroutines.Job v0 = p70.a;
                            kotlinx.coroutines.Job v0_7 = kotlin.Result.constructor-impl(p70.i());
                        } catch (kotlinx.coroutines.Job v0_8) {
                            v0_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_8));
                        }
                        if (kotlin.Result.isFailure-impl(v0_7)) {
                            v0_7 = 0;
                        }
                        kotlinx.coroutines.Job v0_10 = ((String) v0_7);
                        if (v0_10 == null) {
                            v0_10 = "";
                        }
                        org.json.JSONArray v4_6 = new org.json.JSONArray();
                        int v8_1 = d30.b.iterator();
                        while (v8_1.hasNext()) {
                            kotlinx.coroutines.CoroutineScope v10_3 = ((c30) v8_1.next());
                            int v11_2 = new org.json.JSONObject();
                            v11_2.put("role", v10_3.a);
                            v11_2.put("text", v10_3.b);
                            v11_2.put("ts", v10_3.c);
                            v4_6.put(v11_2);
                        }
                        z20 v2_9 = b30.f;
                        if (v2_9 != null) {
                            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v2_9, 0, 1, 0);
                        }
                        b30.f = kotlinx.coroutines.BuildersKt.launch$default(b30.b, 0, 0, new z20(v0_10, v4_6, v5_1, "ai_chat", p17, 0), 3, 0);
                    } else {
                        com.yunke.lib_common.util.LogUtil.w("CallCenterAgentRequester", "用户未登录，跳过入队");
                        v0_4.set(0);
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("CallCenterAgentRequester", "本通电话已入队，跳过重复请求 reason=".concat(p17));
                }
            } else {
                com.yunke.lib_common.util.LogUtil.w("CallCenterAgentRequester", "PROD 模式：跳过坐席入队上报 reason=".concat(p17));
            }
            kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new x90(this, p17, 0), 2, 0);
            return;
        } else {
            z20 v2_4 = new StringBuilder("通话已结束，忽略转人工提示 reason=");
            v2_4.append(p17);
            v2_4.append(" status=");
            v2_4.append(v0_5);
            com.yunke.lib_common.util.LogUtil.w("CallingService", v2_4.toString());
            return;
        }
    }

    public final void r(String p3)
    {
        String v0_0 = this.o0;
        if ((v0_0 != null) && (v0_0.isActive() == 1)) {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "cancelAiStartDelay reason=".concat(p3));
        }
        String v3_1 = this.o0;
        if (v3_1 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v3_1, 0, 1, 0);
        }
        this.o0 = 0;
        return;
    }

    public final void s(String p6)
    {
        wd v0_0 = this.a0;
        if ((v0_0 != null) && (v0_0.isActive() == 1)) {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "[AutoAnswer] 取消倒计时 reason=".concat(p6));
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        this.a0 = 0;
        wd v0_1 = this.b0;
        if ((v0_1 != null) && (v0_1.isActive() == 1)) {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "[AutoAnswer] 取消随机延迟接听 reason=".concat(p6));
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_1, 0, 1, 0);
        }
        this.b0 = 0;
        wd v0_2 = this.c0;
        if ((v0_2 != null) && (v0_2.isActive() == 1)) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_2, 0, 1, 0);
        }
        this.c0 = 0;
        wd v0_3 = this.Z;
        if (v0_3 != null) {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "[AutoAnswer] 取消接听编排 reason=".concat(p6));
            v0_3.b(p6);
        }
        this.Z = 0;
        yi.d(p6);
        return;
    }

    public final void s0(String p9)
    {
        if (!wd0.c(this, p9)) {
            String v0_2 = jb3.h(this, jb3.e(q40.B(jb3.d(tm2.w(), this), this), this));
            if (v0_2 == null) {
                v0_2 = this.getString(com.yunke.lib_common.R$string.cellular_voice_unavailable);
                v0_2.getClass();
            }
            s12.v("placeCall 未发起 phone=", p9, " reason=", v0_2, "CallingService");
            this.p(v0_2);
            return;
        } else {
            if (a73.c != null) {
                ec4.w("取消：restart phone=", a73.d, "OutboundBroadcastWatchdog");
            }
            kotlinx.coroutines.Job v8_3 = a73.c;
            if (v8_3 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v8_3, 0, 1, 0);
            }
            a73.c = 0;
            a73.d = 0;
            kotlinx.coroutines.Job v8_4 = hy.a;
            if ((v8_4 != r60.b) && (v8_4 != r60.d)) {
                kotlinx.coroutines.Job v8_6 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
                if (v8_6 != null) {
                    try {
                        kotlinx.coroutines.Job v8_7 = v8_6.getSystemService("phone");
                        v8_7.getClass();
                        kotlinx.coroutines.Job v8_9 = ((android.telephony.TelephonyManager) v8_7).getCallState();
                    } catch (String v0_7) {
                        v0_7.printStackTrace();
                        com.yunke.lib_common.util.LogUtil.w("OutboundBroadcastWatchdog", "跳过：系统电话线路忙 phone=".concat(p9));
                        return;
                    }
                    if ((v8_9 == 1) || (v8_9 == 2)) {
                        com.yunke.lib_common.util.LogUtil.w("OutboundBroadcastWatchdog", "跳过：系统电话线路忙 phone=".concat(p9));
                        return;
                    }
                }
                kotlinx.coroutines.CoroutineScope v2_2 = a73.b;
                if (v2_2 != null) {
                    a73.d = p9;
                    com.yunke.lib_common.util.LogUtil.w("OutboundBroadcastWatchdog", "启动：10000ms phone=".concat(p9));
                    a73.c = kotlinx.coroutines.BuildersKt.launch$default(v2_2, kotlinx.coroutines.Dispatchers.getMain(), 0, new z63(p9, 0), 2, 0);
                    return;
                } else {
                    com.yunke.lib_common.util.LogUtil.e("OutboundBroadcastWatchdog", "scope 未注册，无法启动 watchdog phone=".concat(p9));
                    return;
                }
            } else {
                String v0_14 = new StringBuilder("跳过：已在去电/通话中 status=");
                v0_14.append(v8_4);
                v0_14.append(" phone=");
                v0_14.append(p9);
                com.yunke.lib_common.util.LogUtil.w("OutboundBroadcastWatchdog", v0_14.toString());
                return;
            }
        }
    }

    public final void t()
    {
        if (this.k) {
            this.k = 0;
            this.I0.cancel();
            this.F0 = 0;
            com.yunke.lib_common.util.LogUtil.w("CallingService", "-------  取消倒计时  --------");
        }
        com.yunke.lib_common.util.LogUtil.w("CallingManage", "隐藏切换人工提示");
        if (j70.m()) {
            com.yunke.lib_call.window.CallingWindow v2_3 = j70.b;
            if (v2_3 != null) {
                v2_3.hideWarningView();
            }
        }
        return;
    }

    public final void t0(String p10)
    {
        ec4.w("★ 外呼宝蓝牙版(HFP)：发起拨号 phone=", p10, "CallingService");
        kotlinx.coroutines.Job v0_12 = pq.o.l(this).a;
        if ((v0_12.Q()) && (v0_12.M)) {
            if (!s63.j()) {
                if (s63.c(p10)) {
                    ec4.o("★ 外呼宝 HFP 拨号已下发 phone=", p10, "，启动拨号进展看门狗", "CallingService");
                    kotlinx.coroutines.Job v0_5 = this.M0;
                    if (v0_5 != null) {
                        kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_5, 0, 1, 0);
                    }
                    this.M0 = kotlinx.coroutines.BuildersKt.launch$default(this.c, 0, 0, new ta0(this, p10, 0), 3, 0);
                    return;
                } else {
                    com.yunke.lib_common.util.LogUtil.e("CallingService", "★ 外呼宝 HFP 拨号下发失败 phone=".concat(p10));
                    this.p("外呼宝拨号失败");
                    return;
                }
            } else {
                kotlinx.coroutines.Job v0_8 = s63.e();
                int v2_2 = s63.f();
                kotlinx.coroutines.CoroutineScope v3_2 = new StringBuilder("★ 外呼宝未连接手机蓝牙(SLC=");
                v3_2.append(v0_8);
                v3_2.append(" age=");
                v3_2.append(v2_2);
                v3_2.append("ms)，无法拨号 phone=");
                v3_2.append(p10);
                com.yunke.lib_common.util.LogUtil.e("CallingService", v3_2.toString());
                this.p("外呼宝未连接手机蓝牙，无法拨号");
                return;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.e("CallingService", "★ 外呼宝未连接/未认证，无法拨号");
            this.p("外呼宝未连接，无法拨号");
            return;
        }
    }

    public final void u()
    {
        kotlinx.coroutines.Job v0 = this.D0;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
            this.D0 = 0;
        }
        j70.l();
        return;
    }

    public final void u0(String p17)
    {
        String v2_2;
        p17.getClass();
        if (com.yunke.lib_common.util.SharedManage.INSTANCE.getBoolean("key_call_proxy_any_bind", 0)) {
            try {
                sx v0 = p70.a;
                sx v0_10 = kotlin.Result.constructor-impl(p70.j(p17));
            } catch (sx v0_12) {
                v0_10 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_12));
            }
            if (kotlin.Result.isFailure-impl(v0_10)) {
                v0_10 = 0;
            }
            sx v0_20 = ((com.yunke.module_api.bean.TaskDetailBean) v0_10);
            if (!tm2.d0()) {
                v2_2 = p17;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(tm2.l(), com.yunke.module_api.bean.DialModeEnum.AXB.getCode())) {
                    com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
                    if ((com.yunke.lib_call.remote.RemoteSessionManager.d()) || ((hy.g) || ((tm2.M()) || ((!o2.e()) || (!android.provider.Settings.canDrawOverlays(this)))))) {
                        this.s0(p17);
                        return;
                    } else {
                        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new aa0(this, v2_2, 0), 2, 0);
                        return;
                    }
                } else {
                    int v3_8;
                    if (v0_20 == null) {
                        v3_8 = 0;
                    } else {
                        v3_8 = v0_20.getId();
                    }
                    kotlinx.coroutines.CoroutineScope v4_6;
                    if (v0_20 == null) {
                        v4_6 = 0;
                    } else {
                        v4_6 = v0_20.getCustomerId();
                    }
                    String v1_4 = java.util.UUID.randomUUID().toString();
                    v1_4.getClass();
                    r22.G = new dy(v1_4, p17, v3_8, v4_6, 4, ey.b, System.currentTimeMillis(), "", "", 0, 0);
                    sx v0_28 = new StringBuilder("AxB 中转外呼发起 callType=4 phone=");
                    v0_28.append(p17);
                    v0_28.append(" callId=");
                    v0_28.append(v1_4);
                    com.yunke.lib_common.util.LogUtil.w("BridgeCallController", v0_28.toString());
                    sx v0_31 = new sx(p17, v1_4, 0);
                    kotlinx.coroutines.CoroutineScope v4_7 = ay.c;
                    if (v4_7 != null) {
                        kotlinx.coroutines.BuildersKt.launch$default(v4_7, kotlinx.coroutines.Dispatchers.getIO(), 0, new vx(v0_31, 0), 2, 0);
                    } else {
                        com.yunke.lib_common.util.LogUtil.e("BridgeCallController", "scope 未注册，无法发起桥接外呼");
                    }
                }
            } else {
                String v1_5;
                if (v0_20 == null) {
                    v1_5 = 0;
                } else {
                    v1_5 = v0_20.getId();
                }
                kotlinx.coroutines.CoroutineScope v4_0;
                if (v0_20 == null) {
                    v4_0 = 0;
                } else {
                    v4_0 = v0_20.getCustomerId();
                }
                sx v0_1 = java.util.UUID.randomUUID().toString();
                v0_1.getClass();
                String v1_1 = v0_1;
                r22.G = new dy(v1_1, p17, v1_5, v4_0, 3, ey.a, System.currentTimeMillis(), "", "", 0, 0);
                sx v0_6 = new StringBuilder("双向外呼发起 callType=3 phone=");
                v0_6.append(p17);
                v0_6.append(" callId=");
                v0_6.append(v1_1);
                com.yunke.lib_common.util.LogUtil.w("BridgeCallController", v0_6.toString());
                sx v0_9 = new rx(p17, v1_1, 0);
                kotlinx.coroutines.CoroutineScope v4_1 = ay.c;
                if (v4_1 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(v4_1, kotlinx.coroutines.Dispatchers.getIO(), 0, new vx(v0_9, 0), 2, 0);
                } else {
                    com.yunke.lib_common.util.LogUtil.e("BridgeCallController", "scope 未注册，无法发起桥接外呼");
                }
            }
            return;
        } else {
            v2_2 = p17;
        }
    }

    public final void updateNetState(double p12, boolean p14)
    {
        ks2 v4_4;
        long v0_3 = ((com.yunke.lib_common.util.NetworkQualityInfo) com.yunke.lib_common.util.NetworkQualityMonitor.INSTANCE.getNetworkQuality().getValue()).getLatency();
        if ((0 > v0_3) || (v0_3 >= 100)) {
            if ((100 > v0_3) || (v0_3 >= 200)) {
                v4_4 = ks2.c;
            } else {
                v4_4 = ks2.b;
            }
        } else {
            v4_4 = ks2.a;
        }
        String v12_1;
        if (p14 == 0) {
            v12_1 = ks2.a;
        } else {
            if (p12 < 4607182418800017408) {
                if (p12 < 4605380978949069210) {
                    v12_1 = ks2.c;
                } else {
                    v12_1 = ks2.b;
                }
            } else {
                v12_1 = ks2.a;
            }
        }
        if (v4_4.ordinal() <= v12_1.ordinal()) {
            v4_4 = v12_1;
        }
        if (v0_3 < 0) {
            v0_3 = 999;
        }
        String v12_4 = this.getString(com.yunke.lib_common.R$string.network_latency, new Object[] {Long.valueOf(v0_3)}));
        v12_4.getClass();
        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new eb0(v4_4, v12_4, 0), 2, 0);
        return;
    }

    public final void v()
    {
        if (this.p0 != null) {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "客户说了挂断电话的关键词，取消主动挂断 cancelHangUp");
            zz4.u = 0;
            q55.c(0);
            di4.r.a = 0;
            kotlinx.coroutines.Job v0_1 = this.p0;
            if (v0_1 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_1, 0, 1, 0);
            }
            this.p0 = 0;
        }
        this.A0 = 0;
        return;
    }

    public final void v0(com.yunke.module_db.bean.ScriptRecordDbBean p11)
    {
        String v1_0 = 0;
        if ((!zz4.v) && (!zz4.w)) {
            if (this.N) {
                if (j70.m()) {
                    this.u();
                    this.F0 = 0;
                    if (p11 == null) {
                        String v11_5 = this.j.ordinal();
                        if (v11_5 == null) {
                            if (!tm2.i(p70.j.getType()).getAutoHangupAfterOpening()) {
                                if (tm2.i(p70.j.getType()).getTransferHumanAfterOpening()) {
                                    String v11_15 = this.getString(com.yunke.lib_common.R$string.manual_after_opening_script);
                                    v11_15.getClass();
                                    this.b(v11_15);
                                }
                            } else {
                                this.D("开场白话术为空 手动挂断");
                                return;
                            }
                        } else {
                            if (v11_5 == 1) {
                                if (!tm2.i(p70.j.getType()).getAutoHangupAfterOpening()) {
                                    if (tm2.i(p70.j.getType()).getTransferHumanAfterDefaultReply()) {
                                        String v11_26 = this.getString(com.yunke.lib_common.R$string.after_the_default_reply_ends);
                                        v11_26.getClass();
                                        this.b(v11_26);
                                        return;
                                    }
                                } else {
                                    this.D("默认回复话术 手动挂断");
                                    return;
                                }
                            } else {
                                if (v11_5 != 3) {
                                    this.S0();
                                    return;
                                }
                            }
                        }
                    } else {
                        String v11_30;
                        this.z0(p11.getTextContent());
                        java.util.ArrayList v3_2 = new java.util.ArrayList();
                        v3_2.add(p11);
                        ec4.w("播放话术：", p11.getTextContent(), "CallingService");
                        if (this.j != v04.a) {
                            v11_30 = 0;
                        } else {
                            v11_30 = 1;
                        }
                        this.y0(v11_30);
                        si v5 = this.g;
                        if (v5 != null) {
                            String v11_32 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v3_2));
                            String v2_5 = v3_2.size();
                            qi v4_0 = 0;
                            while (v4_0 < v2_5) {
                                String v6_3;
                                String v6_1 = v3_2.get(v4_0);
                                v4_0++;
                                String v6_2 = ((com.yunke.module_db.bean.ScriptRecordDbBean) v6_1);
                                if ((!tm2.R()) || (v6_2.getClonePath().length() <= 0)) {
                                    this.l.put(v6_2.getPath(), v6_2.getTextContent());
                                    v6_3 = v6_2.getPath();
                                } else {
                                    this.l.put(v6_2.getClonePath(), v6_2.getTextContent());
                                    v6_3 = v6_2.getClonePath();
                                }
                                v11_32.add(v6_3);
                            }
                            String v6_0;
                            if (com.yunke.lib_common.bean.PhoneBrandEnum.REALME != com.yunke.lib_common.util.AppUtil.getPhoneType()) {
                                v6_0 = 0;
                            } else {
                                v6_0 = 1;
                            }
                            if (!v5.k) {
                                java.util.concurrent.ExecutorService v10_3 = v11_32.size();
                                String v1_2 = new StringBuilder("stopAndPlayNextAudio size=");
                                v1_2.append(v10_3);
                                v1_2.append(" isRealme=");
                                v1_2.append(v6_0);
                                com.yunke.lib_common.util.LogUtil.w("AudioTrackPlayer", v1_2.toString());
                                long v7_0 = v5.i.incrementAndGet();
                                v5.e = 0;
                                v5.h.clear();
                                v5.h.addAll(v11_32);
                                v5.c();
                                v5.j.execute(new qi(v5, v6_0, v7_0, 0));
                                return;
                            }
                        }
                    }
                }
                return;
            } else {
                if (p11 != null) {
                    v1_0 = p11.getTextContent();
                }
                String v11_3 = new StringBuilder("已转人工，拦截 playerRecord: ");
                v11_3.append(v1_0);
                com.yunke.lib_common.util.LogUtil.w("CallingService", v11_3.toString());
                this.S0();
                return;
            }
        } else {
            if (p11 != null) {
                v1_0 = p11.getTextContent();
            }
            ec4.w("挂断阶段拦截 playerRecord: ", v1_0, "CallingService");
            return;
        }
    }

    public final void w()
    {
        this.H = 0;
        this.G = p70.i();
        kc0 v0_16 = this.i;
        if (v0_16 != null) {
            try {
                kotlinx.coroutines.BuildersKt.launch$default(v0_16.w, kotlinx.coroutines.Dispatchers.getIO(), 0, new ub0(2, 0), 2, 0);
            } catch (kc0 v0_1) {
                v0_1.printStackTrace();
            }
        }
        com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
        if (!com.yunke.lib_call.remote.RemoteSessionManager.d()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(p70.j.getType()), com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                if (p70.k()) {
                    kc0 v0_10 = p70.j(0);
                    if ((v0_10 != null) && (v0_10.isBaiRongTask() == 1)) {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "checkCompanyBalance  百融通话，跳过余额检测，直接开始拨号");
                        this.T0();
                        this.J0();
                        return;
                    }
                }
                if (!tm2.V(p70.j.getType())) {
                    this.T0();
                    this.J0();
                } else {
                    kc0 v0_15 = this.i;
                    if (v0_15 != null) {
                        kotlinx.coroutines.BuildersKt.launch$default(v0_15.w, kotlinx.coroutines.Dispatchers.getIO(), 0, new pb0(2, 0), 2, 0);
                    }
                    kc0 v0_17 = this.i;
                    if (v0_17 != null) {
                        kotlinx.coroutines.BuildersKt.launch$default(v0_17.w, kotlinx.coroutines.Dispatchers.getIO(), 0, new zb0(2, 0), 2, 0);
                    }
                    kc0 v9_1 = this.i;
                    if (v9_1 != null) {
                        v9_1.J = 0;
                        kotlinx.coroutines.BuildersKt.launch$default(v9_1.w, kotlinx.coroutines.Dispatchers.getIO(), 0, new jb0(v9_1, 0), 2, 0);
                    }
                }
                return;
            }
            com.yunke.lib_common.util.LogUtil.w("CallingService", "checkCompanyBalance  百融通话，跳过余额检测，直接开始拨号");
            this.T0();
            this.J0();
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallingService", "checkCompanyBalance  处于PC远程接管模式，跳过AI模型检查，直接开始拨号");
            this.T0();
            this.J0();
            return;
        }
    }

    public final void x(com.yunke.module_api.bean.CallTypeEnum p17, boolean p18)
    {
        kotlinx.coroutines.Job v2_0 = 0;
        if (p17 != com.yunke.module_api.bean.CallTypeEnum.CALL_IN) {
            ec4.o("outgoingCall  AI外呼  去电，等待接听   mCustomerPhone=", p70.i(), " ", "CallingService");
            this.E("去电");
            zz4.p();
            zz4.m = 0;
            zz4.u = 0;
            zz4.v = 0;
            zz4.w = 0;
            zz4.x = 0;
            q55.c(0);
            zz4.g = 0;
            zz4.d("outgoingCall reset");
            zz4.c("outgoingCall reset");
            zz4.l.removeCallbacks(zz4.z);
            kotlin.Unit v0_34 = this.i;
            if (v0_34 != null) {
                v0_34.l(p70.f());
            }
            kotlin.Unit v0_38 = this.i;
            if (v0_38 != null) {
                v0_38.m(p70.f());
            }
            kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new y90(this, 0), 2, 0);
            this.R();
            kotlin.Unit v0_49 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            if (!v0_49.isTutuMode()) {
                if (!s63.r()) {
                    kotlin.Unit v0_50 = this.C;
                    if ((v0_50 == null) || ((v0_50.b instanceof com.yunke.lib_call.earphone.EarphoneAudioManage) != 1)) {
                        if (v0_50 != null) {
                            v0_50.f();
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "outgoingCall  外呼宝耳机：拨号阶段跳过 mAudioManage.start()，接通后再建立注入会话");
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("CallingService", "outgoingCall  外呼宝蓝牙版：拨号阶段跳过 mAudioManage.start()，接通后再启动 BLE 音频");
                    kotlinx.coroutines.CoroutineScope v5_23 = this.C;
                    if ((v5_23 != null) && (v0_49.isBleOutbotAudioMode())) {
                        kotlin.Unit v0_55 = wq.u.m(v5_23.a);
                        kotlinx.coroutines.CoroutineScope v5_25 = pq.o.l(v5_23.a);
                        if (v5_25.a.Q()) {
                            if (v5_25.a.M) {
                                int v7_13 = v0_55.f;
                                kotlinx.coroutines.CoroutineScope v9_27 = v5_25.a.l0;
                                int v10_14 = new StringBuilder("拨号期备收音：仅推进协议流不启 TX, helperStreamStarted=");
                                v10_14.append(v7_13);
                                v10_14.append(", bleStreamStarted=");
                                v10_14.append(v9_27);
                                com.yunke.lib_common.util.LogUtil.w("AIAudioManage", v10_14.toString());
                                v0_55.i();
                                if (v5_25.a.l0) {
                                    this.M0();
                                    if (tm2.T()) {
                                        kotlin.Unit v0 = p70.a;
                                        kotlin.Unit v0_12 = p70.i();
                                        yr4.d("restart", 1);
                                        g90 v8_5 = new java.io.File(this.getExternalFilesDir(android.os.Environment.DIRECTORY_DOCUMENTS), "unconnected");
                                        if (!v8_5.exists()) {
                                            v8_5.mkdirs();
                                        }
                                        yr4.o = 0;
                                        if (v0_12 == null) {
                                            v0_12 = "";
                                        }
                                        kotlin.Unit v0_13 = kotlin.text.StringsKt.P(v0_12, "+", "");
                                        if (v0_13.length() == 0) {
                                            v0_13 = "unknown";
                                        }
                                        String v1_6 = com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(Long.valueOf(System.currentTimeMillis()), new String[] {"yyyy_MM_dd-HH_mm_ss"}));
                                        int v10_4 = new StringBuilder();
                                        v10_4.append(v0_13);
                                        v10_4.append("_unconnected_");
                                        v10_4.append(v1_6);
                                        v10_4.append(".wav");
                                        kotlinx.coroutines.CoroutineScope v9_8 = new java.io.File(v8_5, v10_4.toString());
                                        try {
                                            kotlin.Unit v0_18 = new java.io.RandomAccessFile(v9_8, "rw");
                                            String v1_9 = new byte[44];
                                            v0_18.write(v1_9);
                                            yr4.d = v9_8;
                                            yr4.e = v0_18;
                                            yr4.f = 0;
                                            kotlin.collections.ArraysKt.u(yr4.h);
                                            yr4.i = 0;
                                            yr4.j = 0;
                                            yr4.k = 0;
                                            yr4.b = 1;
                                            String v1_10 = v9_8.getAbsolutePath();
                                            kotlinx.coroutines.CoroutineScope v9_10 = new StringBuilder("开始未接通录音 path=");
                                            v9_10.append(v1_10);
                                            com.yunke.lib_common.util.LogUtil.w("UnconnectedOutgoingRecorder", v9_10.toString());
                                        } catch (kotlin.Unit v0_21) {
                                            yr4.b = 0;
                                            yr4.d = 0;
                                            yr4.e = 0;
                                            kotlin.Unit v0_22 = v0_21.getMessage();
                                            StringBuilder v6_4 = new StringBuilder("开始未接通录音失败: ");
                                            v6_4.append(v0_22);
                                            com.yunke.lib_common.util.LogUtil.e("UnconnectedOutgoingRecorder", v6_4.toString());
                                        }
                                        if (yr4.n.compareAndSet(0, 1)) {
                                            kotlinx.coroutines.BuildersKt.launch$default(yr4.l, 0, 0, new wr4(v8_5, 0), 3, 0);
                                        } else {
                                        }
                                    } else {
                                        com.yunke.lib_common.util.LogUtil.w("CallingService", "outgoingCall  未接通录音已关闭，跳过 UnconnectedOutgoingRecorder.start()");
                                    }
                                    kotlin.Unit v0_29 = p70.o;
                                    if ((v0_29 == null) || (v0_29.length() == 0)) {
                                        v2_0 = 1;
                                    }
                                    if (v2_0 == null) {
                                        com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
                                        com.yunke.lib_call.remote.RemoteSessionManager.k();
                                    }
                                    return;
                                } else {
                                    com.yunke.lib_common.util.LogUtil.w("AIAudioManage", "拨号期备收音：BLE 层 streamStarted 仍为 false，已触发握手等待 CONFIG_ACK");
                                }
                            } else {
                            }
                        }
                        kotlin.Unit v0_7 = v5_25.a.Q();
                        kotlinx.coroutines.CoroutineScope v5_3 = v5_25.a.M;
                        g90 v8_1 = new StringBuilder("拨号期备收音：BLE 未连接/未认证，跳过 connected=");
                        v8_1.append(v0_7);
                        v8_1.append(" authed=");
                        v8_1.append(v5_3);
                        com.yunke.lib_common.util.LogUtil.w("AIAudioManage", v8_1.toString());
                    }
                }
            } else {
                kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getIO(), 0, new z90(this, 0), 2, 0);
            }
        } else {
            this.E("来电");
            this.R();
            kotlinx.coroutines.CoroutineScope v5_6 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            if (!v5_6.isTutuMode()) {
                if (!s63.r()) {
                    StringBuilder v6_7 = this.C;
                    if ((v6_7 == null) || ((v6_7.b instanceof com.yunke.lib_call.earphone.EarphoneAudioManage) != 1)) {
                        if (v6_7 != null) {
                            v6_7.f();
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.w("CallingService", "incomingCall  外呼宝耳机：响铃阶段跳过 mAudioManage.start()，接通后再建立注入会话");
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("CallingService", "incomingCall  外呼宝蓝牙版：响铃阶段跳过 mAudioManage.start()，接通后再启动 BLE 音频");
                }
            } else {
                kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getIO(), 0, new e90(this, 0), 2, 0);
            }
            com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
            if (!com.yunke.lib_call.remote.RemoteSessionManager.d()) {
                StringBuilder v6_12 = this.c0;
                if (v6_12 != null) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v6_12, 0, 1, 0);
                }
                this.c0 = kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getIO(), 0, new f90(2, 0), 2, 0);
                if ((!tm2.d0()) || (!com.yunke.lib_common.util.SharedManage.INSTANCE.getBoolean("key_call_proxy_any_bind", 0))) {
                    if ((p18) && (!hy.h)) {
                        if (!v5_6.isBleOutbotAudioMode()) {
                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p70.i, p70.h)) || (p70.i.length() <= 0)) {
                                kotlin.Unit v0_37 = kotlin.ranges.RangesKt.c(new kotlin.ranges.IntRange(2000, 4000), kotlin.random.Random.Default);
                            } else {
                                com.yunke.lib_common.util.LogUtil.w("CallingService", "如果来电号码和上一个去电号码一致，则延迟5秒接听");
                                v0_37 = 5000;
                            }
                            kotlinx.coroutines.Job v2_11 = this.b0;
                            if (v2_11 != null) {
                                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v2_11, 0, 1, 0);
                            }
                            this.b0 = kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new g90(v0_37, this, 0), 2, 0);
                            return;
                        } else {
                            if (hy.a == r60.c) {
                                kotlinx.coroutines.Job v2_13 = this.a0;
                                if (v2_13 != null) {
                                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v2_13, 0, 1, 0);
                                }
                                com.yunke.lib_common.util.LogUtil.w("AutoAnswerCoordinator", "startCountdown total=3s");
                                yi.a.setValue(new com.yunke.lib_call.dialer.answer.AutoAnswerCoordinator$State$CountingDown(3, 3));
                                com.yunke.lib_common.util.LogUtil.w("CallingService", "[AutoAnswer] 来电 → 3s 后自动接听（普通模式）");
                                this.a0 = kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getMain(), 0, new fa0(3, this, 0), 2, 0);
                                return;
                            } else {
                                kotlinx.coroutines.Job v2_18 = new StringBuilder("[AutoAnswer] 来电已结束，不启动倒计时 status=");
                                v2_18.append(hy.a);
                                com.yunke.lib_common.util.LogUtil.w("CallingService", v2_18.toString());
                                return;
                            }
                        }
                    } else {
                        if (hy.h) {
                            com.yunke.lib_common.util.LogUtil.w("CallingService", "incomingCall 手动AI接听，跳过 shouldWaiting 立即 accept");
                        }
                        this.f();
                        return;
                    }
                } else {
                    this.f();
                    return;
                }
            } else {
                int v13_1;
                com.yunke.lib_common.util.LogUtil.w("CallingService", "incomingCall  PC远程接管模式，不自动接听，等待PC指令");
                qq0.r("上报来电状态给PC: phone=", p70.i(), "RemoteSessionManager");
                wr4 v12_4 = com.yunke.lib_call.remote.RemoteSessionManager.o;
                if ((v12_4 != null) && (v12_4.length() != 0)) {
                    v13_1 = com.yunke.lib_call.remote.CallState.RINGING.getValue();
                } else {
                    v13_1 = 0;
                }
                com.yunke.lib_call.dialer.answer.AutoAnswerCoordinator$State$CountingDown v4_4 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v4_4 != null) {
                    v4_4.m(com.yunke.lib_call.remote.CallState.RINGING, com.yunke.lib_call.remote.RemoteSessionManager.d(), p70.i(), com.yunke.lib_call.remote.RemoteSessionManager.j, ((Number) com.yunke.lib_call.remote.RemoteSessionManager.d.getValue()).longValue(), com.yunke.lib_call.remote.RemoteSessionManager.c(), v12_4, v13_1, 0, Boolean.valueOf(tm2.Y(0)));
                    return;
                }
            }
        }
        return;
    }

    public final void y(kotlin.jvm.functions.Function0 p9, long p10)
    {
        kotlinx.coroutines.BuildersKt.launch$default(this.c, kotlinx.coroutines.Dispatchers.getIO(), 0, new t80(p10, this, p9, 0), 2, 0);
        return;
    }

    public final void y0(boolean p6)
    {
        String v0_0 = "unknown";
        if (this.P != p6) {
            StringBuilder v1_1;
            StringBuilder v1_10 = Thread.currentThread().getStackTrace();
            if (v1_10.length <= 3) {
                v1_1 = "unknown";
            } else {
                String v2_1 = v1_10[3].getClassName();
                v2_1.getClass();
                String v2_2 = kotlin.text.StringsKt.e0(v2_1, 46);
                String v4_2 = v1_10[3].getMethodName();
                StringBuilder v1_3 = v1_10[3].getLineNumber();
                String v3_1 = new StringBuilder();
                v3_1.append(v2_2);
                v3_1.append(".");
                v3_1.append(v4_2);
                v3_1.append(":");
                v3_1.append(v1_3);
                v1_1 = v3_1.toString();
            }
            StringBuilder v1_6 = kotlin.Result.constructor-impl(v1_1);
            if (!kotlin.Result.isFailure-impl(v1_6)) {
                v0_0 = v1_6;
            }
            ec4.t(s12.o("activeLocalOpeningPlayback: ", this.P, " → ", p6, "  caller="), ((String) v0_0), "CallingService");
            this.P = p6;
        }
        return;
    }

    public final void z(long p10, String p12)
    {
        p12.getClass();
        if (this.p0 != null) {
            ec4.w("delayHangUp: 取消旧延迟挂断任务，保留 isHangUp tips=", p12, "CallingService");
            int v0_3 = this.p0;
            if (v0_3 != 0) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_3, 0, 1, 0);
            }
            this.p0 = 0;
        }
        this.A0 = 0;
        this.p0 = kotlinx.coroutines.BuildersKt.launch$default(this.d, kotlinx.coroutines.Dispatchers.getIO(), 0, new v80(p10, this, p12, 0), 2, 0);
        return;
    }

    public final int z0(String p13)
    {
        float v0_17 = p70.j.getType();
        StringBuilder v1_1 = tm2.E(v0_17);
        String v3_1 = "zh";
        if (v1_1.length() != 0) {
            boolean v2_3 = kotlin.text.StringsKt.g0(v1_1).toLowerCase(java.util.Locale.ROOT);
            v2_3.getClass();
            if (rq3.a.containsKey(v2_3)) {
                v3_1 = v2_3;
            }
        }
        boolean v2_4 = tm2.F(v0_17);
        Float v5 = 0;
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_4, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_4, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode()))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_4, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_4, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_4, com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode())) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_4, com.yunke.module_api.bean.WorkModelEnum.XIAO_LI.getCode())) {
                            float v0_18 = tm2.t(v0_17);
                            if (v0_18 != 0) {
                                float v0_19 = v0_18.getVoiceConfig();
                                if (v0_19 != 0) {
                                    float v0_20 = v0_19.getDoudou();
                                    if (v0_20 != 0) {
                                        v5 = Float.valueOf(v0_20.getSpeechRate());
                                    }
                                }
                            }
                        } else {
                            float v0_22 = tm2.t(v0_17);
                            if (v0_22 != 0) {
                                float v0_23 = v0_22.getVoiceConfig();
                                if (v0_23 != 0) {
                                    float v0_24 = v0_23.getXiaoli();
                                    if (v0_24 != 0) {
                                        v5 = Float.valueOf(v0_24.getSpeechRate());
                                    }
                                }
                            }
                        }
                    } else {
                        float v0_26 = tm2.t(v0_17);
                        if (v0_26 != 0) {
                            float v0_27 = v0_26.getVoiceConfig();
                            if (v0_27 != 0) {
                                float v0_28 = v0_27.getXiaomi();
                                if (v0_28 != 0) {
                                    v5 = Float.valueOf(v0_28.getSpeechRate());
                                }
                            }
                        }
                    }
                } else {
                    float v0_1 = tm2.t(v0_17);
                    if (v0_1 != 0) {
                        float v0_2 = v0_1.getVoiceConfig();
                        if (v0_2 != 0) {
                            float v0_3 = v0_2.getTantan();
                            if (v0_3 != 0) {
                                v5 = Float.valueOf(v0_3.getSpeechRate());
                            }
                        }
                    }
                }
            } else {
                float v0_5 = tm2.t(v0_17);
                if (v0_5 != 0) {
                    float v0_6 = v0_5.getVoiceConfig();
                    if (v0_6 != 0) {
                        float v0_7 = v0_6.getXiaotian();
                        if (v0_7 != 0) {
                            v5 = Float.valueOf(v0_7.getSpeechRate());
                        }
                    }
                }
            }
        } else {
            float v0_9 = tm2.t(v0_17);
            if (v0_9 != 0) {
                float v0_10 = v0_9.getVoiceConfig();
                if (v0_10 != 0) {
                    float v0_11 = v0_10.getByWorkModel(v2_4);
                    if (v0_11 != 0) {
                        v5 = Float.valueOf(v0_11.getSpeechRate());
                    }
                }
            }
        }
        float v0_13 = rq3.a(p13, v3_1, v5);
        long v6 = v0_13.a;
        boolean v2_2 = Math.max(1, ((int) ((999 + v6) / 1000)));
        float v0_14 = v0_13.b;
        int v13_1 = p13.length();
        StringBuilder v1_0 = qq0.m("setCustomerOutTime 语言=", v3_1, " 音色=", v1_1, " 语速=");
        v1_0.append(v5);
        v1_0.append("x 字数=");
        v1_0.append(v0_14);
        v1_0.append(" 文本长度=");
        v1_0.append(v13_1);
        v1_0.append(" => ");
        v1_0.append(v6);
        v1_0.append("ms(");
        v1_0.append(v2_2);
        v1_0.append("s)");
        com.yunke.lib_common.util.LogUtil.w("CallingService", v1_0.toString());
        this.F0 = (0 - v2_2);
        return v2_2;
    }
}
