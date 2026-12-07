package com.yunke.base.utils;
public final class l {
    public static final com.yunke.base.utils.l a;

    static l()
    {
        com.yunke.base.utils.l.a = new com.yunke.base.utils.l();
        return;
    }

    private l()
    {
        return;
    }

    public final void a()
    {
        try {
            android.app.KeyguardManager$KeyguardLock v1_0 = com.yunke.base.utils.ServiceManager.a;
        } catch (android.app.KeyguardManager$KeyguardLock v1_2) {
            timber.log.Timber.a.s(v1_2);
            return;
        }
        if (v1_0.b().isKeyguardLocked()) {
            v1_0.b().newKeyguardLock("YKDirector::KeyguardLock").disableKeyguard();
        }
        return;
    }

    public final boolean b()
    {
        try {
            return com.yunke.base.utils.ServiceManager.a.b().isKeyguardLocked();
        } catch (int v1_3) {
            timber.log.Timber.a.s(v1_3);
            return 1;
        }
    }

    public final boolean c(android.content.Context p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        try {
            return com.yunke.base.utils.ServiceManager.a.b().isKeyguardSecure();
        } catch (int v0_5) {
            timber.log.Timber.a.s(v0_5);
            return 1;
        }
    }
}
