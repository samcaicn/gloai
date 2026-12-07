package com.yunke.mqtt.lifecycle;
public final class AppLifecycleObserver implements androidx.lifecycle.DefaultLifecycleObserver {
    public static final com.yunke.mqtt.lifecycle.AppLifecycleObserver$Companion d = None;
    private static final String e = "AppLifecycleObserver";
    private static volatile com.yunke.mqtt.lifecycle.AppLifecycleObserver f;
    private final android.content.Context a;
    private boolean b;
    private long c;

    static AppLifecycleObserver()
    {
        com.yunke.mqtt.lifecycle.AppLifecycleObserver.d = new com.yunke.mqtt.lifecycle.AppLifecycleObserver$Companion(0);
        return;
    }

    private AppLifecycleObserver(android.content.Context p1)
    {
        this.a = p1;
        this.b = 1;
        return;
    }

    public synthetic AppLifecycleObserver(android.content.Context p1, kotlin.jvm.internal.DefaultConstructorMarker p2)
    {
        this(p1);
        return;
    }

    public static final synthetic com.yunke.mqtt.lifecycle.AppLifecycleObserver a()
    {
        return com.yunke.mqtt.lifecycle.AppLifecycleObserver.f;
    }

    public static final synthetic void b(com.yunke.mqtt.lifecycle.AppLifecycleObserver p0)
    {
        com.yunke.mqtt.lifecycle.AppLifecycleObserver.f = p0;
        return;
    }

    private final void c()
    {
        return;
    }

    private final void d()
    {
        return;
    }

    public final boolean e()
    {
        return this.b;
    }

    public void onStart(androidx.lifecycle.LifecycleOwner p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "owner");
        super.onStart(p5);
        this.b = 1;
        if ((this.c > 0) && ((System.currentTimeMillis() - this.c) > 30000)) {
            this.c();
        }
        return;
    }

    public void onStop(androidx.lifecycle.LifecycleOwner p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "owner");
        super.onStop(p3);
        this.b = 0;
        this.c = System.currentTimeMillis();
        this.d();
        return;
    }
}
