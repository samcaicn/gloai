package com.yunke.base.di;
public final class AppModule {

    public AppModule()
    {
        return;
    }

    public final com.yunke.base.network.environment.a provideEnvironmentProvider()
    {
        if (com.yunke.base.utils.g.a() != 0) {
            com.yunke.base.network.environment.ReleaseEnvironmentProvider v0_1 = new com.yunke.base.network.environment.ReleaseEnvironmentProvider;
            v0_1();
            return v0_1;
        } else {
            com.yunke.base.network.environment.ReleaseEnvironmentProvider v0_2 = new com.yunke.base.network.environment.TestEnvironmentProvider;
            v0_2();
            return v0_2;
        }
    }

    public final com.yunke.base.data.storage.StorageManager provideStorageManager(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        com.yunke.base.data.storage.StorageManager v1_1 = new com.yunke.base.data.storage.StorageManager;
        android.app.Application v2_1 = p2.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type android.app.Application");
        v1_1(((android.app.Application) v2_1));
        return v1_1;
    }
}
