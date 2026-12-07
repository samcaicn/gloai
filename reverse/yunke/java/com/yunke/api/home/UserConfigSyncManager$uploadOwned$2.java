package com.yunke.api.home;
final class UserConfigSyncManager$uploadOwned$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.home.UserConfigSyncManager$Owner $owner;
    private synthetic Object L$0;
    Object L$1;
    int label;

    public UserConfigSyncManager$uploadOwned$2(com.yunke.api.home.UserConfigSyncManager$Owner p1, kotlin.coroutines.c p2)
    {
        this.$owner = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.api.home.UserConfigSyncManager$uploadOwned$2 v0_1 = new com.yunke.api.home.UserConfigSyncManager$uploadOwned$2(this.$owner, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.api.home.UserConfigSyncManager$uploadOwned$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        java.util.ArrayList v0_5;
        java.util.ArrayList v0_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.ArrayList v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p12);
            Object v12_4 = ((kotlinx.coroutines.m0) this.L$0);
            if (com.yunke.api.home.UserConfigSyncManager.d(com.yunke.api.home.UserConfigSyncManager.a)) {
                java.util.ArrayList v1_1 = com.yunke.api.home.UserConfigSyncManager.c();
                com.yunke.api.home.UserConfigSyncManager$uploadOwned$2$1 v3_0 = this.$owner;
                int v4_1 = new java.util.ArrayList();
                java.util.ArrayList v1_2 = v1_1.iterator();
                while (v1_2.hasNext()) {
                    int v5_2 = v1_2.next();
                    if (((com.yunke.api.home.UserConfigSyncManager$a) v5_2).c() == v3_0) {
                        v4_1.add(v5_2);
                    }
                }
                java.util.ArrayList v1_5 = new java.util.ArrayList(kotlin.collections.p.t(v4_1, 10));
                com.yunke.api.home.UserConfigSyncManager$uploadOwned$2$1 v3_3 = v4_1.size();
                int v5_1 = 0;
                while (v5_1 < v3_3) {
                    y.d v7_3;
                    String v6_0 = v4_1.get(v5_1);
                    v5_1++;
                    String v6_1 = ((com.yunke.api.home.UserConfigSyncManager$a) v6_0);
                    y.d v7_2 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager();
                    if (v6_1.d() != com.yunke.api.home.UserConfigSyncManager$Store.COMMON) {
                        v7_3 = v7_2.h();
                    } else {
                        v7_3 = v7_2.c();
                    }
                    v1_5.add(new com.yunke.base.model.UserConfigUploadItem(v6_1.b(), com.yunke.api.home.UserConfigSyncManager.f(com.yunke.api.home.UserConfigSyncManager.a, v7_3, v6_1)));
                }
                com.yunke.api.home.UserConfigSyncManager$uploadOwned$2$1 v3_5 = new com.yunke.api.home.UserConfigSyncManager$uploadOwned$2$1(v1_5, 0);
                this.L$0 = v12_4;
                this.L$1 = v1_5;
                this.label = 1;
                p12 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v3_5, this, 1, 0);
                if (p12 != v0_0) {
                    v0_5 = v1_5;
                } else {
                    return v0_0;
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v1_3 != 1) {
                kotlin.l v11_8 = new IllegalStateException;
                v11_8("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_8;
            } else {
                v0_5 = ((java.util.List) this.L$1);
                kotlin.e.b(p12);
            }
        }
        if (((com.yunke.base.model.UserConfigUploadResponse) p12) != null) {
            timber.log.Timber.a.v("UserConfigSync").k("上报用户配置成功（owner=%s，%d 项）", new Object[] {this.$owner.name(), d4.a.c(v0_5.size())}));
            return kotlin.l.a;
        } else {
            timber.log.Timber.a.v("UserConfigSync").r("上报用户配置失败（owner=%s，%d 项），下次启动重试", new Object[] {this.$owner.name(), d4.a.c(v0_5.size())}));
            return kotlin.l.a;
        }
    }
}
