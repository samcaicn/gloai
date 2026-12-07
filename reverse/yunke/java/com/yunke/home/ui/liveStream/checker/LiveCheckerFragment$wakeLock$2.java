package com.yunke.home.ui.liveStream.checker;
final class LiveCheckerFragment$wakeLock$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$wakeLock$2 INSTANCE;

    static LiveCheckerFragment$wakeLock$2()
    {
        com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$wakeLock$2.INSTANCE = new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$wakeLock$2();
        return;
    }

    public LiveCheckerFragment$wakeLock$2()
    {
        super(0);
        return;
    }

    public final android.os.PowerManager$WakeLock invoke()
    {
        android.os.PowerManager$WakeLock v2_3 = com.yunke.base.YKAppContext.Companion.getContext().getSystemService("power");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3, "null cannot be cast to non-null type android.os.PowerManager");
        return ((android.os.PowerManager) v2_3).newWakeLock(6, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment).getSimpleName());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
