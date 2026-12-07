package com.yunke.live.business.command;
public final class BugreportzCommandHandler {
    public static final com.yunke.live.business.command.BugreportzCommandHandler a;

    static BugreportzCommandHandler()
    {
        com.yunke.live.business.command.BugreportzCommandHandler.a = new com.yunke.live.business.command.BugreportzCommandHandler();
        return;
    }

    private BugreportzCommandHandler()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.live.business.command.BugreportzCommandHandler p0, kotlin.coroutines.c p1)
    {
        return p0.c(p1);
    }

    public static final synthetic String b(com.yunke.live.business.command.BugreportzCommandHandler p0, String p1)
    {
        return p0.e(p1);
    }

    public final Object c(kotlin.coroutines.c p3)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.live.business.command.BugreportzCommandHandler$collectAndUpload$2(0), p3);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final void d()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.live.business.command.BugreportzCommandHandler$onRemoteCommand$1(0), 3, 0);
        return;
    }

    public final String e(String p8)
    {
        if (!kotlin.text.StringsKt__StringsKt.J(p8, 39, 0, 2, 0)) {
            String v7_5 = new StringBuilder;
            v7_5();
            v7_5.append("\'");
            v7_5.append(p8);
            v7_5.append("\'");
            return v7_5.toString();
        } else {
            String v7_2 = kotlin.text.t.B(p8, "\'", "\'\\\'\'", 0, 4, 0);
            StringBuilder v8_2 = new StringBuilder();
            v8_2.append("\'");
            v8_2.append(v7_2);
            v8_2.append("\'");
            return v8_2.toString();
        }
    }
}
