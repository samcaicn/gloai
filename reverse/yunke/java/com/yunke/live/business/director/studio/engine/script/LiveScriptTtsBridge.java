package com.yunke.live.business.director.studio.engine.script;
public final class LiveScriptTtsBridge {
    public static final com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge a;
    public static com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$a b;
    public static kotlinx.coroutines.u1 c;
    public static final kotlinx.coroutines.flow.q d;
    public static final kotlinx.coroutines.flow.y e;

    static LiveScriptTtsBridge()
    {
        com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.a = new com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge();
        kotlinx.coroutines.flow.y v0_3 = kotlinx.coroutines.flow.z.a(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE);
        com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.d = v0_3;
        com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.e = kotlinx.coroutines.flow.e.b(v0_3);
        return;
    }

    private LiveScriptTtsBridge()
    {
        return;
    }

    public static final synthetic kotlinx.coroutines.flow.q a()
    {
        return com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.d;
    }

    public final kotlinx.coroutines.flow.y b()
    {
        return com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.e;
    }

    public final boolean c()
    {
        int v0_0 = com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.b;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.a();
        }
    }

    public final void d(com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$a p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "controller");
        com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.b = p9;
        kotlinx.coroutines.u1 v8_2 = com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.c;
        if (v8_2 != null) {
            kotlinx.coroutines.u1$a.b(v8_2, 0, 1, 0);
        }
        com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.c = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$register$1(p9, 0), 3, 0);
        return;
    }

    public final boolean e()
    {
        int v0_0 = com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.b;
        if (v0_0 != 0) {
            v0_0.c();
            return 1;
        } else {
            return 0;
        }
    }

    public final boolean f()
    {
        int v0_0 = com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.b;
        if (v0_0 != 0) {
            v0_0.d();
            return 1;
        } else {
            return 0;
        }
    }

    public final void g(com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "controller");
        if (com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.b == p2) {
            com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.b = 0;
            com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState v2_2 = com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.c;
            if (v2_2 != null) {
                kotlinx.coroutines.u1$a.b(v2_2, 0, 1, 0);
            }
            com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.c = 0;
            com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.d.setValue(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE);
            return;
        } else {
            return;
        }
    }
}
