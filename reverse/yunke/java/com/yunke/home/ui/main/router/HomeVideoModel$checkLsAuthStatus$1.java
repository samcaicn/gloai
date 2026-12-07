package com.yunke.home.ui.main.router;
final class HomeVideoModel$checkLsAuthStatus$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int I$0;
    int I$1;
    int label;
    final synthetic com.yunke.home.ui.main.router.HomeVideoModel this$0;

    public HomeVideoModel$checkLsAuthStatus$1(com.yunke.home.ui.main.router.HomeVideoModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.router.HomeVideoModel$checkLsAuthStatus$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.router.HomeVideoModel$checkLsAuthStatus$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Boolean v1_8;
        int v6_2;
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        Boolean v1_4 = this.label;
        try {
            if (v1_4 == null) {
                kotlin.e.b(p13);
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(500, this) != v0_0) {
                    int v6_1 = com.yunke.api.live.LanSoContext.a;
                    com.android.lib.base.utils.common.SingleLiveData v13_10 = v6_1.o();
                    Boolean v1_5 = v6_1.n();
                    long v7_1 = timber.log.Timber.a;
                    timber.log.Timber$a v8_1 = new StringBuilder();
                    v8_1.append("当前授权状态 - LayerAuth: ");
                    v8_1.append(v13_10);
                    v8_1.append(", GreenAuth: ");
                    v8_1.append(v1_5);
                    String v9_1 = new Object[0];
                    v7_1.a(v8_1.toString(), v9_1);
                    if (v13_10 != null) {
                        if (v1_5 != null) {
                            com.android.lib.base.data.Resource v0_9 = new Object[0];
                            v7_1.k("SDK授权状态正常", v0_9);
                            com.yunke.home.ui.main.router.HomeVideoModel.a(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
                        } else {
                        }
                    }
                    Boolean v1_7 = new Object[0];
                    v7_1.k("检测到授权失效，开始重新初始化SDK...", v1_7);
                    com.yunke.api.live.LanSoContext.m(v6_1, com.yunke.base.YKAppContext.Companion.getContext(), 0, 0, 6, 0);
                    v1_8 = 20;
                    v6_2 = 0;
                    if (v6_2 >= v1_8) {
                        Boolean v1_9 = new Object[0];
                        timber.log.Timber.a.r("SDK授权失败，可能原因：1. 网络连接问题 2. 24小时内重复请求 3. 授权文件问题", v1_9);
                        com.yunke.home.ui.main.router.HomeVideoModel.a(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new Exception("SDK授权失败，请检查网络连接并稍后重试")));
                    } else {
                        this.I$0 = v6_2;
                        this.I$1 = v1_8;
                        this.label = 2;
                        if (kotlinx.coroutines.DelayKt.b(1000, this) == v0_0) {
                            return v0_0;
                        } else {
                            v6_2++;
                            com.android.lib.base.utils.common.SingleLiveData v13_18 = com.yunke.api.live.LanSoContext.a;
                            long v7_3 = v13_18.o();
                            com.android.lib.base.utils.common.SingleLiveData v13_19 = v13_18.n();
                            timber.log.Timber$a v8_4 = timber.log.Timber.a;
                            String v9_4 = new StringBuilder();
                            v9_4.append("等待授权中... (");
                            v9_4.append(v6_2);
                            v9_4.append("/");
                            v9_4.append(v1_8);
                            v9_4.append(") - LayerAuth: ");
                            v9_4.append(v7_3);
                            v9_4.append(", GreenAuth: ");
                            v9_4.append(v13_19);
                            Object[] v10_4 = new Object[0];
                            v8_4.a(v9_4.toString(), v10_4);
                            if ((v7_3 == 0) || (v13_19 == null)) {
                            } else {
                                com.android.lib.base.data.Resource v0_3 = new Object[0];
                                v8_4.k("SDK授权成功", v0_3);
                                com.yunke.home.ui.main.router.HomeVideoModel.a(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
                                this = kotlin.l.a;
                                return this;
                            }
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_4 == 1) {
                    kotlin.e.b(p13);
                } else {
                    if (v1_4 != 2) {
                        kotlin.l v12_4 = new IllegalStateException;
                        v12_4("call to \'resume\' before \'invoke\' with coroutine");
                        throw v12_4;
                    } else {
                        v1_8 = this.I$1;
                        v6_2 = this.I$0;
                        kotlin.e.b(p13);
                    }
                }
            }
        } catch (com.android.lib.base.data.Resource v0_6) {
            com.android.lib.base.utils.common.SingleLiveData v13_8 = v0_6;
            String v2_1 = new Object[0];
            timber.log.Timber.a.t(v13_8, "检查授权状态时发生异常", v2_1);
            com.yunke.home.ui.main.router.HomeVideoModel.a(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v13_8));
        }
        return kotlin.l.a;
    }
}
