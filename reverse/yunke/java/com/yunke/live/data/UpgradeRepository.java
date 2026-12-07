package com.yunke.live.data;
public final class UpgradeRepository {
    public final kotlin.c a;

    public UpgradeRepository()
    {
        this.a = kotlin.d.a(com.yunke.live.data.UpgradeRepository$liveApi$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.live.data.b a(com.yunke.live.data.UpgradeRepository p0)
    {
        return p0.c();
    }

    public final Object b(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.live.data.UpgradeRepository$getLastVersion$2(this, 0), p4);
    }

    public final com.yunke.live.data.b c()
    {
        return ((com.yunke.live.data.b) this.a.getValue());
    }
}
