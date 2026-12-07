package com.yunke.mqtt.lifecycle;
public final class AppLifecycleObserver$Companion {

    private AppLifecycleObserver$Companion()
    {
        return;
    }

    public synthetic AppLifecycleObserver$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.mqtt.lifecycle.AppLifecycleObserver a()
    {
        return com.yunke.mqtt.lifecycle.AppLifecycleObserver.a();
    }

    public final void b(android.app.Application p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "application");
        if (com.yunke.mqtt.lifecycle.AppLifecycleObserver.a() != null) {
            return;
        } else {
            if (com.yunke.mqtt.lifecycle.AppLifecycleObserver.a() == null) {
                kotlin.Unit v3_1 = p3.getApplicationContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "application.applicationContext");
                com.yunke.mqtt.lifecycle.AppLifecycleObserver.b(new com.yunke.mqtt.lifecycle.AppLifecycleObserver(v3_1, 0));
                kotlin.Unit v3_3 = androidx.lifecycle.ProcessLifecycleOwner.get().getLifecycle();
                com.yunke.mqtt.lifecycle.AppLifecycleObserver v0_3 = com.yunke.mqtt.lifecycle.AppLifecycleObserver.a();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                v3_3.addObserver(v0_3);
            }
            return;
        }
    }
}
