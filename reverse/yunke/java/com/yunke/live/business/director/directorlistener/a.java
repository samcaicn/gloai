package com.yunke.live.business.director.directorlistener;
public abstract class a implements com.yunke.live.business.g {
    public final com.yunke.api.live.model.LiveInfo a;
    public final com.yunke.api.rpa.model.ShopCarRule b;
    public final long c;

    public a(com.yunke.api.live.model.LiveInfo p2, com.yunke.api.rpa.model.ShopCarRule p3, long p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "shopCarRule");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public final com.yunke.api.live.model.LiveInfo d()
    {
        return this.a;
    }

    public final long e()
    {
        return this.c;
    }

    public final com.yunke.api.rpa.model.ShopCarRule f()
    {
        return this.b;
    }

    public abstract boolean g(String p0);
}
