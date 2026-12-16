package com.bytedance.android.live.m;

import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.common.utility.reflect.ReflectException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: ProxyUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d {
    public static WeakHashMap<Object, Map<Class, Object>> a;

    public static <T> T a(Object obj, Class<T> cls) {
        if (a == null) {
            a = new WeakHashMap<>();
        }
        Map<Class, Object> map = (Map) ZeusTransformUtils.preCheckCast(a.get(obj), Map.class, "com.byted.broadcast.lite");
        if (map == null) {
            map = new HashMap<>();
            a.put(obj, map);
        }
        if (map.get(cls) == null) {
            map.put(cls, b(obj, cls));
        }
        return (T) map.get(cls);
    }

    private static <T> T b(Object obj, Class<T> cls) {
        if (obj == null) {
            return null;
        }
        return (T) Proxy.newProxyInstance(obj.getClass().getClassLoader(), new Class[]{cls}, new a(obj));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProxyUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a implements InvocationHandler {
        private Object a;

        public a(Object obj) {
            this.a = obj;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2 = this.a;
            if (obj2 == null) {
                return a(Reflect.wrapper(method.getReturnType()));
            }
            try {
                return Reflect.on(obj2).call(method.getName(), method.getParameterTypes(), objArr).get();
            } catch (ReflectException unused) {
                return a(Reflect.wrapper(method.getReturnType()));
            }
        }

        public Object a(Class cls) {
            if (cls == Boolean.class) {
                return false;
            }
            if (cls == Integer.class || cls == Short.class || cls == Byte.class) {
                return 0;
            }
            if (cls == Double.class) {
                return Double.valueOf(0.0d);
            }
            if (cls == Character.class) {
                return "";
            }
            if (cls == Long.class) {
                return 0L;
            }
            if (cls == Float.class) {
                return Float.valueOf(0.0f);
            }
            return null;
        }
    }
}
