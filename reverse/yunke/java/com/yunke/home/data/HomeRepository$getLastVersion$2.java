package com.yunke.home.data;
final class HomeRepository$getLastVersion$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getLastVersion$2(com.yunke.home.data.HomeRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.HomeRepository$getLastVersion$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$getLastVersion$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        com.yunke.home.model.AppDownloadManager v3 = 0;
        if (v1_0 == 0) {
            kotlin.e.b(p7);
            com.yunke.home.model.response.VersionInfo v7_7 = new com.yunke.home.data.HomeRepository$getLastVersion$2$versionInfo$1(this.this$0, 0);
            this.label = 1;
            p7 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v7_7, this, 1, 0);
            if (p7 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                com.yunke.home.model.response.VersionInfo v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                kotlin.e.b(p7);
            }
        }
        String v2_0;
        boolean v0_1 = com.android.lib.base.utils.a.b();
        if (((com.yunke.home.model.response.VersionInfo) p7) == null) {
            v2_0 = 0;
        } else {
            v2_0 = d4.a.c(((com.yunke.home.model.response.VersionInfo) p7).getVersionCode());
        }
        Object[] v4_1 = new StringBuilder();
        v4_1.append("currentVersion:");
        v4_1.append(v0_1);
        v4_1.append(", versionCode:");
        v4_1.append(v2_0);
        Object[] v4_3 = new Object[0];
        timber.log.Timber.a.a(v4_1.toString(), v4_3);
        if ((((com.yunke.home.model.response.VersionInfo) p7) != null) && (((com.yunke.home.model.response.VersionInfo) p7).getVersionCode() > v0_1)) {
            v3 = ((com.yunke.home.model.response.VersionInfo) p7);
        } else {
            com.yunke.home.model.AppDownloadManager.INSTANCE.deleteAllFile();
        }
        if (v3 == null) {
            com.yunke.home.model.response.VersionInfo v7_5 = com.yunke.home.data.HomeRepository.g(this.this$0);
            if ((v7_5 != null) || (!com.yunke.base.utils.o.a.d())) {
                return v7_5;
            } else {
                return com.yunke.home.data.HomeRepository.c(this.this$0);
            }
        } else {
            v3.setPackageName(com.yunke.base.YKAppContext.Companion.getContext().getPackageName());
            return v3;
        }
    }
}
