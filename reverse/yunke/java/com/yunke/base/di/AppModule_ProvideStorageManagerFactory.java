package com.yunke.base.di;
public final class AppModule_ProvideStorageManagerFactory implements dagger.internal.c {
    private final javax.inject.Provider contextProvider;
    private final com.yunke.base.di.AppModule module;

    public AppModule_ProvideStorageManagerFactory(com.yunke.base.di.AppModule p1, javax.inject.Provider p2)
    {
        this.module = p1;
        this.contextProvider = p2;
        return;
    }

    public static com.yunke.base.di.AppModule_ProvideStorageManagerFactory create(com.yunke.base.di.AppModule p1, javax.inject.Provider p2)
    {
        return new com.yunke.base.di.AppModule_ProvideStorageManagerFactory(p1, p2);
    }

    public static com.yunke.base.data.storage.StorageManager provideStorageManager(com.yunke.base.di.AppModule p0, android.content.Context p1)
    {
        return ((com.yunke.base.data.storage.StorageManager) dagger.internal.d.d(p0.provideStorageManager(p1)));
    }

    public com.yunke.base.data.storage.StorageManager get()
    {
        return com.yunke.base.di.AppModule_ProvideStorageManagerFactory.provideStorageManager(this.module, ((android.content.Context) this.contextProvider.get()));
    }

    public bridge synthetic Object get()
    {
        return this.get();
    }
}
