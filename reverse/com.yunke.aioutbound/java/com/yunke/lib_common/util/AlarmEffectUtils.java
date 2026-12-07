package com.yunke.lib_common.util;
public final class AlarmEffectUtils {
    public static final com.yunke.lib_common.util.AlarmEffectUtils INSTANCE;
    private static final android.os.Handler handler;
    private static boolean isAlarmActive;

    static AlarmEffectUtils()
    {
        com.yunke.lib_common.util.AlarmEffectUtils.INSTANCE = new com.yunke.lib_common.util.AlarmEffectUtils();
        com.yunke.lib_common.util.AlarmEffectUtils.handler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    private AlarmEffectUtils()
    {
        return;
    }

    public static synthetic void a(android.content.Context p0)
    {
        com.yunke.lib_common.util.AlarmEffectUtils.triggerAlarmEffect$lambda$0(p0);
        return;
    }

    public static synthetic void b()
    {
        com.yunke.lib_common.util.AlarmEffectUtils.triggerAlarmPattern$lambda$0();
        return;
    }

    public static synthetic void triggerAlarmEffect$default(com.yunke.lib_common.util.AlarmEffectUtils p0, android.content.Context p1, long p2, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1000;
        }
        p0.triggerAlarmEffect(p1, p2);
        return;
    }

    private static final void triggerAlarmEffect$lambda$0(android.content.Context p2)
    {
        com.yunke.lib_common.util.FlashlightUtils.INSTANCE.setFlashlight(p2, 0);
        com.yunke.lib_common.util.AlarmEffectUtils.isAlarmActive = 0;
        return;
    }

    private static final void triggerAlarmEffect$lambda$1()
    {
        com.yunke.lib_common.util.AlarmEffectUtils.isAlarmActive = 0;
        return;
    }

    public static synthetic void triggerAlarmPattern$default(com.yunke.lib_common.util.AlarmEffectUtils p0, android.content.Context p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 5;
        }
        p0.triggerAlarmPattern(p1, p2);
        return;
    }

    private static final void triggerAlarmPattern$lambda$0()
    {
        com.yunke.lib_common.util.AlarmEffectUtils.isAlarmActive = 0;
        return;
    }

    public final boolean isAlarmActive()
    {
        return com.yunke.lib_common.util.AlarmEffectUtils.isAlarmActive;
    }

    public final void stopAllEffects(android.content.Context p1)
    {
        p1.getClass();
        com.yunke.lib_common.util.AlarmEffectUtils.isAlarmActive = 0;
        com.yunke.lib_common.util.VibrationUtils.INSTANCE.cancel(p1);
        com.yunke.lib_common.util.FlashlightUtils.INSTANCE.safeTurnOff(p1);
        com.yunke.lib_common.util.AlarmEffectUtils.handler.removeCallbacksAndMessages(0);
        return;
    }

    public final void triggerAlarmEffect(android.content.Context p3, long p4)
    {
        p3.getClass();
        if (!com.yunke.lib_common.util.AlarmEffectUtils.isAlarmActive) {
            com.yunke.lib_common.util.AlarmEffectUtils.isAlarmActive = 1;
            com.yunke.lib_common.util.VibrationUtils.INSTANCE.vibrate(p3, p4);
            com.yunke.lib_common.util.FlashlightUtils.INSTANCE.setFlashlight(p3, 1);
            com.yunke.lib_common.util.AlarmEffectUtils.handler.postDelayed(new f1(p3, 1), p4);
            return;
        } else {
            return;
        }
    }

    public final void triggerAlarmPattern(android.content.Context p15, int p16)
    {
        p15.getClass();
        if (!com.yunke.lib_common.util.AlarmEffectUtils.isAlarmActive) {
            com.yunke.lib_common.util.AlarmEffectUtils.isAlarmActive = 1;
            g1 v2_3 = new long[3];
            v2_3 = {0.0, 1.48e-321, 9.9e-322};
            com.yunke.lib_common.util.VibrationUtils.vibratePattern$default(com.yunke.lib_common.util.VibrationUtils.INSTANCE, p15, v2_3, 0, 0, 8, 0);
            com.yunke.lib_common.util.FlashlightUtils.INSTANCE.blinkFlashlight(p15, 300, p16, 200);
            com.yunke.lib_common.util.AlarmEffectUtils.handler.postDelayed(new g1(5), (500 * ((long) p16)));
            return;
        } else {
            return;
        }
    }
}
