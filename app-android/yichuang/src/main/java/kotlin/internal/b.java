package kotlin.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.text.n;

/* compiled from: PlatformImplementations.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0001\u001a\"\u0010\b\u001a\u0002H\t\"\n\b\u0000\u0010\t\u0018\u0001*\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0083\b¢\u0006\u0002\u0010\f\u001a\b\u0010\r\u001a\u00020\u0005H\u0002\"\u0010\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"IMPLEMENTATIONS", "Lkotlin/internal/PlatformImplementations;", "apiVersionIsAtLeast", "", "major", "", "minor", "patch", "castToBaseType", "T", "", "instance", "(Ljava/lang/Object;)Ljava/lang/Object;", "getJavaVersion", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1}, xi = 48)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b {
    public static final PlatformImplementations a;

    static {
        PlatformImplementations platformImplementations;
        Object newInstance;
        Object newInstance2;
        int a2 = a();
        if (a2 >= 65544 || a2 < 65536) {
            try {
                try {
                    newInstance = ZeusTransformUtils.forName("kotlin.internal.jdk8.JDK8PlatformImplementations", "com.byted.broadcast.lite").newInstance();
                    l.c(newInstance, "forName(\"kotlin.internal…entations\").newInstance()");
                } catch (ClassNotFoundException unused) {
                }
            } catch (ClassNotFoundException unused2) {
                Object newInstance3 = ZeusTransformUtils.forName("kotlin.internal.JRE8PlatformImplementations", "com.byted.broadcast.lite").newInstance();
                l.c(newInstance3, "forName(\"kotlin.internal…entations\").newInstance()");
                try {
                    if (newInstance3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                    }
                    platformImplementations = (PlatformImplementations) ZeusTransformUtils.preCheckCast(newInstance3, PlatformImplementations.class, "com.byted.broadcast.lite");
                } catch (ClassCastException e2) {
                    ClassLoader classLoader = newInstance3.getClass().getClassLoader();
                    ClassLoader classLoader2 = PlatformImplementations.class.getClassLoader();
                    if (l.a(classLoader, classLoader2)) {
                        throw e2;
                    }
                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader + ", base type classloader: " + classLoader2, (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
                }
            }
            try {
                if (newInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                }
                platformImplementations = (PlatformImplementations) ZeusTransformUtils.preCheckCast(newInstance, PlatformImplementations.class, "com.byted.broadcast.lite");
                a = platformImplementations;
            } catch (ClassCastException e3) {
                ClassLoader classLoader3 = newInstance.getClass().getClassLoader();
                ClassLoader classLoader4 = PlatformImplementations.class.getClassLoader();
                if (l.a(classLoader3, classLoader4)) {
                    throw e3;
                }
                throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader3 + ", base type classloader: " + classLoader4, (Throwable) ZeusTransformUtils.preCheckCast(e3, Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        if (a2 >= 65543 || a2 < 65536) {
            try {
                newInstance2 = ZeusTransformUtils.forName("kotlin.internal.jdk7.JDK7PlatformImplementations", "com.byted.broadcast.lite").newInstance();
                l.c(newInstance2, "forName(\"kotlin.internal…entations\").newInstance()");
                try {
                } catch (ClassCastException e4) {
                    ClassLoader classLoader5 = newInstance2.getClass().getClassLoader();
                    ClassLoader classLoader6 = PlatformImplementations.class.getClassLoader();
                    if (l.a(classLoader5, classLoader6)) {
                        throw e4;
                    }
                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader5 + ", base type classloader: " + classLoader6, (Throwable) ZeusTransformUtils.preCheckCast(e4, Throwable.class, "com.byted.broadcast.lite"));
                }
            } catch (ClassNotFoundException unused3) {
                Object newInstance4 = ZeusTransformUtils.forName("kotlin.internal.JRE7PlatformImplementations", "com.byted.broadcast.lite").newInstance();
                l.c(newInstance4, "forName(\"kotlin.internal…entations\").newInstance()");
                try {
                    if (newInstance4 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                    }
                    platformImplementations = (PlatformImplementations) ZeusTransformUtils.preCheckCast(newInstance4, PlatformImplementations.class, "com.byted.broadcast.lite");
                } catch (ClassCastException e5) {
                    ClassLoader classLoader7 = newInstance4.getClass().getClassLoader();
                    ClassLoader classLoader8 = PlatformImplementations.class.getClassLoader();
                    if (l.a(classLoader7, classLoader8)) {
                        throw e5;
                    }
                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader7 + ", base type classloader: " + classLoader8, (Throwable) ZeusTransformUtils.preCheckCast(e5, Throwable.class, "com.byted.broadcast.lite"));
                }
            }
            if (newInstance2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
            }
            platformImplementations = (PlatformImplementations) ZeusTransformUtils.preCheckCast(newInstance2, PlatformImplementations.class, "com.byted.broadcast.lite");
            a = platformImplementations;
        }
        platformImplementations = new PlatformImplementations();
        a = platformImplementations;
    }

    private static final int a() {
        String property = System.getProperty("java.specification.version");
        if (property == null) {
            return 65542;
        }
        int a2 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(property, CharSequence.class, "com.byted.broadcast.lite"), '.', 0, false, 6, (Object) null);
        if (a2 < 0) {
            try {
                return Integer.parseInt(property) * 65536;
            } catch (NumberFormatException unused) {
                return 65542;
            }
        }
        int i = a2 + 1;
        int a3 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(property, CharSequence.class, "com.byted.broadcast.lite"), '.', i, false, 4, (Object) null);
        if (a3 < 0) {
            a3 = property.length();
        }
        String substring = property.substring(0, a2);
        l.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        String substring2 = property.substring(i, a3);
        l.c(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
        try {
            return (Integer.parseInt(substring) * 65536) + Integer.parseInt(substring2);
        } catch (NumberFormatException unused2) {
            return 65542;
        }
    }
}
