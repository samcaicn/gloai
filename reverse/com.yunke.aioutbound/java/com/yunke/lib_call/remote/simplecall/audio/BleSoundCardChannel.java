package com.yunke.lib_call.remote.simplecall.audio;
public final class BleSoundCardChannel implements x74 {
    public wq a;
    public final h2 b;

    public BleSoundCardChannel()
    {
        this.b = new h2(this, 19);
        return;
    }

    public final void a(byte[] p1)
    {
        p1.getClass();
        wq v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.a(p1);
        }
        return;
    }

    public final void b(android.content.Context p3)
    {
        wq v3_1 = wq.u.m(p3);
        v3_1.c();
        v3_1.d.add(this.b);
        this.a = v3_1;
        return;
    }

    public final Object c(kotlin.coroutines.jvm.internal.ContinuationImpl p11)
    {
        com.yunke.lib_call.remote.simplecall.audio.a v0_2;
        if (!(p11 instanceof com.yunke.lib_call.remote.simplecall.audio.a)) {
            v0_2 = new com.yunke.lib_call.remote.simplecall.audio.a(this, p11);
        } else {
            v0_2 = ((com.yunke.lib_call.remote.simplecall.audio.a) p11);
            Object v1_2 = ((com.yunke.lib_call.remote.simplecall.audio.a) p11).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.remote.simplecall.audio.a) p11).label = (v1_2 - -2147483648);
            }
        }
        boolean v2_4;
        wq v7_0;
        boolean v2_1;
        Boolean v10_4;
        Boolean v10_7;
        Object v11_2 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_2.label;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v11_2);
            Boolean v10_1 = this.a;
            if (v10_1 != null) {
                Object v11_3 = v10_1.b;
                if ((v11_3 != null) && (v11_3.a.Q() == 1)) {
                    Object v11_6 = v10_1.b;
                    if ((v11_6 != null) && (v11_6.a.M == 1)) {
                        v2_1 = v10_1;
                        v10_4 = 0;
                        if ((v2_1.f) || (v10_4 >= 1500)) {
                            if (v2_1.f) {
                                if (v2_1.f) {
                                    v2_1.g(1);
                                    com.yunke.lib_common.util.LogUtil.w("BleSoundCardChannel", "BLE channel 启动完成 (streamStarted=true, inCall=true)");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                } else {
                                    com.yunke.lib_common.util.LogUtil.w("BleSoundCardChannel", "BLE stream 未能在超时内启动");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                                v2_1.i();
                                v7_0 = v2_1;
                                v2_4 = v10_4;
                                v10_7 = 0;
                                if ((v7_0.f) || (v10_7 >= 500)) {
                                    v2_1 = v7_0;
                                } else {
                                    v0_2.L$0 = v7_0;
                                    v0_2.I$0 = v2_4;
                                    v0_2.I$1 = v10_7;
                                    v0_2.label = 2;
                                    if (kotlinx.coroutines.DelayKt.delay(50, v0_2) == v1_1) {
                                    }
                                }
                            }
                        } else {
                            v0_2.L$0 = v2_1;
                            v0_2.I$0 = v10_4;
                            v0_2.label = 1;
                            if (kotlinx.coroutines.DelayKt.delay(100, v0_2) == v1_1) {
                            }
                        }
                        return v1_1;
                    }
                }
                com.yunke.lib_common.util.LogUtil.w("BleSoundCardChannel", "云客 AI 声卡未连接或未认证，通道不可用");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                com.yunke.lib_common.util.LogUtil.w("BleSoundCardChannel", "start() 但 helper 未初始化");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v2_0 == 1) {
                v10_4 = v0_2.I$0;
                v2_1 = ((wq) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v11_2);
                v10_4 += 100;
            } else {
                if (v2_0 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v10_7 = v0_2.I$1;
                    v2_4 = v0_2.I$0;
                    v7_0 = ((wq) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v11_2);
                    do {
                        v10_7 += 50;
                    } while(kotlinx.coroutines.DelayKt.delay(50, v0_2) == v1_1);
                }
            }
        }
        return v1_1;
    }

    public final void release()
    {
        wq v0 = this.a;
        try {
            if (v0 != null) {
                this.a = 0;
                v0.d.remove(this.b);
                v0.g(0);
                v0.k();
            }
        } catch (Exception) {
        }
        return;
    }
}
