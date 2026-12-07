package com.yunke.rpa.windows;
final class LivingWarningWindow$onHandleTuringLiveDetectGuide$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public LivingWarningWindow$onHandleTuringLiveDetectGuide$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.windows.LivingWarningWindow$onHandleTuringLiveDetectGuide$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.LivingWarningWindow$onHandleTuringLiveDetectGuide$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            android.media.MediaPlayer v1_10 = new IllegalStateException;
            v1_10("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_10;
        } else {
            kotlin.e.b(p2);
            try {
                android.media.MediaPlayer v1_17 = com.yunke.rpa.windows.v0.b;
            } catch (android.media.MediaPlayer v1_2) {
                timber.log.Timber.a.s(v1_2);
            }
            if (v1_17 == null) {
                if ((!com.yunke.live.business.HeadsetDetectionManager.a.e()) && (!com.yunke.api.live.LiveConfig.a.K())) {
                    int v2_3 = new Object[0];
                    timber.log.Timber.a.a("播放警告音", v2_3);
                    try {
                        android.media.MediaPlayer v1_11 = android.media.MediaPlayer.create(com.yunke.base.YKAppContext.Companion.getContext(), com.yunke.live.R$raw.live_error);
                        com.yunke.rpa.windows.v0.b = v1_11;
                    } catch (android.media.MediaPlayer v1_13) {
                        timber.log.Timber.a.s(v1_13);
                        return kotlin.l.a;
                    }
                    if (v1_11 != null) {
                        v1_11.setLooping(1);
                    } else {
                    }
                    android.media.MediaPlayer v1_12 = com.yunke.rpa.windows.v0.b;
                    if (v1_12 == null) {
                        return kotlin.l.a;
                    } else {
                        v1_12.start();
                        return kotlin.l.a;
                    }
                } else {
                    int v2_8 = new Object[0];
                    timber.log.Timber.a.a("使用内录器或开启收音，不播放警告音", v2_8);
                    return kotlin.l.a;
                }
            } else {
                v1_17.release();
            }
        }
    }
}
