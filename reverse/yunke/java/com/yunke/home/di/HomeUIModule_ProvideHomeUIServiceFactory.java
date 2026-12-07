package com.yunke.home.di;
public final class HomeUIModule_ProvideHomeUIServiceFactory implements dagger.internal.c {
    private final com.yunke.home.di.HomeUIModule module;

    public HomeUIModule_ProvideHomeUIServiceFactory(com.yunke.home.di.HomeUIModule p1)
    {
        this.module = p1;
        return;
    }

    public static com.yunke.home.di.HomeUIModule_ProvideHomeUIServiceFactory create(com.yunke.home.di.HomeUIModule p1)
    {
        return new com.yunke.home.di.HomeUIModule_ProvideHomeUIServiceFactory(p1);
    }

    public static com.yunke.api.home.b provideHomeUIService(com.yunke.home.di.HomeUIModule p0)
    {
        return ((com.yunke.api.home.b) dagger.internal.d.d(p0.provideHomeUIService()));
    }

    public com.yunke.api.home.b get()
    {
        return com.yunke.home.di.HomeUIModule_ProvideHomeUIServiceFactory.provideHomeUIService(this.module);
    }

    public bridge synthetic Object get()
    {
        return this.get();
    }
}
