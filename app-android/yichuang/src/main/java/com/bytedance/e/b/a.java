package com.bytedance.e.b;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.e.b.a.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BlankUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static b a = new b();

    /* compiled from: BlankUtils.java */
    /* renamed from: com.bytedance.e.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0058a {
        public int b;
        public long c;
        public String e;
        public Bitmap.Config g;
        public int a = 3;
        public int d = -1;
        public int f = 0;
    }

    public static C0058a a(View view) {
        return a(view, new com.bytedance.e.b.a.a());
    }

    private static boolean a(int i, int i2, C0058a c0058a) {
        if (i > 0 && i2 > 0) {
            return true;
        }
        Log.w("BlankDetectWebViewUtils", "width and height must be > 0");
        c0058a.d = 4;
        c0058a.e = "width and height must be > 0";
        c0058a.a = 3;
        return false;
    }

    private static boolean a(View view, C0058a c0058a) {
        if (view != null) {
            return true;
        }
        c0058a.d = 1;
        c0058a.e = "view is null.";
        c0058a.a = 3;
        return false;
    }

    public static C0058a a(View view, com.bytedance.e.b.a.b bVar) {
        com.bytedance.e.b.a.b bVar2 = (com.bytedance.e.b.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.e.b.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        C0058a c0058a = new C0058a();
        if (!a(view, c0058a)) {
            return c0058a;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null || ZeusTransformUtils.getResources(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) == null) {
            c0058a.d = 4;
            c0058a.e = "context or context.getResources is null";
            c0058a.a = 3;
            return c0058a;
        }
        if (!a(view.getWidth(), view.getHeight(), c0058a)) {
            return c0058a;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            c0058a.d = 2;
            c0058a.e = "current thread is not main thread.";
            c0058a.a = 3;
            return c0058a;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            a(view, bVar2, c0058a);
            return c0058a;
        } catch (Throwable th) {
            Log.e("BlankDetectWebViewUtils", "isViewPureColor", th);
            c0058a.d = 4;
            c0058a.e = th.getMessage();
            c0058a.a = 3;
            c0058a.c = System.currentTimeMillis() - currentTimeMillis;
            return c0058a;
        }
    }

    private static void a(View view, com.bytedance.e.b.a.b bVar, C0058a c0058a) {
        com.bytedance.e.b.a.b bVar2 = (com.bytedance.e.b.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.e.b.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long currentTimeMillis = System.currentTimeMillis();
        c a2 = bVar2.a(view);
        a(a2.a, c0058a);
        bVar2.b(view);
        c0058a.f = a2.b;
        c0058a.c = System.currentTimeMillis() - currentTimeMillis;
    }

    private static void a(Bitmap bitmap, C0058a c0058a) {
        if (bitmap != null) {
            c0058a.g = bitmap.getConfig();
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            int pixel = bitmap.getPixel(0, 0);
            c0058a.b = pixel;
            a.a(pixel);
            c0058a.a = a.a(bitmap) ? 1 : 2;
            return;
        }
        c0058a.d = 3;
        c0058a.e = "bitmap is null.";
        c0058a.a = 3;
    }
}
