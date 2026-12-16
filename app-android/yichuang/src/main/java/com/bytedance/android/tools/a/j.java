package com.bytedance.android.tools.a;

import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;

/* compiled from: Utils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class j {
    private static Class a;
    private static Method b;
    private static Class c;
    private static Method d;
    private static Method e;
    private static Class f;
    private static Method g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(MappedByteBuffer mappedByteBuffer) {
        if (mappedByteBuffer == null) {
            return;
        }
        mappedByteBuffer.force();
        if (Build.VERSION.SDK_INT <= 17) {
            b(mappedByteBuffer);
        } else if (Build.VERSION.SDK_INT < 23) {
            c(mappedByteBuffer);
        } else {
            d(mappedByteBuffer);
        }
    }

    private static void b(final MappedByteBuffer mappedByteBuffer) {
        AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: com.bytedance.android.tools.a.j.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                try {
                    if (j.a == null) {
                        Class unused = j.a = ZeusTransformUtils.forName("java.nio.MappedByteBufferAdapter", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    }
                    if (j.b == null) {
                        Method unused2 = j.b = j.a.getMethod("free", new Class[0]);
                    }
                    j.b.setAccessible(true);
                    j.b.invoke(mappedByteBuffer, new Object[0]);
                    return null;
                } catch (Exception e2) {
                    b.a("Unable to unmap MappedByteBuffer! API: " + Build.VERSION.SDK_INT, e2);
                    return null;
                }
            }
        });
    }

    private static void c(final MappedByteBuffer mappedByteBuffer) {
        AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: com.bytedance.android.tools.a.j.2
            @Override // java.security.PrivilegedAction
            public Object run() {
                try {
                    if (j.c == null) {
                        Class unused = j.c = ZeusTransformUtils.forName("java.nio.DirectByteBuffer", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    }
                    if (j.d == null) {
                        Method unused2 = j.d = j.c.getMethod("free", new Class[0]);
                    }
                    j.d.setAccessible(true);
                    j.d.invoke(mappedByteBuffer, new Object[0]);
                    return null;
                } catch (Exception e2) {
                    b.a("Unable to unmap MappedByteBuffer! API: " + Build.VERSION.SDK_INT, e2);
                    return null;
                }
            }
        });
    }

    private static void d(final MappedByteBuffer mappedByteBuffer) {
        AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: com.bytedance.android.tools.a.j.3
            @Override // java.security.PrivilegedAction
            public Object run() {
                try {
                    if (j.e == null) {
                        Method unused = j.e = mappedByteBuffer.getClass().getMethod("cleaner", new Class[0]);
                    }
                    if (j.f == null) {
                        Class unused2 = j.f = ZeusTransformUtils.forName("sun.misc.Cleaner", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    }
                    if (j.g == null) {
                        Method unused3 = j.g = j.f.getMethod("clean", new Class[0]);
                    }
                    j.e.setAccessible(true);
                    j.g.setAccessible(true);
                    j.g.invoke(j.e.invoke(mappedByteBuffer, new Object[0]), new Object[0]);
                    return null;
                } catch (Exception e2) {
                    b.a("Unable to unmap MappedByteBuffer! API: " + Build.VERSION.SDK_INT, e2);
                    return null;
                }
            }
        });
    }
}
