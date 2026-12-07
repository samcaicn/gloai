package com.yunke.live.business;
public final class HeadsetDetectionManager {
    public static final com.yunke.live.business.HeadsetDetectionManager a;
    public static final java.util.concurrent.atomic.AtomicBoolean b;
    public static boolean c;
    public static final kotlinx.coroutines.flow.q d;
    public static com.yunke.live.business.f e;
    public static android.app.Application f;

    static HeadsetDetectionManager()
    {
        com.yunke.live.business.HeadsetDetectionManager.a = new com.yunke.live.business.HeadsetDetectionManager();
        com.yunke.live.business.HeadsetDetectionManager.b = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.live.business.HeadsetDetectionManager.d = kotlinx.coroutines.flow.z.a(Boolean.FALSE);
        return;
    }

    private HeadsetDetectionManager()
    {
        return;
    }

    public static final synthetic kotlinx.coroutines.flow.q a()
    {
        return com.yunke.live.business.HeadsetDetectionManager.d;
    }

    public static final synthetic void b(boolean p0)
    {
        com.yunke.live.business.HeadsetDetectionManager.c = p0;
        return;
    }

    public final kotlinx.coroutines.flow.y c()
    {
        return com.yunke.live.business.HeadsetDetectionManager.d;
    }

    public final void d(android.app.Application p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "application");
        if (com.yunke.live.business.HeadsetDetectionManager.b.compareAndSet(0, 1)) {
            this.f(com.yunke.base.utils.i.a(p4));
            com.yunke.live.business.f v3_1 = new com.yunke.live.business.f;
            v3_1();
            com.yunke.live.business.HeadsetDetectionManager.e = v3_1;
            com.yunke.live.business.HeadsetDetectionManager.f = p4;
            p4.registerReceiver(v3_1, new android.content.IntentFilter("android.intent.action.HEADSET_PLUG"));
            return;
        } else {
            return;
        }
    }

    public final boolean e()
    {
        return com.yunke.live.business.HeadsetDetectionManager.c;
    }

    public final void f(boolean p13)
    {
        if (com.yunke.live.business.HeadsetDetectionManager.c != p13) {
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.HeadsetDetectionManager$onHeadsetPlugChanged$1(p13, 0), 3, 0);
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.HeadsetDetectionManager$onHeadsetPlugChanged$2(p13, 0), 3, 0);
            return;
        } else {
            return;
        }
    }
}
