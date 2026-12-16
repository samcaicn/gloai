package com.bytedance.android.livesdk.push.ui;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OnSwipeListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends GestureDetector.SimpleOnGestureListener {
    public boolean a(EnumC0006a enumC0006a) {
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return a(a(motionEvent.getX(), motionEvent.getY(), motionEvent2.getX(), motionEvent2.getY()));
    }

    public EnumC0006a a(float f, float f2, float f3, float f4) {
        return EnumC0006a.a(b(f, f2, f3, f4));
    }

    public double b(float f, float f2, float f3, float f4) {
        return ((((Math.atan2(f2 - f4, f3 - f) + 3.141592653589793d) * 180.0d) / 3.141592653589793d) + 180.0d) % 360.0d;
    }

    /* compiled from: OnSwipeListener.java */
    /* renamed from: com.bytedance.android.livesdk.push.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum EnumC0006a {
        up,
        down,
        left,
        right;

        private static boolean a(double d, float f, float f2) {
            return d >= ((double) f) && d < ((double) f2);
        }

        public static EnumC0006a valueOf(String str) {
            return (EnumC0006a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0006a.class, str), EnumC0006a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public static EnumC0006a a(double d) {
            if (a(d, 45.0f, 135.0f)) {
                return up;
            }
            if (a(d, 0.0f, 45.0f) || a(d, 315.0f, 360.0f)) {
                return right;
            }
            if (a(d, 225.0f, 315.0f)) {
                return down;
            }
            return left;
        }
    }
}
