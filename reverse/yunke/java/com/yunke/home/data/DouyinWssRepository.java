package com.yunke.home.data;
public final class DouyinWssRepository {
    public final kotlin.c a;

    public DouyinWssRepository()
    {
        this.a = kotlin.d.a(com.yunke.home.data.DouyinWssRepository$api$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.data.c a(com.yunke.home.data.DouyinWssRepository p0)
    {
        return p0.b();
    }

    public final com.yunke.home.data.c b()
    {
        return ((com.yunke.home.data.c) this.a.getValue());
    }

    public final Object c(String p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.DouyinWssRepository$getDYWssInfoSync$2(p4, this, 0), p5);
    }
}
