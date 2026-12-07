package com.yunke.api.home;
final class UserConfigSyncManager$pullAndApply$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public UserConfigSyncManager$pullAndApply$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.api.home.UserConfigSyncManager$pullAndApply$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.api.home.UserConfigSyncManager$pullAndApply$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p7);
            if (com.yunke.api.home.UserConfigSyncManager.d(com.yunke.api.home.UserConfigSyncManager.a)) {
                timber.log.Timber$b v7_2 = new com.yunke.api.home.UserConfigSyncManager$pullAndApply$2$response$1(0);
                this.label = 1;
                p7 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v7_2, this, 1, 0);
                if (p7 == v0_0) {
                    return v0_0;
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v1_2 != 1) {
                kotlin.l v6_4 = new IllegalStateException;
                v6_4("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_4;
            } else {
                kotlin.e.b(p7);
            }
        }
        if (((com.yunke.base.model.UserConfigsResponse) p7) != null) {
            kotlin.l v6_5 = ((com.yunke.base.model.UserConfigsResponse) p7).getConfigs();
            if (v6_5 != null) {
                Object[] v0_3 = new java.util.LinkedHashMap(kotlin.ranges.a.d(kotlin.collections.d0.e(kotlin.collections.p.t(v6_5, 10)), 16));
                timber.log.Timber$b v7_9 = v6_5.iterator();
                while (v7_9.hasNext()) {
                    String v1_0 = v7_9.next();
                    v0_3.put(((com.yunke.base.model.UserConfigRemoteItem) v1_0).getKey(), v1_0);
                }
                timber.log.Timber$b v7_12 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager();
                String v1_5 = com.yunke.api.home.UserConfigSyncManager.c().iterator();
                while (v1_5.hasNext()) {
                    com.yunke.api.home.UserConfigSyncManager$a v2_6 = ((com.yunke.api.home.UserConfigSyncManager$a) v1_5.next());
                    String v3_2 = ((com.yunke.base.model.UserConfigRemoteItem) v0_3.get(v2_6.b()));
                    if (v3_2 != null) {
                        String v3_3 = v3_2.getValue();
                        if (v3_3 != null) {
                            y.d v4_1;
                            if (v2_6.d() != com.yunke.api.home.UserConfigSyncManager$Store.COMMON) {
                                v4_1 = v7_12.h();
                            } else {
                                v4_1 = v7_12.c();
                            }
                            com.yunke.api.home.UserConfigSyncManager.a(com.yunke.api.home.UserConfigSyncManager.a, v4_1, v2_6, v3_3);
                        }
                    }
                }
                timber.log.Timber$b v7_15 = timber.log.Timber.a.v("UserConfigSync");
                kotlin.l v6_6 = v6_5.size();
                Object[] v0_6 = new StringBuilder();
                v0_6.append("拉取用户配置成功，共 ");
                v0_6.append(v6_6);
                v0_6.append(" 项");
                Object[] v0_8 = new Object[0];
                v7_15.k(v0_6.toString(), v0_8);
                return kotlin.l.a;
            } else {
                return kotlin.l.a;
            }
        } else {
            return kotlin.l.a;
        }
    }
}
