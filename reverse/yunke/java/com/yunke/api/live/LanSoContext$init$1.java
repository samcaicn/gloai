package com.yunke.api.live;
final class LanSoContext$init$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.app.Application $application;
    final synthetic boolean $force;
    final synthetic boolean $regWhenNetwork;
    int label;

    public LanSoContext$init$1(boolean p1, android.app.Application p2, boolean p3, kotlin.coroutines.c p4)
    {
        this.$force = p1;
        this.$application = p2;
        this.$regWhenNetwork = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.api.live.LanSoContext$init$1(this.$force, this.$application, this.$regWhenNetwork, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.api.live.LanSoContext$init$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p15)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.LanSoContext v1_4 = this.label;
        try {
            if (v1_4 == null) {
                kotlin.e.b(p15);
                if ((!com.yunke.api.live.LanSoContext.b().get()) || (this.$force)) {
                    if (!com.yunke.api.live.LanSoContext.f().get()) {
                        if (com.yunke.api.live.LanSoContext.b().get()) {
                            if (!com.android.sdk.net.NetContext.Companion.get().isConnected()) {
                                if ((this.$regWhenNetwork) && ((!com.yunke.api.live.LanSoContext.b().get()) && (com.yunke.api.live.LanSoContext.d().compareAndSet(0, 1)))) {
                                    com.yunke.api.live.LanSoContext.i(com.yunke.api.live.LanSoContext.a, this.$application);
                                }
                            } else {
                                if (com.yunke.api.live.LanSoContext.f().compareAndSet(0, 1)) {
                                    com.yunke.api.live.LanSoContext v1_0 = this.$application;
                                    boolean v2_0 = this.$force;
                                    this.label = 2;
                                    this = com.yunke.api.live.LanSoContext.h(com.yunke.api.live.LanSoContext.a, v1_0, v2_0, this);
                                    if (this != v0_0) {
                                        com.yunke.api.live.LanSoContext.f().set(0);
                                    } else {
                                        return v0_0;
                                    }
                                } else {
                                    String v15_12 = new Object[0];
                                    timber.log.Timber.a.v("LanSo").r("SDK正在初始化中，跳过重复请求", v15_12);
                                    return kotlin.l.a;
                                }
                            }
                        } else {
                            boolean v8_0 = System.currentTimeMillis();
                            long v10_0 = com.yunke.api.live.LanSoContext.c().get();
                            if ((this.$force) || (v10_0 <= 0)) {
                            } else {
                                boolean v8_1 = (v8_0 - v10_0);
                                if (v8_1 >= 3600000) {
                                } else {
                                    long v10_2 = (3600000 - v8_1);
                                    String v15_27 = timber.log.Timber.a;
                                    com.yunke.api.live.LanSoContext v1_5 = v15_27.v("LanSo");
                                    boolean v8_4 = (v10_2 / ((long) 1000));
                                    StringBuilder v12_2 = new StringBuilder();
                                    v12_2.append("距离上次初始化时间过短，剩余等待时间: ");
                                    v12_2.append(v8_4);
                                    v12_2.append("秒");
                                    Object[] v9 = new Object[0];
                                    v1_5.r(v12_2.toString(), v9);
                                    com.yunke.api.live.LanSoContext v1_6 = com.yunke.api.live.LanSoContext.a;
                                    if ((!v1_6.o()) || (!v1_6.n())) {
                                        this.label = 1;
                                        if (kotlinx.coroutines.DelayKt.b(v10_2, this) != v0_0) {
                                        }
                                    } else {
                                        Object[] v0_1 = new Object[0];
                                        v15_27.v("LanSo").k("SDK已授权成功，无需重新初始化", v0_1);
                                        com.yunke.api.live.LanSoContext.g(v1_6);
                                        return kotlin.l.a;
                                    }
                                }
                            }
                        }
                    } else {
                        String v15_30 = new Object[0];
                        timber.log.Timber.a.v("LanSo").r("SDK正在初始化中，跳过重复请求", v15_30);
                        return kotlin.l.a;
                    }
                } else {
                    Object[] v0_2 = new Object[0];
                    timber.log.Timber.a.v("LanSo").k("SDK已在本次应用运行期间初始化成功，跳过重复初始化", v0_2);
                    return kotlin.l.a;
                }
            } else {
                if (v1_4 == 1) {
                    kotlin.e.b(p15);
                } else {
                    if (v1_4 == 2) {
                        kotlin.e.b(p15);
                    } else {
                        if (v1_4 != 3) {
                            kotlin.l v14_6 = new IllegalStateException;
                            v14_6("call to \'resume\' before \'invoke\' with coroutine");
                            throw v14_6;
                        } else {
                            kotlin.e.b(p15);
                        }
                    }
                }
            }
        } catch (String v15_13) {
            Object[] v4_0 = new Object[0];
            timber.log.Timber.a.v("LanSo").f(v15_13, "SDK初始化过程中发生异常", v4_0);
            com.yunke.api.live.LanSoContext v1_3 = this.$application;
            boolean v2_2 = this.$regWhenNetwork;
            this.label = 3;
            if (com.yunke.api.live.LanSoContext.e(com.yunke.api.live.LanSoContext.a, v1_3, v2_2, this) != v0_0) {
            }
        } catch (kotlin.l v14_7) {
            com.yunke.api.live.LanSoContext.f().set(0);
            throw v14_7;
        }
        return kotlin.l.a;
    }
}
