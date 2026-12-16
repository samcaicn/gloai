package kotlin.jvm.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import kotlin.KotlinNullPointerException;
import kotlin.UninitializedPropertyAccessException;

/* compiled from: Intrinsics.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class l {
    public static int a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static int a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    private l() {
    }

    public static String a(String str, Object obj) {
        return str + obj;
    }

    public static void a(Object obj) {
        if (obj == null) {
            b();
        }
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            a(str);
        }
    }

    public static void a() {
        throw ((KotlinNullPointerException) ZeusTransformUtils.preCheckCast(a(new KotlinNullPointerException()), KotlinNullPointerException.class, "com.byted.broadcast.lite"));
    }

    public static void b() {
        throw ((NullPointerException) ZeusTransformUtils.preCheckCast(a(new NullPointerException()), NullPointerException.class, "com.byted.broadcast.lite"));
    }

    public static void a(String str) {
        throw ((NullPointerException) ZeusTransformUtils.preCheckCast(a(new NullPointerException(str)), NullPointerException.class, "com.byted.broadcast.lite"));
    }

    public static void b(String str) {
        throw ((UninitializedPropertyAccessException) ZeusTransformUtils.preCheckCast(a(new UninitializedPropertyAccessException(str)), UninitializedPropertyAccessException.class, "com.byted.broadcast.lite"));
    }

    public static void c(String str) {
        b("lateinit property " + str + " has not been initialized");
    }

    public static void b(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) ZeusTransformUtils.preCheckCast(a(new IllegalStateException(str + " must not be null")), IllegalStateException.class, "com.byted.broadcast.lite"));
    }

    public static void c(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) ZeusTransformUtils.preCheckCast(a(new NullPointerException(str + " must not be null")), NullPointerException.class, "com.byted.broadcast.lite"));
    }

    public static void d(Object obj, String str) {
        if (obj == null) {
            e(str);
        }
    }

    public static void e(Object obj, String str) {
        if (obj == null) {
            f(str);
        }
    }

    private static void e(String str) {
        throw ((IllegalArgumentException) ZeusTransformUtils.preCheckCast(a(new IllegalArgumentException(g(str))), IllegalArgumentException.class, "com.byted.broadcast.lite"));
    }

    private static void f(String str) {
        throw ((NullPointerException) ZeusTransformUtils.preCheckCast(a(new NullPointerException(g(str))), NullPointerException.class, "com.byted.broadcast.lite"));
    }

    private static String g(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static boolean a(Double d2, double d3) {
        return d2 != null && d2.doubleValue() == d3;
    }

    public static boolean a(Float f2, float f3) {
        return f2 != null && f2.floatValue() == f3;
    }

    public static boolean a(float f2, Float f3) {
        return f3 != null && f2 == f3.floatValue();
    }

    public static void c() {
        d("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static void d(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void a(int i, String str) {
        c();
    }

    private static <T extends Throwable> T a(T t) {
        return (T) a((Throwable) t, l.class.getName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T extends Throwable> T a(T t, String str) {
        StackTraceElement[] stackTrace = t.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        t.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
        return t;
    }
}
