package com.yunke.lib_common.util;
public final class VibrationUtils {
    public static final com.yunke.lib_common.util.VibrationUtils INSTANCE;

    static VibrationUtils()
    {
        com.yunke.lib_common.util.VibrationUtils.INSTANCE = new com.yunke.lib_common.util.VibrationUtils();
        return;
    }

    private VibrationUtils()
    {
        return;
    }

    private final android.os.Vibrator getVibrator(android.content.Context p2)
    {
        if (android.os.Build$VERSION.SDK_INT < 31) {
            android.os.Vibrator v1_5 = p2.getSystemService("vibrator");
            v1_5.getClass();
            return ((android.os.Vibrator) v1_5);
        } else {
            android.os.Vibrator v1_1 = p2.getSystemService("vibrator_manager");
            v1_1.getClass();
            android.os.Vibrator v1_3 = zg4.b(zh.h(v1_1));
            v1_3.getClass();
            return v1_3;
        }
    }

    public static synthetic void vibrateAlarmPattern$default(com.yunke.lib_common.util.VibrationUtils p0, android.content.Context p1, long[] p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.vibrateAlarmPattern(p1, p2, p3);
        return;
    }

    public static synthetic void vibratePattern$default(com.yunke.lib_common.util.VibrationUtils p0, android.content.Context p1, long[] p2, int p3, int[] p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = -1;
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.vibratePattern(p1, p2, p3, p4);
        return;
    }

    public static synthetic void vibrateWithAmplitude$default(com.yunke.lib_common.util.VibrationUtils p0, android.content.Context p1, long p2, int p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p4 = 255;
        }
        p0.vibrateWithAmplitude(p1, p2, p4);
        return;
    }

    public final void cancel(android.content.Context p1)
    {
        p1.getClass();
        this.getVibrator(p1).cancel();
        return;
    }

    public final boolean hasAmplitudeControl(android.content.Context p1)
    {
        p1.getClass();
        return this.getVibrator(p1).hasAmplitudeControl();
    }

    public final boolean hasVibrator(android.content.Context p1)
    {
        p1.getClass();
        return this.getVibrator(p1).hasVibrator();
    }

    public final void vibrate(android.content.Context p1, long p2)
    {
        p1.getClass();
        this.getVibrator(p1).vibrate(android.os.VibrationEffect.createOneShot(p2, -1));
        return;
    }

    public final void vibrateAlarmPattern(android.content.Context p2, long[] p3, int p4)
    {
        p2.getClass();
        p3.getClass();
        android.os.Vibrator v1_1 = this.getVibrator(p2);
        if (v1_1.hasVibrator()) {
            v1_1.vibrate(android.os.VibrationEffect.createWaveform(p3, p4), new android.media.AudioAttributes$Builder().setUsage(4).setContentType(4).build());
            return;
        } else {
            return;
        }
    }

    public final void vibrateClick(android.content.Context p3)
    {
        p3.getClass();
        if (android.os.Build$VERSION.SDK_INT < 29) {
            this.vibrate(p3, 20);
            return;
        } else {
            this.getVibrator(p3).vibrate(vw4.A());
            return;
        }
    }

    public final void vibrateDoubleClick(android.content.Context p9)
    {
        p9.getClass();
        if (android.os.Build$VERSION.SDK_INT < 29) {
            long[] v3 = new long[4];
            v3 = {0.0, 1.5e-322, 2.96e-322, 1.5e-322};
            com.yunke.lib_common.util.VibrationUtils.vibratePattern$default(this, p9, v3, 0, 0, 12, 0);
            return;
        } else {
            this.getVibrator(p9).vibrate(vw4.w());
            return;
        }
    }

    public final void vibrateHeavyClick(android.content.Context p3)
    {
        p3.getClass();
        if (android.os.Build$VERSION.SDK_INT < 29) {
            this.vibrate(p3, 50);
            return;
        } else {
            this.getVibrator(p3).vibrate(hu1.k());
            return;
        }
    }

    public final void vibratePattern(android.content.Context p6, long[] p7, int p8, int[] p9)
    {
        android.os.VibrationEffect v6_4;
        p6.getClass();
        p7.getClass();
        android.os.Vibrator v5_1 = this.getVibrator(p6);
        if ((android.os.Build$VERSION.SDK_INT < 29) || (p9 == null)) {
            v6_4 = android.os.VibrationEffect.createWaveform(p7, p8);
        } else {
            android.os.VibrationEffect v6_2 = new java.util.ArrayList(p9.length);
            int v0_1 = p9.length;
            int v2 = 0;
            while (v2 < v0_1) {
                v6_2.add(Integer.valueOf(kotlin.ranges.RangesKt.coerceIn(p9[v2], 0, 255)));
                v2++;
            }
            v6_4 = android.os.VibrationEffect.createWaveform(p7, kotlin.collections.CollectionsKt.C(v6_2), p8);
        }
        v5_1.vibrate(v6_4);
        return;
    }

    public final void vibrateTick(android.content.Context p3)
    {
        p3.getClass();
        if (android.os.Build$VERSION.SDK_INT < 29) {
            this.vibrate(p3, 10);
            return;
        } else {
            this.getVibrator(p3).vibrate(vw4.j());
            return;
        }
    }

    public final void vibrateWithAmplitude(android.content.Context p2, long p3, int p5)
    {
        p2.getClass();
        this.getVibrator(p2).vibrate(android.os.VibrationEffect.createOneShot(p3, kotlin.ranges.RangesKt.coerceIn(p5, 1, 255)));
        return;
    }
}
