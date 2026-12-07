package com.yunke.home.data.checker;
final class FinalChecker$processChecker$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    final synthetic com.yunke.home.data.checker.FinalChecker this$0;

    public FinalChecker$processChecker$2(com.yunke.home.data.checker.FinalChecker p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.home.data.checker.FinalChecker$processChecker$2 v0_1 = new com.yunke.home.data.checker.FinalChecker$processChecker$2(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.checker.FinalChecker$processChecker$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p20)
    {
        boolean v2_5;
        Object v4_0;
        boolean v2_2;
        boolean v2_12;
        boolean v10_0;
        boolean v10_1;
        Object v11_7;
        int v5_0;
        boolean v2_0;
        int v5_4;
        Object v11_1;
        int v5_11;
        String v1_0 = kotlin.coroutines.intrinsics.a.e();
        switch (this.label) {
            case 0:
                kotlin.e.b(p20);
                boolean v2_34 = ((kotlinx.coroutines.flow.d) this.L$0);
                if (com.yunke.home.data.checker.FinalChecker.i(this.this$0).isLiveTask()) {
                    boolean v10_15 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
                    int v13_9 = new Object[0];
                    timber.log.Timber.a.a("FinalChecker: restart :live process before final checks", v13_9);
                    Object v11_11 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.this$0.c(), "正在重启直播进程...");
                    this.L$0 = v2_34;
                    this.L$1 = v10_15;
                    this.label = 2;
                    if (v2_34.emit(v11_11, this) != v1_0) {
                        v10_0 = v2_34;
                        v2_0 = v10_15;
                        this.L$0 = v10_0;
                        this.L$1 = v2_0;
                        this.label = 3;
                        v11_1 = v2_0.restartLiveProcess(this);
                        if (v11_1 != v1_0) {
                            if (((Boolean) v11_1).booleanValue()) {
                                Object v11_5 = kotlin.time.c.t(300, kotlin.time.DurationUnit.MILLISECONDS);
                                this.L$0 = v10_0;
                                this.L$1 = v2_0;
                                this.label = 5;
                                if (kotlinx.coroutines.DelayKt.c(v11_5, this) != v1_0) {
                                    v11_7 = v10_0;
                                    v10_1 = v2_0;
                                    v2_2 = com.yunke.home.data.checker.FinalChecker.k(this.this$0);
                                    if (!v2_2) {
                                        v4_0 = v11_7;
                                        if ((!v2_2) || (!com.yunke.home.data.checker.FinalChecker.j(this.this$0))) {
                                            boolean v2_17 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "直播进程准备就绪(远控需重新连接)");
                                            this.L$0 = 0;
                                            this.L$1 = 0;
                                            this.label = 16;
                                            if (v4_0.emit(v2_17, this) != v1_0) {
                                                return kotlin.l.a;
                                            } else {
                                                return v1_0;
                                            }
                                        } else {
                                            boolean v2_9 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.this$0.c(), "正在初始化抠绿授权...");
                                            this.L$0 = v4_0;
                                            this.L$1 = v10_1;
                                            this.label = 11;
                                            if (v4_0.emit(v2_9, this) != v1_0) {
                                                v2_12 = v10_1;
                                                int v5_10 = this.this$0;
                                                this.L$0 = v4_0;
                                                this.L$1 = v2_12;
                                                this.label = 12;
                                                v5_11 = com.yunke.home.data.checker.FinalChecker.h(v5_10, 1, this);
                                                if (v5_11 != v1_0) {
                                                    if (((Boolean) v5_11).booleanValue()) {
                                                        int v5_14 = this.this$0;
                                                        com.yunke.home.data.checker.FinalChecker$processChecker$2$3 v6_1 = new com.yunke.home.data.checker.FinalChecker$processChecker$2$3(v2_12);
                                                        String v8_3 = new com.yunke.home.data.checker.FinalChecker$processChecker$2$4(v2_12);
                                                        this.L$0 = v4_0;
                                                        this.L$1 = 0;
                                                        this.label = 14;
                                                        v2_5 = com.yunke.home.data.checker.FinalChecker.l(v5_14, v6_1, v8_3, this);
                                                        if (v2_5 != v1_0) {
                                                            if (((Boolean) v2_5).booleanValue()) {
                                                            } else {
                                                                boolean v2_19 = com.yunke.home.model.vo.LiveCheckVO.Companion.error(this.this$0.c(), "抠绿初始化失败，请确保网络正常后重试", 3);
                                                                this.L$0 = 0;
                                                                this.label = 15;
                                                                if (v4_0.emit(v2_19, this) != v1_0) {
                                                                    return kotlin.l.a;
                                                                } else {
                                                                    return v1_0;
                                                                }
                                                            }
                                                        } else {
                                                            return v1_0;
                                                        }
                                                    } else {
                                                        boolean v2_22 = com.yunke.home.model.vo.LiveCheckVO.Companion.error(this.this$0.c(), "抠绿初始化失败，请确保网络正常后重试", 3);
                                                        this.L$0 = 0;
                                                        this.L$1 = 0;
                                                        this.label = 13;
                                                        if (v4_0.emit(v2_22, this) != v1_0) {
                                                            return kotlin.l.a;
                                                        } else {
                                                            return v1_0;
                                                        }
                                                    }
                                                } else {
                                                    return v1_0;
                                                }
                                            } else {
                                                return v1_0;
                                            }
                                        }
                                    } else {
                                        Object v12_1 = com.yunke.home.model.vo.LiveCheckVO.Companion.loading(this.this$0.c(), "正在初始化图层授权...");
                                        this.L$0 = v11_7;
                                        this.L$1 = v10_1;
                                        this.Z$0 = v2_2;
                                        this.label = 6;
                                        if (v11_7.emit(v12_1, this) != v1_0) {
                                            Object v12_3 = this.this$0;
                                            this.L$0 = v11_7;
                                            this.L$1 = v10_1;
                                            this.Z$0 = v2_2;
                                            this.label = 7;
                                            v5_0 = com.yunke.home.data.checker.FinalChecker.h(v12_3, 0, this);
                                            if (v5_0 != v1_0) {
                                                if (((Boolean) v5_0).booleanValue()) {
                                                    int v5_3 = this.this$0;
                                                    Object v12_5 = new com.yunke.home.data.checker.FinalChecker$processChecker$2$1(v10_1);
                                                    int v13_7 = new com.yunke.home.data.checker.FinalChecker$processChecker$2$2(v10_1);
                                                    this.L$0 = v11_7;
                                                    this.L$1 = v10_1;
                                                    this.Z$0 = v2_2;
                                                    this.label = 9;
                                                    v5_4 = com.yunke.home.data.checker.FinalChecker.l(v5_3, v12_5, v13_7, this);
                                                    if (v5_4 != v1_0) {
                                                        if (((Boolean) v5_4).booleanValue()) {
                                                        } else {
                                                            boolean v2_24 = com.yunke.home.model.vo.LiveCheckVO.Companion.error(this.this$0.c(), "图层初始化失败，请确保网络正常后重试", 2);
                                                            this.L$0 = 0;
                                                            this.L$1 = 0;
                                                            this.label = 10;
                                                            if (v11_7.emit(v2_24, this) != v1_0) {
                                                                return kotlin.l.a;
                                                            } else {
                                                                return v1_0;
                                                            }
                                                        }
                                                    } else {
                                                        return v1_0;
                                                    }
                                                } else {
                                                    boolean v2_26 = com.yunke.home.model.vo.LiveCheckVO.Companion.error(this.this$0.c(), "图层初始化失败，请确保网络正常后重试", 2);
                                                    this.L$0 = 0;
                                                    this.L$1 = 0;
                                                    this.label = 8;
                                                    if (v11_7.emit(v2_26, this) != v1_0) {
                                                        return kotlin.l.a;
                                                    } else {
                                                        return v1_0;
                                                    }
                                                }
                                            } else {
                                                return v1_0;
                                            }
                                        } else {
                                            return v1_0;
                                        }
                                    }
                                } else {
                                    return v1_0;
                                }
                            } else {
                                boolean v2_29 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, this.this$0.c(), "直播进程启动失败，请稍后重试", 0, 4, 0);
                                this.L$0 = 0;
                                this.L$1 = 0;
                                this.label = 4;
                                if (v10_0.emit(v2_29, this) != v1_0) {
                                    return kotlin.l.a;
                                } else {
                                    return v1_0;
                                }
                            }
                        } else {
                            return v1_0;
                        }
                    } else {
                        return v1_0;
                    }
                } else {
                    int v3_13 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "直播进程准备就绪");
                    this.label = 1;
                    if (v2_34.emit(v3_13, this) != v1_0) {
                    } else {
                        return v1_0;
                    }
                }
            case 1:
                kotlin.e.b(p20);
                break;
            case 2:
                v2_0 = ((com.yunke.api.live.LiveService) this.L$1);
                v10_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p20);
                break;
            case 3:
                v2_0 = ((com.yunke.api.live.LiveService) this.L$1);
                v10_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p20);
                v11_1 = p20;
                break;
            case 4:
                kotlin.e.b(p20);
                return kotlin.l.a;
            case 5:
                v2_0 = ((com.yunke.api.live.LiveService) this.L$1);
                v10_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p20);
                break;
            case 6:
                v2_2 = this.Z$0;
                v10_1 = ((com.yunke.api.live.LiveService) this.L$1);
                v11_7 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p20);
                break;
            case 7:
                v2_2 = this.Z$0;
                int v5_24 = ((com.yunke.api.live.LiveService) this.L$1);
                boolean v10_5 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p20);
                v11_7 = v10_5;
                v10_1 = v5_24;
                v5_0 = p20;
                break;
            case 8:
                kotlin.e.b(p20);
                return kotlin.l.a;
            case 9:
                v2_2 = this.Z$0;
                int v5_22 = ((com.yunke.api.live.LiveService) this.L$1);
                boolean v10_3 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p20);
                v11_7 = v10_3;
                v10_1 = v5_22;
                v5_4 = p20;
                break;
            case 10:
                kotlin.e.b(p20);
                return kotlin.l.a;
            case 11:
                v2_12 = ((com.yunke.api.live.LiveService) this.L$1);
                v4_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p20);
                break;
            case 12:
                v2_12 = ((com.yunke.api.live.LiveService) this.L$1);
                v4_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p20);
                v5_11 = p20;
                break;
            case 13:
                kotlin.e.b(p20);
                return kotlin.l.a;
            case 14:
                boolean v2_4 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p20);
                v4_0 = v2_4;
                v2_5 = p20;
                break;
            case 15:
                kotlin.e.b(p20);
                return kotlin.l.a;
            case 16:
                kotlin.e.b(p20);
                return kotlin.l.a;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.l.a;
    }
}
