package com.yunke.lib_call.manage;
public final class PBAudioManage implements pr1 {
    public com.yunke.lib_call.bridge.LocalPhoneBridge a;
    public com.yunke.phonebridge.IPhoneBridgeInterface b;
    public com.yunke.lib_call.manage.PBAudioManage$mServiceConnectionPhone$1$onServiceConnected$3 c;
    public boolean d;
    public th e;
    public android.content.Context f;
    public final kotlinx.coroutines.CoroutineScope g;
    public volatile u42 h;
    public int i;
    public boolean j;
    public long k;
    public final b83 l;

    public PBAudioManage()
    {
        this.g = ax3.y(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0));
        this.l = new b83(this);
        return;
    }

    public static final void d(com.yunke.lib_call.manage.PBAudioManage p8, int p9, boolean p10, int p11)
    {
        p8.getClass();
        try {
            p8.j();
            Exception v0_1 = p8.b;
        } catch (Exception v0_0) {
            int v1 = p9;
            ec4.w("startPhoneBridgeCustomV2 调用失败，回退旧方法: ", v0_0.getMessage(), "PBAudioManage");
            try {
                p8.i(v1, 0);
            } catch (Exception v0_2) {
                ec4.w("startPhoneBridgeCustom 回退也失败(PB进程可能已死): ", v0_2.getMessage(), "PBAudioManage");
            }
            return;
        }
        if (v0_1 == null) {
            return;
        } else {
            v1 = p9;
            try {
                v0_1.startPhoneBridgeCustomV2(p9, 1, 16000, 16, 3, p11, p10);
                return;
            } catch (Exception v0_0) {
            }
        }
    }

    public final void a(android.content.Context p7, th p8)
    {
        int v8_2;
        p7.getClass();
        p8.getClass();
        this.f = p7;
        this.e = p8;
        boolean v0_0 = 0;
        if (af2.m(p7, "android.permission.CAPTURE_AUDIO_OUTPUT") != 0) {
            com.yunke.lib_common.util.LogUtil.w("PBAudioManage", "未获得 CAPTURE_AUDIO_OUTPUT 权限，使用AIDL PhoneBridge");
            v8_2 = 0;
        } else {
            com.yunke.lib_common.util.LogUtil.i("PBAudioManage", "已获得 CAPTURE_AUDIO_OUTPUT 权限，使用本地PhoneBridge");
            v8_2 = 1;
        }
        com.yunke.lib_common.bean.PhoneBrandEnum v3_0 = com.yunke.lib_common.util.AppUtil.getPhoneType();
        String v4_1 = new StringBuilder("onCreate brand=");
        v4_1.append(v3_0);
        v4_1.append(" useLocal=");
        v4_1.append(v8_2);
        com.yunke.lib_common.util.LogUtil.w("PBAudioManage", v4_1.toString());
        com.yunke.lib_common.bean.PhoneBrandEnum v3_3 = com.yunke.lib_common.bean.PhoneBrandEnum.REALME;
        if ((v3_3 == com.yunke.lib_common.util.AppUtil.getPhoneType()) && (com.yunke.lib_common.util.AppUtil.INSTANCE.isAndroid15OrAbove())) {
            v0_0 = 1;
        }
        StringBuilder v1_1 = new StringBuilder("初始化 pb  判断是否走本地  ");
        v1_1.append(v0_0);
        com.yunke.lib_common.util.LogUtil.w("PBAudioManage", v1_1.toString());
        if ((v3_3 != com.yunke.lib_common.util.AppUtil.getPhoneType()) || (!com.yunke.lib_common.util.AppUtil.INSTANCE.isAndroid15OrAbove())) {
            int v8_5;
            if (v8_2 == 0) {
                v8_5 = 0;
            } else {
                v8_5 = new com.yunke.lib_call.bridge.LocalPhoneBridge(p7);
            }
            this.a = v8_5;
        }
        if (this.a == null) {
            this.e();
        }
        return;
    }

    public final void b(boolean p1)
    {
        this.g(p1);
        return;
    }

    public final void e()
    {
        StringBuilder v2_2 = this.d;
        if ((v2_2 == null) || (this.b == null)) {
            if (v2_2 != null) {
                this.f("initAidlService.rebind");
            }
            String v5_1;
            StringBuilder v2_1 = new android.content.Intent("com.yunke.phonebridge.PHONE_BRIDGE");
            v2_1.setPackage("com.yunke.phonebridge");
            v2_1.putExtra("fromPackage", "com.yunke.aioutbound");
            android.content.Context v3_3 = this.f;
            if (v3_3 == null) {
                v5_1 = 0;
            } else {
                v5_1 = Boolean.valueOf(v3_3.bindService(v2_1, this.l, 1));
            }
            StringBuilder v2_4 = new StringBuilder("绑定 PHONE_BRIDGE Aidl服务  isBound=");
            v2_4.append(v5_1);
            com.yunke.lib_common.util.LogUtil.w("PBAudioManage", v2_4.toString());
            String v5_6 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            String v5_9 = kotlin.Result.exceptionOrNull-impl(v5_6);
            if (v5_9 != null) {
                ec4.n("绑定Aidl服务  异常=", v5_9.getMessage(), "PBAudioManage");
            }
        }
        return;
    }

    public final void f(String p8)
    {
        if (this.d) {
            StringBuilder v5_2 = this.f;
            if (v5_2 != null) {
                v5_2.unbindService(this.l);
            }
            com.yunke.lib_common.util.LogUtil.w("PBAudioManage", "safeUnbindService: ".concat(p8));
            this.d = 0;
            this.b = 0;
            return;
        } else {
            return;
        }
    }

    public final void g(boolean p2)
    {
        try {
            String v0_0 = this.a;
        } catch (com.yunke.phonebridge.IPhoneBridgeInterface v1_1) {
            ec4.w("setAiAmbientPaused 异常: ", v1_1.getMessage(), "PBAudioManage");
            return;
        }
        if (v0_0 == null) {
            com.yunke.phonebridge.IPhoneBridgeInterface v1_3 = this.b;
            if (v1_3 != null) {
                v1_3.setAiAmbientPaused((p2 ^ 1));
            }
            return;
        } else {
            v0_0.d((p2 ^ 1));
            return;
        }
    }

    public final Object h(int p20, int p21, int p22, int p23, int p24, int p25, kotlin.coroutines.jvm.internal.ContinuationImpl p26)
    {
        int v2_1;
        if (!(p26 instanceof com.yunke.lib_call.manage.a)) {
            v2_1 = new com.yunke.lib_call.manage.a(this, p26);
        } else {
            v2_1 = ((com.yunke.lib_call.manage.a) p26);
            Object v3_3 = ((com.yunke.lib_call.manage.a) p26).label;
            if ((v3_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.manage.a) p26).label = (v3_3 - -2147483648);
            }
        }
        int v8_4;
        String v11_2;
        int v12_3;
        int v10_3;
        StringBuilder v4_3;
        int v2_5;
        int v9_4;
        int v13_1;
        String v1_8;
        int v12_1;
        StringBuilder v4_6;
        String v1_2 = v2_1.result;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v4_2 = v2_1.label;
        int v5_0 = 0;
        if (v4_2 == null) {
            String v1_7;
            kotlin.ResultKt.throwOnFailure(v1_2);
            if (this.a == null) {
                v1_7 = 0;
            } else {
                v1_7 = 1;
            }
            StringBuilder v4_5 = ee.o("startCustom sr=", p20, p21, " ch=", " outSr=");
            ax3.B(v4_5, p22, " outCh=", p23, " src=");
            ax3.B(v4_5, p24, " bei=", p25, " ambient=false local=");
            ec4.v(v4_5, v1_7, "PBAudioManage");
            int v10_2 = this.a;
            if (v10_2 == 0) {
                v1_8 = p20;
                v4_6 = p22;
                v8_4 = p23;
                v9_4 = p24;
                v10_3 = p25;
                v11_2 = v2_1;
                v12_3 = 0;
                v13_1 = 0;
                v2_5 = p21;
            } else {
                try {
                    v10_2.e(p20, p21, p22, p23, p24, p25, 0);
                    com.yunke.lib_common.util.LogUtil.w("PBAudioManage", "startCustom -> Local 已启动");
                } catch (Exception v0_14) {
                    ec4.w("startCustom Local 启动异常: ", v0_14.getMessage(), "PBAudioManage");
                }
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            if (v4_2 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v4_3 = v2_1.I$6;
                int v8_5 = v2_1.Z$0;
                int v9_5 = v2_1.I$5;
                int v10_4 = v2_1.I$4;
                String v11_3 = v2_1.I$3;
                v12_1 = v2_1.I$2;
                int v13_2 = v2_1.I$1;
                Object v14_3 = v2_1.I$0;
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = v2_1;
                v2_5 = v13_2;
                v13_1 = v8_5;
                v8_4 = v11_3;
                v10_3 = v9_5;
                v9_4 = v10_4;
                v1_8 = v14_3;
                v12_3 = (v4_3 + 150);
                v4_6 = v12_1;
            }
        }
        Object v14_4 = this.b;
        if ((v14_4 != null) || (v12_3 >= 600)) {
            if (v14_4 != null) {
                try {
                    this.j();
                    String v20_1 = v1_8;
                    int v21_1 = v2_5;
                    int v22_1 = v4_6;
                    int v23_1 = v8_4;
                    int v24_1 = v9_4;
                    int v25_1 = v10_3;
                    Object v19_1 = v14_4;
                    try {
                        v19_1.startPhoneBridgeCustomV2(v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v13_1);
                        Object v3_0 = v19_1;
                        String v1_1 = v20_1;
                        int v2_2 = v21_1;
                        int v12_0 = v22_1;
                        int v8_0 = v23_1;
                        int v9_0 = v24_1;
                        int v10_0 = v25_1;
                        try {
                            com.yunke.lib_common.util.LogUtil.w("PBAudioManage", "startCustom -> AIDL V2 已启动");
                        } catch (Exception v0_1) {
                            Exception v0_3 = v0_1.getMessage();
                            StringBuilder v4_1 = new StringBuilder();
                            v4_1.append("startCustom V2 失败回退 V1: ");
                            v4_1.append(v0_3);
                            com.yunke.lib_common.util.LogUtil.w("PBAudioManage", v4_1.toString());
                            v3_0.startPhoneBridgeCustom(v1_1, v2_2, v12_0, v8_0, v9_0, v10_0);
                            com.yunke.lib_common.util.LogUtil.w("PBAudioManage", "startCustom -> AIDL V1 已启动");
                        }
                        v5_0 = 1;
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_0);
                    } catch (Exception v0_1) {
                        v3_0 = v19_1;
                        v1_1 = v20_1;
                        v2_2 = v21_1;
                        v12_0 = v22_1;
                        v8_0 = v23_1;
                        v9_0 = v24_1;
                        v10_0 = v25_1;
                    }
                } catch (Exception v0_6) {
                    ec4.w("startCustom AIDL 启动异常: ", v0_6.getMessage(), "PBAudioManage");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_0);
                }
            } else {
                Exception v0_10 = new StringBuilder("startCustom AIDL service 仍为空 (waited=");
                v0_10.append(v12_3);
                v0_10.append("ms)");
                com.yunke.lib_common.util.LogUtil.w("PBAudioManage", v0_10.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            v11_2.I$0 = v1_8;
            v11_2.I$1 = v2_5;
            v11_2.I$2 = v4_6;
            v11_2.I$3 = v8_4;
            v11_2.I$4 = v9_4;
            v11_2.I$5 = v10_3;
            v11_2.Z$0 = v13_1;
            v11_2.I$6 = v12_3;
            v11_2.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(150, v11_2) != v3_2) {
                v12_1 = v4_6;
                v4_3 = v12_3;
            } else {
                return v3_2;
            }
        }
    }

    public final void i(int p11, Boolean p12)
    {
        if (this.a == null) {
            com.yunke.lib_common.util.LogUtil.w("PBAudioManage", "startPhoneBridgeCustomV2 phoneBridgeService ==null  赶紧检测一下代码");
        }
        if (p12 == null) {
            this.j();
            com.yunke.phonebridge.IPhoneBridgeInterface v2_1 = this.b;
            if (v2_1 != null) {
                v2_1.startPhoneBridgeCustom(p11, 1, 16000, 16, 3, 3);
            }
        } else {
            com.yunke.phonebridge.IPhoneBridgeInterface v2_0 = this.a;
            if (v2_0 != null) {
                v2_0.e(p11, 1, 16000, 16, 3, 3, p12.booleanValue());
                return;
            }
        }
        return;
    }

    public final void j()
    {
        if (this.a == null) {
            if (this.b == null) {
                com.yunke.lib_common.util.LogUtil.w("PBAudioManage", "stopPhoneBridge：phoneBridgeLocal 与 phoneBridgeService 均为空，无法 stop");
                return;
            } else {
                com.yunke.lib_common.util.LogUtil.w("callingService", "callDisconnected stop aidl phone bridge");
                String v3_1 = this.b;
                if (v3_1 != null) {
                    v3_1.stopPhoneBridge();
                }
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("callingService", "callDisconnected stop local phone bridge");
            String v3_2 = this.a;
            if (v3_2 != null) {
                v3_2.f();
                return;
            }
        }
        return;
    }

    public final void release()
    {
        String v1_0 = this.a;
        if (v1_0 != null) {
            try {
                v1_0.w = 0;
                v1_0.f();
            } catch (String v1_6) {
                ec4.w("release local phone bridge error: ", v1_6.getMessage(), "PBAudioManage");
            }
            this.a = 0;
        }
        try {
            String v1_1 = this.c;
        } catch (String v0_3) {
            ec4.w("unbind phone bridge service error: ", v0_3.getMessage(), "PBAudioManage");
            this.b = 0;
            return;
        }
        if (v1_1 != null) {
            StringBuilder v4_1 = this.b;
            if (v4_1 != null) {
                try {
                    v4_1.unregisterCallback(v1_1);
                    com.yunke.lib_common.util.LogUtil.w("PBAudioManage", "release: 已注销音频回调");
                } catch (String v1_3) {
                    String v1_4 = v1_3.getMessage();
                    StringBuilder v4_3 = new StringBuilder("release: 注销回调失败(可忽略): ");
                    v4_3.append(v1_4);
                    com.yunke.lib_common.util.LogUtil.w("PBAudioManage", v4_3.toString());
                }
            }
        }
        this.c = 0;
        this.e = 0;
        if (!this.d) {
            this.b = 0;
            return;
        } else {
            this.f("release");
            this.b = 0;
            return;
        }
    }

    public final void sendAudioData(byte[] p9)
    {
        p9.getClass();
        int v0_7;
        int v0_2 = this.h;
        if (v0_2 == 0) {
            v0_7 = p9;
        } else {
            v0_7 = v0_2.a(p9);
        }
        kotlinx.coroutines.CoroutineScope v2_2 = this.a;
        if (v2_2 == null) {
            kotlinx.coroutines.CoroutineScope v2_3 = this.b;
            if (v2_3 != null) {
                v2_3.sendAudioData(v0_7);
            }
            if (this.b == null) {
                com.yunke.lib_common.util.LogUtil.w("PBAudioManage", "phoneBridge 是空的，尝试重新绑定");
                kotlinx.coroutines.CoroutineScope v2_0 = System.currentTimeMillis();
                if ((v2_0 - this.k) > 3000) {
                    this.k = v2_0;
                    com.yunke.lib_common.util.LogUtil.w("PBAudioManage", "phoneBridge 是空的，尝试重新绑定     initAidlService()");
                    kotlinx.coroutines.BuildersKt.launch$default(this.g, kotlinx.coroutines.Dispatchers.getMain(), 0, new c83(this, 0), 2, 0);
                }
            }
        } else {
            v2_2.c(v0_7);
        }
        j35.f(p9);
        return;
    }

    public final void start()
    {
        this.j = 0;
        this.i = 0;
        kotlinx.coroutines.BuildersKt.launch$default(this.g, 0, 0, new d83(this, 0), 3, 0);
        return;
    }

    public final void stop()
    {
        this.j();
        return;
    }
}
