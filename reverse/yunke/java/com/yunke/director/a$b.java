package com.yunke.director;
public final class a$b extends com.yunke.director.h {
    public final com.yunke.live.di.LiveModule a;
    public final com.yunke.home.di.HomeUIModule b;
    public final com.yunke.base.di.AppModule c;
    public final dagger.hilt.android.internal.modules.ApplicationContextModule d;
    public final com.yunke.director.a$b e;
    public javax.inject.Provider f;
    public javax.inject.Provider g;

    public a$b(com.yunke.base.di.AppModule p1, dagger.hilt.android.internal.modules.ApplicationContextModule p2, com.yunke.home.di.HomeUIModule p3, com.yunke.live.di.LiveModule p4)
    {
        this.e = this;
        this.a = p4;
        this.b = p3;
        this.c = p1;
        this.d = p2;
        this.d(p1, p2, p3, p4);
        return;
    }

    public synthetic a$b(com.yunke.base.di.AppModule p1, dagger.hilt.android.internal.modules.ApplicationContextModule p2, com.yunke.home.di.HomeUIModule p3, com.yunke.live.di.LiveModule p4, com.yunke.director.b p5)
    {
        this(p1, p2, p3, p4);
        return;
    }

    public static bridge synthetic com.yunke.base.di.AppModule b(com.yunke.director.a$b p0)
    {
        return p0.c;
    }

    public static bridge synthetic dagger.hilt.android.internal.modules.ApplicationContextModule c(com.yunke.director.a$b p0)
    {
        return p0.d;
    }

    public void a(com.yunke.director.YKLiveDirectorApp p1)
    {
        this.e(p1);
        return;
    }

    public final void d(com.yunke.base.di.AppModule p1, dagger.hilt.android.internal.modules.ApplicationContextModule p2, com.yunke.home.di.HomeUIModule p3, com.yunke.live.di.LiveModule p4)
    {
        this.f = dagger.internal.b.a(new com.yunke.director.a$b$a(this.e, 0));
        this.g = dagger.internal.b.a(new com.yunke.director.a$b$a(this.e, 1));
        return;
    }

    public final com.yunke.director.YKLiveDirectorApp e(com.yunke.director.YKLiveDirectorApp p2)
    {
        com.yunke.base.YKAppContext_MembersInjector.injectLiveService(p2, com.yunke.live.di.LiveModule_ProvideLiveServiceFactory.provideLiveService(this.a));
        com.yunke.base.YKAppContext_MembersInjector.injectHomeUIService(p2, com.yunke.home.di.HomeUIModule_ProvideHomeUIServiceFactory.provideHomeUIService(this.b));
        com.yunke.base.YKAppContext_MembersInjector.injectEnvironmentProvider(p2, ((com.yunke.base.network.environment.a) this.f.get()));
        com.yunke.base.YKAppContext_MembersInjector.injectStorageManager(p2, ((com.yunke.base.data.storage.StorageManager) this.g.get()));
        return p2;
    }
}
