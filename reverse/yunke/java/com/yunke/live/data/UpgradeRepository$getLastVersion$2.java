package com.yunke.live.data;
final class UpgradeRepository$getLastVersion$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.data.UpgradeRepository this$0;

    public UpgradeRepository$getLastVersion$2(com.yunke.live.data.UpgradeRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.data.UpgradeRepository$getLastVersion$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.data.UpgradeRepository$getLastVersion$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p6);
            int v6_4 = new com.yunke.live.data.UpgradeRepository$getLastVersion$2$versionInfo$1(this.this$0, 0);
            this.label = 1;
            p6 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v6_4, this, 1, 0);
            if (p6 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                String v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        String v1_1;
        int v6_2 = ((com.yunke.live.model.info.VersionInfo) p6);
        String v5_2 = com.android.lib.base.utils.a.b();
        if (((com.yunke.live.model.info.VersionInfo) p6) == null) {
            v1_1 = 0;
        } else {
            v1_1 = d4.a.c(((com.yunke.live.model.info.VersionInfo) p6).getVersionCode());
        }
        Object[] v2_2 = new StringBuilder();
        v2_2.append("currentVersion:");
        v2_2.append(v5_2);
        v2_2.append(", versionCode:");
        v2_2.append(v1_1);
        Object[] v2_4 = new Object[0];
        timber.log.Timber.a.a(v2_2.toString(), v2_4);
        if ((((com.yunke.live.model.info.VersionInfo) p6) == null) || (((com.yunke.live.model.info.VersionInfo) p6).getVersionCode() <= v5_2)) {
            com.yunke.live.business.upgrade.AppDownloadManager.a.h();
            v6_2 = 0;
        }
        if (v6_2 == 0) {
            return 0;
        } else {
            v6_2.setPackageName(com.yunke.base.YKAppContext.Companion.getContext().getPackageName());
            return v6_2;
        }
    }
}
