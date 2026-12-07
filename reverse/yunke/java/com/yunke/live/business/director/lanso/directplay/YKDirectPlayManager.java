package com.yunke.live.business.director.lanso.directplay;
public final class YKDirectPlayManager implements e3.a {
    public static final com.yunke.live.business.director.lanso.directplay.YKDirectPlayManager$Companion Companion;
    public static final com.yunke.live.business.director.lanso.directplay.YKDirectPlayManager b;
    public e3.a a;

    static YKDirectPlayManager()
    {
        com.yunke.live.business.director.lanso.directplay.YKDirectPlayManager.Companion = new com.yunke.live.business.director.lanso.directplay.YKDirectPlayManager$Companion(0);
        com.yunke.live.business.director.lanso.directplay.YKDirectPlayManager.b = com.yunke.live.business.director.lanso.directplay.YKDirectPlayManager$a.a.a();
        return;
    }

    private YKDirectPlayManager()
    {
        return;
    }

    public synthetic YKDirectPlayManager(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic com.yunke.live.business.director.lanso.directplay.YKDirectPlayManager b()
    {
        return com.yunke.live.business.director.lanso.directplay.YKDirectPlayManager.b;
    }

    public void a()
    {
        e3.a v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.a();
        }
        return;
    }

    public final void c(e3.a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "playStateListener");
        this.a = p2;
        return;
    }

    public final void d()
    {
        return;
    }

    public final void e()
    {
        this.a = 0;
        return;
    }

    public void onPlayChanged(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "url");
        e3.a v1_1 = this.a;
        if (v1_1 != null) {
            v1_1.onPlayChanged(p2);
        }
        return;
    }
}
