package com.yunke.director;
public final class a$a {
    public com.yunke.base.di.AppModule a;
    public dagger.hilt.android.internal.modules.ApplicationContextModule b;
    public com.yunke.home.di.HomeUIModule c;
    public com.yunke.live.di.LiveModule d;

    private a$a()
    {
        return;
    }

    public synthetic a$a(com.yunke.director.b p1)
    {
        return;
    }

    public com.yunke.director.a$a a(dagger.hilt.android.internal.modules.ApplicationContextModule p1)
    {
        this.b = ((dagger.hilt.android.internal.modules.ApplicationContextModule) dagger.internal.d.b(p1));
        return this;
    }

    public com.yunke.director.h b()
    {
        if (this.a == null) {
            this.a = new com.yunke.base.di.AppModule();
        }
        dagger.internal.d.a(this.b, dagger.hilt.android.internal.modules.ApplicationContextModule);
        if (this.c == null) {
            this.c = new com.yunke.home.di.HomeUIModule();
        }
        if (this.d == null) {
            this.d = new com.yunke.live.di.LiveModule();
        }
        return new com.yunke.director.a$b(this.a, this.b, this.c, this.d, 0);
    }
}
