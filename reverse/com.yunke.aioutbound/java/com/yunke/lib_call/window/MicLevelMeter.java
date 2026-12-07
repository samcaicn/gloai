package com.yunke.lib_call.window;
public final class MicLevelMeter {
    private static final float ATTACK_ALPHA = 63;
    private static final int DISPATCH_FPS = 30;
    private static final long DISPATCH_INTERVAL_MS = 33;
    private static final double FLOOR_DBFS = 12602240;
    private static final double FULL_SCALE = 16608;
    public static final com.yunke.lib_call.window.MicLevelMeter INSTANCE = None;
    private static final float RELEASE_ALPHA = 1041865114;
    private static final String TAG = "MicLevelMeter";
    private static final Runnable dispatchRunnable;
    private static volatile long lastDispatchAt;
    private static final java.util.concurrent.CopyOnWriteArrayList listeners;
    private static final android.os.Handler mainHandler;
    private static volatile float smoothedLevel;

    static MicLevelMeter()
    {
        com.yunke.lib_call.window.MicLevelMeter.INSTANCE = new com.yunke.lib_call.window.MicLevelMeter();
        com.yunke.lib_call.window.MicLevelMeter.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        com.yunke.lib_call.window.MicLevelMeter.listeners = new java.util.concurrent.CopyOnWriteArrayList();
        com.yunke.lib_call.window.MicLevelMeter.dispatchRunnable = new j61(20);
        return;
    }

    private MicLevelMeter()
    {
        return;
    }

    public static synthetic void a()
    {
        com.yunke.lib_call.window.MicLevelMeter.reset$lambda$0();
        return;
    }

    public static synthetic void b()
    {
        com.yunke.lib_call.window.MicLevelMeter.dispatchRunnable$lambda$0();
        return;
    }

    public static synthetic void c(kotlin.jvm.functions.Function1 p0)
    {
        com.yunke.lib_call.window.MicLevelMeter.subscribe$lambda$0(p0);
        return;
    }

    private static final void dispatchRunnable$lambda$0()
    {
        java.util.Iterator v1_1 = com.yunke.lib_call.window.MicLevelMeter.listeners.iterator();
        v1_1.getClass();
        while (v1_1.hasNext()) {
            try {
                ((kotlin.jvm.functions.Function1) v1_1.next()).invoke(Float.valueOf(com.yunke.lib_call.window.MicLevelMeter.smoothedLevel));
            } catch (String v2_2) {
                ec4.n("listener error: ", v2_2.getMessage(), "MicLevelMeter");
            }
        }
        return;
    }

    private static final void reset$lambda$0()
    {
        java.util.Iterator v0_1 = com.yunke.lib_call.window.MicLevelMeter.listeners.iterator();
        v0_1.getClass();
        while (v0_1.hasNext()) {
            ((kotlin.jvm.functions.Function1) v0_1.next()).invoke(Float.valueOf(0));
        }
        return;
    }

    private final void scheduleDispatch()
    {
        if (!com.yunke.lib_call.window.MicLevelMeter.listeners.isEmpty()) {
            Runnable v0_1 = System.currentTimeMillis();
            if ((v0_1 - com.yunke.lib_call.window.MicLevelMeter.lastDispatchAt) >= 33) {
                com.yunke.lib_call.window.MicLevelMeter.lastDispatchAt = v0_1;
                com.yunke.lib_call.window.MicLevelMeter.mainHandler.post(com.yunke.lib_call.window.MicLevelMeter.dispatchRunnable);
            }
        }
        return;
    }

    private static final void subscribe$lambda$0(kotlin.jvm.functions.Function1 p1)
    {
        p1.invoke(Float.valueOf(com.yunke.lib_call.window.MicLevelMeter.smoothedLevel));
        return;
    }

    public final void feed(byte[] p5, int p6)
    {
        if ((p5 != 0) && (p6 > 1)) {
            int v0_9 = 0;
            long v1 = 0;
            while (v0_9 < (p6 & -2)) {
                long v2_6 = ((p5[v0_9] & 255) | (p5[(v0_9 + 1)] << 8));
                if (v2_6 < 0) {
                    v2_6 = (- v2_6);
                }
                if (v2_6 > v1) {
                    v1 = v2_6;
                }
                v0_9 += 2;
            }
            float v5_1 = 0;
            if (v1 > 0) {
                v5_1 = kotlin.ranges.RangesKt.coerceIn(((float) (((Math.log10((((double) v1) / 4674736413210574848)) * 4626322717216342016) - -4590434657685733376) / 4632937379169042432)), 0, 1065353216);
            }
            int v0_8;
            float v6_2 = com.yunke.lib_call.window.MicLevelMeter.smoothedLevel;
            if (v5_1 <= v6_2) {
                v0_8 = 1041865114;
            } else {
                v0_8 = 1056964608;
            }
            com.yunke.lib_call.window.MicLevelMeter.smoothedLevel = s12.a(v5_1, v6_2, v0_8, v6_2);
            this.scheduleDispatch();
        }
        return;
    }

    public final void reset()
    {
        com.yunke.lib_call.window.MicLevelMeter.smoothedLevel = 0;
        com.yunke.lib_call.window.MicLevelMeter.lastDispatchAt = 0;
        if (!com.yunke.lib_call.window.MicLevelMeter.listeners.isEmpty()) {
            com.yunke.lib_call.window.MicLevelMeter.mainHandler.post(new j61(21));
        }
        return;
    }

    public final void subscribe(kotlin.jvm.functions.Function1 p3)
    {
        p3.getClass();
        com.yunke.lib_call.window.MicLevelMeter.listeners.addIfAbsent(p3);
        com.yunke.lib_call.window.MicLevelMeter.mainHandler.post(new pe1(p3, 15));
        return;
    }

    public final void unsubscribe(kotlin.jvm.functions.Function1 p1)
    {
        p1.getClass();
        com.yunke.lib_call.window.MicLevelMeter.listeners.remove(p1);
        return;
    }
}
