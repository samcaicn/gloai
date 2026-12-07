package com.yunke.lib_call.window;
public final class OpeningMuteCountdown {
    public static final com.yunke.lib_call.window.OpeningMuteCountdown$Companion Companion = None;
    public static final long OPENING_MUTE_TIP_THRESHOLD_MS = 1000;
    private kotlinx.coroutines.Job job;
    private final kotlinx.coroutines.CoroutineScope scope;

    static OpeningMuteCountdown()
    {
        com.yunke.lib_call.window.OpeningMuteCountdown.Companion = new com.yunke.lib_call.window.OpeningMuteCountdown$Companion(0);
        return;
    }

    public OpeningMuteCountdown()
    {
        this.scope = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain().plus(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0)));
        return;
    }

    public final void cancel()
    {
        kotlinx.coroutines.Job v0 = this.job;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        this.job = 0;
        return;
    }

    public final boolean isRunning()
    {
        boolean v2_1 = this.job;
        if ((!v2_1) || (v2_1.isActive() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void start(long p7, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function0 p10)
    {
        p9.getClass();
        p10.getClass();
        this.cancel();
        this.job = kotlinx.coroutines.BuildersKt.launch$default(this.scope, 0, 0, new com.yunke.lib_call.window.OpeningMuteCountdown$start$1(Math.max(1, ((int) ((p7 + 999) / 1000))), p9, p10, 0), 3, 0);
        return;
    }
}
