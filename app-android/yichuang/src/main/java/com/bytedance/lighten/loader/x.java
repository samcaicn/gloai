package com.bytedance.lighten.loader;

import android.app.ActivityManager;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.lighten.a.e;
import com.facebook.drawee.e.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: Utils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class x {

    /* compiled from: Utils.java */
    /* renamed from: com.bytedance.lighten.loader.x$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.c.values().length];
            a = iArr;
            try {
                iArr[e.c.BITMAP_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e.c.OVERLAY_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static e.a a(e.c cVar) {
        int i = AnonymousClass1.a[cVar.ordinal()];
        if (i == 1) {
            return e.a.BITMAP_ONLY;
        }
        if (i == 2) {
            return e.a.OVERLAY_COLOR;
        }
        return e.a.BITMAP_ONLY;
    }

    public static int a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ActivityManager activityManager = (ActivityManager) ZeusTransformUtils.preCheckCast(a(context2, "activity"), ActivityManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int largeMemoryClass = (int) ((((context2.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass()) * 1048576) / 10);
        int b = b(context2);
        if (largeMemoryClass > b) {
            return b;
        }
        if (largeMemoryClass < 6291456) {
            return 6291456;
        }
        return largeMemoryClass;
    }

    private static int b(Context context) {
        WindowManager windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("window"), WindowManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels * displayMetrics.heightPixels * 4 * 4;
    }

    static <T> T a(Context context, String str) {
        return (T) ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService(str);
    }
}
