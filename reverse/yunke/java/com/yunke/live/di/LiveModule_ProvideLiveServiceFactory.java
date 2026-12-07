package com.yunke.live.di;
public final class LiveModule_ProvideLiveServiceFactory implements dagger.internal.c {
    private final com.yunke.live.di.LiveModule module;

    public LiveModule_ProvideLiveServiceFactory(com.yunke.live.di.LiveModule p1)
    {
        this.module = p1;
        return;
    }

    public static com.yunke.live.di.LiveModule_ProvideLiveServiceFactory create(com.yunke.live.di.LiveModule p1)
    {
        return new com.yunke.live.di.LiveModule_ProvideLiveServiceFactory(p1);
    }

    public static com.yunke.api.live.LiveService provideLiveService(com.yunke.live.di.LiveModule p0)
    {
        return ((com.yunke.api.live.LiveService) dagger.internal.d.d(p0.provideLiveService()));
    }

    public com.yunke.api.live.LiveService get()
    {
        return com.yunke.live.di.LiveModule_ProvideLiveServiceFactory.provideLiveService(this.module);
    }

    public bridge synthetic Object get()
    {
        return this.get();
    }
}
