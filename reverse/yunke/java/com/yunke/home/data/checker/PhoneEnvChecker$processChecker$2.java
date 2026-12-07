package com.yunke.home.data.checker;
final class PhoneEnvChecker$processChecker$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.content.Context $context;
    long J$0;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.data.checker.PhoneEnvChecker this$0;

    public PhoneEnvChecker$processChecker$2(android.content.Context p1, com.yunke.home.data.checker.PhoneEnvChecker p2, kotlin.coroutines.c p3)
    {
        this.$context = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        com.yunke.home.data.checker.PhoneEnvChecker$processChecker$2 v0_1 = new com.yunke.home.data.checker.PhoneEnvChecker$processChecker$2(this.$context, this.this$0, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.checker.PhoneEnvChecker$processChecker$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p18)
    {
        try {
            com.yunke.base.utils.l v5_1;
            com.yunke.base.utils.l v7_1;
            com.yunke.base.utils.l v5_2;
            Object v0_20;
            int v9_2;
            Object v0_4;
            com.yunke.base.utils.l v7_0;
            Object v2 = kotlin.coroutines.intrinsics.a.e();
            switch (this.label) {
                case 0:
                    kotlin.e.b(p18);
                    v0_20 = ((kotlinx.coroutines.flow.d) this.L$0);
                    int v9_3 = new Object[0];
                    timber.log.Timber.a.a("sendRpaState true", v9_3);
                    com.yunke.api.live.g.a.b(1);
                    com.yunke.api.live.LiveBroadcastUtil.a.b(1);
                    v7_1 = System.currentTimeMillis();
                    if (a3.i.a.a(this.$context) >= 15) {
                        this.L$0 = v0_20;
                        this.J$0 = v7_1;
                        this.label = 2;
                        v9_2 = com.yunke.base.data.b.a.a(this);
                        if (v9_2 != v2) {
                            com.yunke.base.utils.l v10_0 = v0_20;
                            int v9_7 = ((String) v9_2);
                            if (v9_7 == 0) {
                                v5_2 = v7_1;
                                v0_4 = v10_0;
                                com.yunke.base.utils.l v7_2 = com.yunke.base.utils.l.a;
                                if (!v7_2.b()) {
                                    if (!com.yunke.home.data.checker.PhoneEnvChecker.h(this.this$0).isLiveTask()) {
                                        com.yunke.base.utils.l v5_4 = ((v5_2 + ((long) 500)) - System.currentTimeMillis());
                                        if (v5_4 <= 0) {
                                            Object v3_22 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "手机环境准备就绪");
                                            this.L$0 = 0;
                                            this.label = 9;
                                            if (v0_4.emit(v3_22, this) != v2) {
                                                return kotlin.l.a;
                                            } else {
                                                return v2;
                                            }
                                        } else {
                                            this.L$0 = v0_4;
                                            this.label = 8;
                                            if (kotlinx.coroutines.DelayKt.b(v5_4, this) != v2) {
                                            } else {
                                                return v2;
                                            }
                                        }
                                    } else {
                                        Object v3_6 = com.yunke.base.YKAppContext.Companion;
                                        if (com.android.lib.base.utils.a.g(v3_6.getContext(), i2.a.a.a(v3_6.getContext()))) {
                                        } else {
                                            com.yunke.base.utils.WorkPhonePermissionsUtil.a.b();
                                            this.L$0 = v0_4;
                                            this.J$0 = v5_2;
                                            this.label = 6;
                                            if (kotlinx.coroutines.DelayKt.b(2000, this) != v2) {
                                                Object v3_13 = com.yunke.base.YKAppContext.Companion;
                                                if (com.android.lib.base.utils.a.g(v3_13.getContext(), i2.a.a.a(v3_13.getContext()))) {
                                                } else {
                                                    Object v3_24 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, this.this$0.c(), "无障碍服务开启失败，请手动开启", 0, 4, 0);
                                                    this.L$0 = 0;
                                                    this.label = 7;
                                                    if (v0_4.emit(v3_24, this) != v2) {
                                                        return kotlin.l.a;
                                                    } else {
                                                        return v2;
                                                    }
                                                }
                                            } else {
                                                return v2;
                                            }
                                        }
                                    }
                                } else {
                                    v7_2.a();
                                    this.L$0 = v0_4;
                                    this.J$0 = v5_2;
                                    this.label = 4;
                                    if (kotlinx.coroutines.DelayKt.b(1000, this) != v2) {
                                        if (!com.yunke.base.utils.l.a.c(this.$context)) {
                                        } else {
                                            Object v3_26 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, this.this$0.c(), "屏幕未解锁，请不要设置密码/指纹/人脸，以便自动解锁", 0, 4, 0);
                                            this.L$0 = 0;
                                            this.label = 5;
                                            if (v0_4.emit(v3_26, this) != v2) {
                                                return kotlin.l.a;
                                            } else {
                                                return v2;
                                            }
                                        }
                                    } else {
                                        return v2;
                                    }
                                }
                            } else {
                                Object v0_22 = this.this$0;
                                try {
                                    int v9_10 = new org.json.JSONObject(new org.json.JSONObject(v9_7).optString("common_config")).optInt("camera");
                                    timber.log.Timber$a v11_7 = timber.log.Timber.a;
                                    String v12_5 = new StringBuilder();
                                    v12_5.append("camera:");
                                    v12_5.append(v9_10);
                                    Object[] v13_2 = new Object[0];
                                    v11_7.a(v12_5.toString(), v13_2);
                                } catch (Object v0_3) {
                                    v5_1 = v7_1;
                                    v7_0 = v10_0;
                                    timber.log.Timber.a.s(v0_3);
                                    v10_0 = v7_0;
                                    v7_1 = v5_1;
                                }
                                if (v9_10 != 1) {
                                } else {
                                    com.yunke.base.utils.l v5_8 = new Object[0];
                                    v11_7.a("摄像头禁用", v5_8);
                                    Object v0_24 = com.yunke.home.model.vo.LiveCheckVO.Companion.error(v0_22.c(), "摄像头被禁用，请到管理后台开启", 4);
                                    this.L$0 = v10_0;
                                    this.J$0 = v7_1;
                                    this.label = 3;
                                    if (v10_0.emit(v0_24, this) != v2) {
                                        v5_1 = v7_1;
                                        v7_0 = v10_0;
                                        return kotlin.l.a;
                                    } else {
                                        return v2;
                                    }
                                }
                            }
                        } else {
                            return v2;
                        }
                    } else {
                        Object v3_28 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, this.this$0.c(), "手机电量过低", 0, 4, 0);
                        this.label = 1;
                        if (v0_20.emit(v3_28, this) != v2) {
                        } else {
                            return v2;
                        }
                    }
                case 1:
                    kotlin.e.b(p18);
                    break;
                case 2:
                    v7_1 = this.J$0;
                    v0_20 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p18);
                    v9_2 = p18;
                    break;
                case 3:
                    v5_1 = this.J$0;
                    v7_0 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p18);
                    return kotlin.l.a;
                case 4:
                    v5_2 = this.J$0;
                    v0_4 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p18);
                    break;
                case 5:
                    kotlin.e.b(p18);
                    return kotlin.l.a;
                case 6:
                    v5_2 = this.J$0;
                    v0_4 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p18);
                    break;
                case 7:
                    kotlin.e.b(p18);
                    return kotlin.l.a;
                case 8:
                    v0_4 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p18);
                    break;
                case 9:
                    kotlin.e.b(p18);
                    return kotlin.l.a;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Object v0_3) {
        }
        return kotlin.l.a;
    }
}
