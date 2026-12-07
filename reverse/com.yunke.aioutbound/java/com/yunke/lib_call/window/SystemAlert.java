package com.yunke.lib_call.window;
public final class SystemAlert {
    public static final com.yunke.lib_call.window.SystemAlert INSTANCE = None;
    public static final String SESSION_NEXT_DIAL = "next_dial";
    public static final String SESSION_SCHEDULED = "scheduled";
    private static final String TAG = "SystemAlert";
    private static volatile com.yunke.lib_call.window.MessageWindow countdown;
    private static volatile String countdownSession;
    private static volatile boolean countdownToasted;
    private static volatile boolean countdownUserDismissed;
    private static final android.os.Handler mainHandler;
    private static volatile com.yunke.lib_call.window.MessageWindow showing;

    static SystemAlert()
    {
        com.yunke.lib_call.window.SystemAlert.INSTANCE = new com.yunke.lib_call.window.SystemAlert();
        com.yunke.lib_call.window.SystemAlert.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    private SystemAlert()
    {
        return;
    }

    public static synthetic kotlin.Unit a()
    {
        return com.yunke.lib_call.window.SystemAlert.showOrUpdateCountdown$lambda$0();
    }

    public static final synthetic void access$setCountdown$p(com.yunke.lib_call.window.MessageWindow p0)
    {
        com.yunke.lib_call.window.SystemAlert.countdown = p0;
        return;
    }

    public static final synthetic void access$setCountdownUserDismissed$p(boolean p0)
    {
        com.yunke.lib_call.window.SystemAlert.countdownUserDismissed = p0;
        return;
    }

    public static final synthetic void access$setShowing$p(com.yunke.lib_call.window.MessageWindow p0)
    {
        com.yunke.lib_call.window.SystemAlert.showing = p0;
        return;
    }

    public static synthetic void b(android.content.Context p0, String p1, String p2, String p3, String p4, kotlin.jvm.functions.Function0 p5, kotlin.jvm.functions.Function0 p6)
    {
        com.yunke.lib_call.window.SystemAlert.show$lambda$3(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic kotlin.Unit c()
    {
        return com.yunke.lib_call.window.SystemAlert.show$lambda$0();
    }

    public static synthetic void d(String p0)
    {
        com.yunke.lib_call.window.SystemAlert.finishCountdownSession$lambda$0(p0);
        return;
    }

    private final void dismissCountdownInternal()
    {
        Object v1_0 = com.yunke.lib_call.window.SystemAlert.countdown;
        if (v1_0 != null) {
            com.yunke.lib_call.window.SystemAlert.countdown = 0;
            try {
                v1_0.dismiss();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                return;
            } catch (Object v1_3) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_3));
                return;
            }
        } else {
            return;
        }
    }

    private final void dismissInternal()
    {
        Object v1_0 = com.yunke.lib_call.window.SystemAlert.showing;
        if (v1_0 != null) {
            com.yunke.lib_call.window.SystemAlert.showing = 0;
            try {
                v1_0.dismiss();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                return;
            } catch (Object v1_3) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_3));
                return;
            }
        } else {
            return;
        }
    }

    public static synthetic kotlin.Unit e()
    {
        return com.yunke.lib_call.window.SystemAlert.show$lambda$1();
    }

    public static synthetic void f(String p0, android.content.Context p1, String p2, String p3, String p4, String p5, kotlin.jvm.functions.Function0 p6, kotlin.jvm.functions.Function0 p7)
    {
        com.yunke.lib_call.window.SystemAlert.showOrUpdateCountdown$lambda$2(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic void finishCountdownSession$default(com.yunke.lib_call.window.SystemAlert p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.finishCountdownSession(p1);
        return;
    }

    private static final void finishCountdownSession$lambda$0(String p1)
    {
        if ((!p1) || ((com.yunke.lib_call.window.SystemAlert.countdownSession == null) || (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.lib_call.window.SystemAlert.countdownSession, p1)))) {
            com.yunke.lib_call.window.SystemAlert.countdownUserDismissed = 0;
            com.yunke.lib_call.window.SystemAlert.countdownSession = 0;
            com.yunke.lib_call.window.SystemAlert.INSTANCE.dismissCountdownInternal();
            return;
        } else {
            return;
        }
    }

    public static synthetic kotlin.Unit g()
    {
        return com.yunke.lib_call.window.SystemAlert.showOrUpdateCountdown$lambda$1();
    }

    public static synthetic void show$default(com.yunke.lib_call.window.SystemAlert p1, String p2, String p3, String p4, String p5, kotlin.jvm.functions.Function0 p6, kotlin.jvm.functions.Function0 p7, int p8, Object p9)
    {
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = new yo1(26);
        }
        if ((p8 & 32) != 0) {
            p7 = new yo1(27);
        }
        p1.show(p2, p3, p4, p5, p6, p7);
        return;
    }

    private static final kotlin.Unit show$lambda$0()
    {
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit show$lambda$1()
    {
        return kotlin.Unit.INSTANCE;
    }

    private static final void show$lambda$3(android.content.Context p8, String p9, String p10, String p11, String p12, kotlin.jvm.functions.Function0 p13, kotlin.jvm.functions.Function0 p14)
    {
        if (android.provider.Settings.canDrawOverlays(p8)) {
            com.yunke.lib_call.window.SystemAlert.INSTANCE.dismissCountdownInternal().dismissInternal();
            if (p11 == null) {
                p11 = p8.getString(com.yunke.lib_common.R$string.i_know);
                p11.getClass();
            }
            String v8_3 = new com.yunke.lib_call.window.MessageWindow(p8, new com.yunke.lib_call.window.SystemAlert$show$3$window$1(p13, p14));
            v8_3.setTitleText(p9);
            v8_3.setContent(p10);
            v8_3.setConfirmText(p11);
            if ((p12 != null) && (!kotlin.text.StringsKt.isBlank(p12))) {
                v8_3.setResetText(p12);
            } else {
                v8_3.setConfirmVisible(1);
            }
            com.yunke.lib_call.window.SystemAlert.showing = v8_3;
            v8_3.show();
            String v8_5 = new StringBuilder("显示系统弹窗 title=");
            v8_5.append(p9);
            com.yunke.lib_common.util.LogUtil.w("SystemAlert", v8_5.toString());
            return;
        } else {
            qq0.s("无悬浮窗权限，降级 Toast title=", p9, " content=", p10, "SystemAlert");
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p8, p10, 0, 4, 0);
            return;
        }
    }

    public static synthetic void showOrUpdateCountdown$default(com.yunke.lib_call.window.SystemAlert p1, String p2, String p3, String p4, String p5, String p6, kotlin.jvm.functions.Function0 p7, kotlin.jvm.functions.Function0 p8, int p9, Object p10)
    {
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = new yo1(24);
        }
        if ((p9 & 64) != 0) {
            p8 = new yo1(25);
        }
        p1.showOrUpdateCountdown(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    private static final kotlin.Unit showOrUpdateCountdown$lambda$0()
    {
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit showOrUpdateCountdown$lambda$1()
    {
        return kotlin.Unit.INSTANCE;
    }

    private static final void showOrUpdateCountdown$lambda$2(String p8, android.content.Context p9, String p10, String p11, String p12, String p13, kotlin.jvm.functions.Function0 p14, kotlin.jvm.functions.Function0 p15)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.lib_call.window.SystemAlert.countdownSession, p8)) {
            com.yunke.lib_call.window.SystemAlert.countdownUserDismissed = 0;
            com.yunke.lib_call.window.SystemAlert.countdownToasted = 0;
            com.yunke.lib_call.window.SystemAlert.INSTANCE.dismissCountdownInternal();
            com.yunke.lib_call.window.SystemAlert.countdownSession = p8;
        }
        if (!com.yunke.lib_call.window.SystemAlert.countdownUserDismissed) {
            if (android.provider.Settings.canDrawOverlays(p9)) {
                com.yunke.lib_call.window.SystemAlert.INSTANCE.dismissInternal();
                StringBuilder v9_2 = com.yunke.lib_call.window.SystemAlert.countdown;
                if ((v9_2 == null) || (!v9_2.isShowing())) {
                    StringBuilder v9_4 = new com.yunke.lib_call.window.MessageWindow(p9, new com.yunke.lib_call.window.SystemAlert$showOrUpdateCountdown$3$window$1(p14, p15));
                    v9_4.setTitleText(p11);
                    v9_4.setContent(p10);
                    if (((p12 == null) || (kotlin.text.StringsKt.isBlank(p12))) && ((p13 != null) && (!kotlin.text.StringsKt.isBlank(p13)))) {
                        v9_4.applyScheduledCountdownPauseLayout(p13);
                    } else {
                        if (p12 == null) {
                            p12 = p9.getString(com.yunke.lib_common.R$string.i_know);
                            p12.getClass();
                        }
                        v9_4.setConfirmText(p12);
                        if ((p13 != null) && (!kotlin.text.StringsKt.isBlank(p13))) {
                            v9_4.setResetText(p13);
                        } else {
                            v9_4.setConfirmVisible(1);
                        }
                    }
                    com.yunke.lib_call.window.SystemAlert.countdown = v9_4;
                    v9_4.show();
                    StringBuilder v9_6 = new StringBuilder("显示倒计时弹窗 session=");
                    v9_6.append(p8);
                    com.yunke.lib_common.util.LogUtil.w("SystemAlert", v9_6.toString());
                    return;
                } else {
                    v9_2.setContent(p10);
                    return;
                }
            } else {
                if (!com.yunke.lib_call.window.SystemAlert.countdownToasted) {
                    com.yunke.lib_call.window.SystemAlert.countdownToasted = 1;
                    qq0.s("无悬浮窗权限，倒计时降级 Toast session=", p8, " content=", p10, "SystemAlert");
                    com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p9, p10, 0, 4, 0);
                }
            }
        }
        return;
    }

    public final void dismiss()
    {
        Object v1_0 = com.yunke.lib_call.window.SystemAlert.showing;
        if (v1_0 != null) {
            com.yunke.lib_call.window.SystemAlert.showing = 0;
            try {
                v1_0.dismiss();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                return;
            } catch (Object v1_3) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_3));
                return;
            }
        } else {
            return;
        }
    }

    public final void finishCountdownSession(String p3)
    {
        com.yunke.lib_call.window.SystemAlert.mainHandler.post(new h51(p3, 10));
        return;
    }

    public final String formatClock(int p1)
    {
        String v0_4 = kotlin.ranges.RangesKt.coerceAtLeast(p1, 0);
        return String.format("%02d:%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf((v0_4 / 60)), Integer.valueOf((v0_4 % 60))}), 2));
    }

    public final void show(String p9, String p10, String p11, String p12, kotlin.jvm.functions.Function0 p13, kotlin.jvm.functions.Function0 p14)
    {
        p9.getClass();
        p10.getClass();
        p13.getClass();
        p14.getClass();
        android.content.Context v1 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
        if (v1 != null) {
            com.yunke.lib_call.window.SystemAlert.mainHandler.post(new tg4(v1, p9, p10, p11, p12, p13, p14));
            return;
        } else {
            qq0.s("无 context，放弃弹窗 title=", p9, " content=", p10, "SystemAlert");
            return;
        }
    }

    public final void showOrUpdateCountdown(String p10, String p11, String p12, String p13, String p14, kotlin.jvm.functions.Function0 p15, kotlin.jvm.functions.Function0 p16)
    {
        p10.getClass();
        p11.getClass();
        p12.getClass();
        p15.getClass();
        p16.getClass();
        android.content.Context v2 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
        if (v2 != null) {
            com.yunke.lib_call.window.SystemAlert.mainHandler.post(new sg4(p10, v2, p12, p11, p13, p14, p15, p16));
            return;
        } else {
            return;
        }
    }
}
