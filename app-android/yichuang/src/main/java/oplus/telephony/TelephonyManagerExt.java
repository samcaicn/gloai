package oplus.telephony;

import android.app.ActivityThread;
import android.content.Context;
import android.telephony.TelephonyManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TelephonyManagerExt {
    public static boolean isConcurrentCallsPossible() {
        return TelephonyManager.isConcurrentCallsPossible();
    }

    public static boolean isDsdsMode() {
        return TelephonyManager.isDsdsMode();
    }

    public boolean isDsdaOrDsdsTransitionMode() {
        Context ct = ActivityThread.currentApplication().getApplicationContext();
        return isDsdaOrDsdsTransitionMode(ct);
    }

    public boolean isDsdaOrDsdsTransitionMode(Context context) {
        Context ct = context;
        if (ct == null) {
            ct = ActivityThread.currentApplication().getApplicationContext();
        }
        return TelephonyManager.from(ct).isDsdaOrDsdsTransitionMode();
    }

    public boolean isDsdsTransitionMode() {
        Context ct = ActivityThread.currentApplication().getApplicationContext();
        return isDsdsTransitionMode(ct);
    }

    public boolean isDsdsTransitionMode(Context context) {
        Context ct = context;
        if (ct == null) {
            ct = ActivityThread.currentApplication().getApplicationContext();
        }
        return TelephonyManager.from(ct).isDsdsTransitionMode();
    }

    public static boolean isDsdsTransitionSupported() {
        return TelephonyManager.isDsdsTransitionSupported();
    }
}
