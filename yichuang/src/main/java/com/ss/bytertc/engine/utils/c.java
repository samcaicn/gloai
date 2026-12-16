package com.ss.bytertc.engine.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: LogUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private static AtomicReference<b> a = new AtomicReference<>();
    private static String b = null;
    private static a c = a.LOG_LEVEL_INFO;

    /* renamed from: d, reason: collision with root package name */
    private static String f1018d = null;

    /* compiled from: LogUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface b {
        void onLoggerMessage(a aVar, String str, Throwable th);
    }

    /* compiled from: LogUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum a {
        LOG_LEVEL_TRACE,
        LOG_LEVEL_DEBUG,
        LOG_LEVEL_INFO,
        LOG_LEVEL_WARNING,
        LOG_LEVEL_ERROR;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public static void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (bVar2 != null) {
            a.set(bVar2);
        } else {
            a.compareAndSet(a(), null);
        }
    }

    private static b a() {
        return (b) ZeusTransformUtils.preCheckCast(a.get(), b.class, "com.byted.broadcast.lite");
    }

    private static void a(a aVar, String str, Throwable th) {
        b a2;
        if (a == null || (a2 = a()) == null) {
            return;
        }
        a2.onLoggerMessage(aVar, str, th);
    }

    public static void a(String str, String str2) {
        if (a.LOG_LEVEL_DEBUG.compareTo(c) >= 0) {
            a(a.LOG_LEVEL_DEBUG, String.format("[%s:%s]:%s", "ByteRTC", str, String.format("[msg:%s]", str2)), (Throwable) null);
        }
    }

    public static void b(String str, String str2) {
        if (a.LOG_LEVEL_INFO.compareTo(c) >= 0) {
            a(a.LOG_LEVEL_INFO, String.format("[%s:%s]:%s", "ByteRTC", str, String.format("[msg:%s]", str2)), (Throwable) null);
        }
    }

    public static void c(String str, String str2) {
        if (a.LOG_LEVEL_WARNING.compareTo(c) >= 0) {
            a(a.LOG_LEVEL_WARNING, String.format("[%s:%s]:%s", "ByteRTC", str, String.format("[msg:%s]", str2)), (Throwable) null);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (a.LOG_LEVEL_WARNING.compareTo(c) >= 0) {
            a(a.LOG_LEVEL_WARNING, String.format("[%s:%s]:%s", "ByteRTC", str, String.format("[msg:%s]", str2)), th);
        }
    }

    public static void d(String str, String str2) {
        if (a.LOG_LEVEL_ERROR.compareTo(c) >= 0) {
            a(a.LOG_LEVEL_ERROR, String.format("[%s:%s]:%s", "ByteRTC", str, String.format("[msg:%s]", str2)), (Throwable) null);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (a.LOG_LEVEL_ERROR.compareTo(c) >= 0) {
            a(a.LOG_LEVEL_ERROR, String.format("[%s:%s]:%s", "ByteRTC", str, String.format("[msg:%s]", str2)), th);
        }
    }
}
