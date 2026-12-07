package com.yunke.tts;
public final class VolcanTTSWebSocketClient$a {
    public final String a;
    public final String b;
    public final com.yunke.tts.ITTSClient$TTSConfig c;
    public final java.util.List d;
    public final java.util.List e;
    public String f;
    public kotlinx.coroutines.l g;
    public j4.a h;
    public j4.a i;
    public j4.p j;

    public VolcanTTSWebSocketClient$a(String p2, String p3, com.yunke.tts.ITTSClient$TTSConfig p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "config");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = new java.util.ArrayList();
        this.e = new java.util.ArrayList();
        return;
    }

    public final java.util.List a()
    {
        return this.d;
    }

    public final kotlinx.coroutines.l b()
    {
        return this.g;
    }

    public final j4.p c()
    {
        return this.j;
    }

    public final j4.a d()
    {
        return this.i;
    }

    public final j4.a e()
    {
        return this.h;
    }

    public final String f()
    {
        return this.f;
    }

    public final java.util.List g()
    {
        return this.e;
    }

    public final void h(kotlinx.coroutines.l p1)
    {
        this.g = p1;
        return;
    }

    public final void i(j4.p p1)
    {
        this.j = p1;
        return;
    }

    public final void j(j4.a p1)
    {
        this.i = p1;
        return;
    }

    public final void k(j4.a p1)
    {
        this.h = p1;
        return;
    }

    public final void l(String p1)
    {
        this.f = p1;
        return;
    }
}
