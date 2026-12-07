package com.yunke.base;
public final class YKAppContext_MembersInjector implements dagger.MembersInjector {
    public final javax.inject.Provider a;
    public final javax.inject.Provider b;
    public final javax.inject.Provider c;
    public final javax.inject.Provider d;

    public YKAppContext_MembersInjector(javax.inject.Provider p1, javax.inject.Provider p2, javax.inject.Provider p3, javax.inject.Provider p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public static dagger.MembersInjector create(javax.inject.Provider p1, javax.inject.Provider p2, javax.inject.Provider p3, javax.inject.Provider p4)
    {
        return new com.yunke.base.YKAppContext_MembersInjector(p1, p2, p3, p4);
    }

    public static void injectEnvironmentProvider(com.yunke.base.YKAppContext p0, com.yunke.base.network.environment.a p1)
    {
        p0.environmentProvider = p1;
        return;
    }

    public static void injectHomeUIService(com.yunke.base.YKAppContext p0, com.yunke.api.home.b p1)
    {
        p0.homeUIService = p1;
        return;
    }

    public static void injectLiveService(com.yunke.base.YKAppContext p0, com.yunke.api.live.LiveService p1)
    {
        p0.liveService = p1;
        return;
    }

    public static void injectStorageManager(com.yunke.base.YKAppContext p0, com.yunke.base.data.storage.StorageManager p1)
    {
        p0.storageManager = p1;
        return;
    }

    public void injectMembers(com.yunke.base.YKAppContext p2)
    {
        com.yunke.base.YKAppContext_MembersInjector.injectLiveService(p2, ((com.yunke.api.live.LiveService) this.a.get()));
        com.yunke.base.YKAppContext_MembersInjector.injectHomeUIService(p2, ((com.yunke.api.home.b) this.b.get()));
        com.yunke.base.YKAppContext_MembersInjector.injectEnvironmentProvider(p2, ((com.yunke.base.network.environment.a) this.c.get()));
        com.yunke.base.YKAppContext_MembersInjector.injectStorageManager(p2, ((com.yunke.base.data.storage.StorageManager) this.d.get()));
        return;
    }

    public bridge synthetic void injectMembers(Object p1)
    {
        this.injectMembers(((com.yunke.base.YKAppContext) p1));
        return;
    }
}
