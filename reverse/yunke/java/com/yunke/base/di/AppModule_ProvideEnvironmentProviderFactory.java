package com.yunke.base.di;
public final class AppModule_ProvideEnvironmentProviderFactory implements dagger.internal.c {
    private final com.yunke.base.di.AppModule module;

    public AppModule_ProvideEnvironmentProviderFactory(com.yunke.base.di.AppModule p1)
    {
        this.module = p1;
        return;
    }

    public static com.yunke.base.di.AppModule_ProvideEnvironmentProviderFactory create(com.yunke.base.di.AppModule p1)
    {
        return new com.yunke.base.di.AppModule_ProvideEnvironmentProviderFactory(p1);
    }

    public static com.yunke.base.network.environment.a provideEnvironmentProvider(com.yunke.base.di.AppModule p0)
    {
        return ((com.yunke.base.network.environment.a) dagger.internal.d.d(p0.provideEnvironmentProvider()));
    }

    public com.yunke.base.network.environment.a get()
    {
        return com.yunke.base.di.AppModule_ProvideEnvironmentProviderFactory.provideEnvironmentProvider(this.module);
    }

    public bridge synthetic Object get()
    {
        return this.get();
    }
}
