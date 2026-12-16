package com.facebook.imageutils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: HeifFormatUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static volatile Class a;
    private static Class b;
    private static com.facebook.d.c c;
    private static com.facebook.d.c d;
    private static Method e;

    static {
        try {
            b = ZeusTransformUtils.forName("com.bytedance.fresco.heif.HeifDecoder", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (ClassNotFoundException e2) {
            com.facebook.common.d.a.b("HeifFormatUtil", "Heif init ", e2);
        }
    }

    public static int[] a(byte[] bArr, int i) {
        Class c2 = c();
        if (c2 == null) {
            return null;
        }
        try {
            if (e == null) {
                e = c2.getDeclaredMethod("parseSimpleMeta", byte[].class, Integer.TYPE);
            }
            Method method = e;
            if (method != null) {
                method.setAccessible(true);
                return (int[]) e.invoke(null, bArr, Integer.valueOf(i));
            }
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        return null;
    }

    public static com.facebook.d.c a() {
        com.facebook.d.c cVar = c;
        if (cVar != null) {
            return cVar;
        }
        Class cls = b;
        if (cls == null) {
            return null;
        }
        try {
            c = (com.facebook.d.c) ZeusTransformUtils.preCheckCast(cls.getDeclaredField("HEIF_FORMAT").get(null), com.facebook.d.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (IllegalAccessException e2) {
            com.facebook.common.d.a.b("HeifFormatUtil", "HeifFormat init ", e2);
        } catch (NoSuchFieldException e3) {
            com.facebook.common.d.a.b("HeifFormatUtil", "HeifFormat init ", e3);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return c;
    }

    public static com.facebook.d.c b() {
        com.facebook.d.c cVar = d;
        if (cVar != null) {
            return cVar;
        }
        Class cls = b;
        if (cls == null) {
            return null;
        }
        try {
            d = (com.facebook.d.c) ZeusTransformUtils.preCheckCast(cls.getDeclaredField("HEIF_FORMAT_ANIMATED").get(null), com.facebook.d.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (IllegalAccessException e2) {
            com.facebook.common.d.a.b("HeifFormatUtil", "HEIF_FORMAT_ANIMATED init ", e2);
        } catch (NoSuchFieldException e3) {
            com.facebook.common.d.a.b("HeifFormatUtil", "HEIF_FORMAT_ANIMATED init ", e3);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return d;
    }

    public static int[] a(InputStream inputStream) throws IOException {
        int available = inputStream.available();
        byte[] bArr = new byte[available];
        inputStream.reset();
        if (inputStream.read(bArr, 0, available) != -1) {
            return a(bArr, available);
        }
        return null;
    }

    private static synchronized Class c() {
        Class cls;
        synchronized (c.class) {
            if (a == null) {
                try {
                    a = ZeusTransformUtils.forName("com.bytedance.fresco.nativeheif.Heif", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                } catch (ClassNotFoundException e2) {
                    com.facebook.common.d.a.b("HeifFormatUtil", "Heif init ", e2);
                }
            }
            cls = a;
        }
        return cls;
    }
}
