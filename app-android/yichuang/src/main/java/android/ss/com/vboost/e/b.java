package android.ss.com.vboost.e;

import android.os.Build;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* compiled from: DoubleReflector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static Method f153a;

    /* renamed from: b, reason: collision with root package name */
    private static Method f154b;

    /* renamed from: c, reason: collision with root package name */
    private static Method f155c;
    private static Method d;

    static {
        try {
            f153a = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            f154b = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            f155c = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
            d = Class.class.getDeclaredMethod("forName", String.class);
        } catch (Throwable unused) {
        }
    }

    public static Method a(Class<?> cls, String str, Class<?>... clsArr) throws Exception {
        Method method;
        Method method2 = (Build.VERSION.SDK_INT < 29 || (method = f154b) == null) ? null : (Method) ZeusTransformUtils.preCheckCast(method.invoke(cls, str, clsArr), Method.class, "com.byted.broadcast.lite");
        return method2 == null ? cls.getDeclaredMethod(str, clsArr) : method2;
    }

    public static Constructor a(Class<?> cls, Class<?>... clsArr) throws Exception {
        Method method;
        Constructor constructor = (Build.VERSION.SDK_INT < 29 || (method = f155c) == null) ? null : (Constructor) ZeusTransformUtils.preCheckCast(method.invoke(cls, clsArr), Constructor.class, "com.byted.broadcast.lite");
        return constructor == null ? cls.getDeclaredConstructor(clsArr) : constructor;
    }

    public static Class<?> a(String str) throws Exception {
        Method method;
        Class<?> cls = null;
        if (Build.VERSION.SDK_INT >= 29 && (method = d) != null) {
            cls = (Class) ZeusTransformUtils.preCheckCast(method.invoke(null, str), Class.class, "com.byted.broadcast.lite");
        }
        return cls == null ? ZeusTransformUtils.forName(str, "com.byted.broadcast.lite") : cls;
    }
}
