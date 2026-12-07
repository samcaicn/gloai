package com.yunke.director;
public final class a$b$a implements javax.inject.Provider {
    public final com.yunke.director.a$b a;
    public final int b;

    public a$b$a(com.yunke.director.a$b p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public Object get()
    {
        AssertionError v0_0 = this.b;
        if (v0_0 == null) {
            return com.yunke.base.di.AppModule_ProvideEnvironmentProviderFactory.provideEnvironmentProvider(com.yunke.director.a$b.b(this.a));
        } else {
            if (v0_0 != 1) {
                throw new AssertionError(this.b);
            } else {
                return com.yunke.base.di.AppModule_ProvideStorageManagerFactory.provideStorageManager(com.yunke.director.a$b.b(this.a), dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory.b(com.yunke.director.a$b.c(this.a)));
            }
        }
    }
}
