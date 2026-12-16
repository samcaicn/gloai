package com.oplus.wrapper.view;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RotationPolicy {
    public static final int NATURAL_ROTATION = getNaturalRotation();

    private RotationPolicy() {
    }

    private static int getNaturalRotation() {
        return 0;
    }

    public static boolean isRotationSupported(Context context) {
        return com.android.internal.view.RotationPolicy.isRotationSupported(context);
    }

    @Deprecated
    public static void setRotationLock(Context context, boolean enabled) {
    }

    public static void setRotationLock(Context context, boolean enabled, String caller) {
        com.android.internal.view.RotationPolicy.setRotationLock(context, enabled, caller);
    }

    public static boolean isRotationLocked(Context context) {
        return com.android.internal.view.RotationPolicy.isRotationLocked(context);
    }

    @Deprecated
    public static void setRotationLockAtAngle(Context context, boolean enabled, int rotation) {
    }

    public static void setRotationLockAtAngle(Context context, boolean enabled, int rotation, String caller) {
        com.android.internal.view.RotationPolicy.setRotationLockAtAngle(context, enabled, rotation, caller);
    }
}
