package com.lynx.tasm.ui.image.b;

import android.graphics.Bitmap;
import android.util.Log;
import com.lynx.tasm.base.LLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: ByteDanceFrescoUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private static Method a;
    private static Method b;

    static {
        try {
            a = com.facebook.imagepipeline.common.c.class.getDeclaredMethod("a", Integer.TYPE);
        } catch (Throwable th) {
            LLog.e("Fresco", Log.getStackTraceString(th));
        }
        try {
            b = com.facebook.fresco.animation.b.a.class.getDeclaredMethod("a", com.facebook.fresco.animation.frame.c.class);
        } catch (Throwable th2) {
            LLog.e("Fresco", Log.getStackTraceString(th2));
        }
    }

    public static com.facebook.imagepipeline.k.c a(com.facebook.imagepipeline.k.c cVar) {
        return a(cVar, Bitmap.Config.ARGB_8888);
    }

    public static com.facebook.imagepipeline.k.c a(com.facebook.imagepipeline.k.c cVar, Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        com.facebook.imagepipeline.common.c a2 = new com.facebook.imagepipeline.common.c().a(config);
        Method method = a;
        if (method != null) {
            try {
                method.invoke(a2, 0);
            } catch (IllegalAccessException e2) {
                LLog.e("Fresco", Log.getStackTraceString(e2));
            } catch (InvocationTargetException e3) {
                LLog.e("Fresco", Log.getStackTraceString(e3));
            }
        }
        cVar.a(a2.l());
        return cVar;
    }

    public static void a(com.facebook.fresco.animation.b.a aVar) {
        if (b == null) {
            return;
        }
        try {
            b.invoke(aVar, new com.facebook.fresco.animation.frame.a(aVar.b()));
        } catch (IllegalAccessException e2) {
            LLog.e("Fresco", Log.getStackTraceString(e2));
        } catch (InvocationTargetException e3) {
            LLog.e("Fresco", Log.getStackTraceString(e3));
        }
    }
}
