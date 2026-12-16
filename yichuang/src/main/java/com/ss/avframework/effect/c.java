package com.ss.avframework.effect;

import android.util.Log;
import com.ss.avframework.effect.b;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: VideoEffectUtilsWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private static final Object[] j = new Object[0];
    private static c k;
    Class<?> a;
    Class<?> b;
    Method c;

    /* renamed from: d, reason: collision with root package name */
    Method f504d;

    /* renamed from: e, reason: collision with root package name */
    Class<?> f505e;

    /* renamed from: f, reason: collision with root package name */
    Method f506f;

    /* renamed from: g, reason: collision with root package name */
    Method f507g;
    Class<?> h;
    Method i;
    private final List<a> l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoEffectUtilsWrapper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a implements InvocationHandler {
        final /* synthetic */ c a;
        private b.a b;
        private WeakReference<Object> c;

        public a(c cVar, b.a aVar) {
            b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
            this.a = cVar;
            this.b = aVar2;
        }

        public boolean a(b.a aVar) {
            return ((b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite")) == this.b;
        }

        public void a(WeakReference<Object> weakReference) {
            this.c = weakReference;
        }

        public Object a() {
            return this.c.get();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getName().equals("onMessageReceived")) {
                AVLog.b("VideoEffectUtilsWrapper", "invoke method:" + method + " args " + objArr.length + " listener " + this.b);
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(objArr[0], Integer.class, "com.byted.broadcast.lite")).intValue();
                int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(objArr[1], Integer.class, "com.byted.broadcast.lite")).intValue();
                int intValue3 = ((Integer) ZeusTransformUtils.preCheckCast(objArr[2], Integer.class, "com.byted.broadcast.lite")).intValue();
                String str = objArr[3] == null ? "" : (String) ZeusTransformUtils.preCheckCast(objArr[3], String.class, "com.byted.broadcast.lite");
                b.a aVar = this.b;
                if (aVar != null) {
                    aVar.a(intValue, intValue2, intValue3, str);
                }
                return obj;
            }
            if (objArr == null) {
                objArr = c.j;
            }
            if (objArr.length == 0 && method.getName().equals("hashCode")) {
                return Integer.valueOf(hashCode());
            }
            if (objArr.length != 1 || !method.getName().equals("equals") || method.getParameterTypes()[0] != Object.class) {
                return (objArr.length == 0 && method.getName().equals("toString")) ? toString() : obj;
            }
            Object obj2 = objArr[0];
            if (obj2 == null) {
                return false;
            }
            if (obj == obj2) {
                return true;
            }
            return Boolean.valueOf(c.b(obj2, obj.getClass()) && equals(Proxy.getInvocationHandler(obj2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Object obj, Class<?> cls) {
        return ZeusTransformUtils.instanceOf(cls, obj) || (Proxy.isProxyClass(obj.getClass()) && Arrays.equals(obj.getClass().getInterfaces(), cls.getInterfaces()));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:9:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private c() {
        /*
            r8 = this;
            java.lang.String r0 = "VideoEffectUtilsWrapper"
            java.lang.String r1 = "com.byted.broadcast.lite"
            r8.<init>()
            com.ss.avframework.engine.MediaEngineFactory.a()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r8.l = r2
            r2 = 1
            r3 = 0
            java.lang.String r4 = "com.bef.effectsdk.message.MessageCenter"
            java.lang.Class r4 = com.volcengine.zeus.transform.ZeusTransformUtils.forName(r4, r1)     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            r8.a = r4     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.String r4 = "com.bef.effectsdk.AssetResourceFinder"
            java.lang.Class r4 = com.volcengine.zeus.transform.ZeusTransformUtils.forName(r4, r1)     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            r8.f505e = r4     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.String r5 = "createNativeResourceFinder"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.Class r7 = java.lang.Long.TYPE     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            r6[r3] = r7     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.reflect.Method r4 = r4.getMethod(r5, r6)     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            r8.f506f = r4     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.Class<?> r4 = r8.f505e     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.String r5 = "release"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.Class r7 = java.lang.Long.TYPE     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            r6[r3] = r7     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.reflect.Method r4 = r4.getMethod(r5, r6)     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            r8.f507g = r4     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.String r4 = "com.bef.effectsdk.EffectSDKUtils"
            java.lang.Class r4 = com.volcengine.zeus.transform.ZeusTransformUtils.forName(r4, r1)     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            r8.h = r4     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.String r4 = "com.bef.effectsdk.message.MessageCenter$Listener"
            java.lang.Class r1 = com.volcengine.zeus.transform.ZeusTransformUtils.forName(r4, r1)     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            r8.b = r1     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.Class<?> r4 = r8.a     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.String r5 = "addListener"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            r6[r3] = r1     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.reflect.Method r1 = r4.getMethod(r5, r6)     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            r8.c = r1     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.Class<?> r1 = r8.a     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.String r4 = "removeListener"
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.Class<?> r6 = r8.b     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            r5[r3] = r6     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.reflect.Method r1 = r1.getMethod(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            r8.f504d = r1     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.Class<?> r1 = r8.h     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.String r4 = "flushAlgorithmModelFiles"
            r5 = 2
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            r5[r3] = r6     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            r5[r2] = r6     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            java.lang.reflect.Method r1 = r1.getMethod(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            r8.i = r1     // Catch: java.lang.NoSuchMethodException -> L85 java.lang.ClassNotFoundException -> L8e
            goto L97
        L85:
            r1 = move-exception
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)
            com.ss.avframework.utils.AVLog.h(r0, r1)
            goto L96
        L8e:
            r1 = move-exception
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)
            com.ss.avframework.utils.AVLog.h(r0, r1)
        L96:
            r2 = 0
        L97:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Init EffectSDK class "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.ss.avframework.utils.AVLog.e(r0, r1)
            if (r2 != 0) goto Lbc
            r0 = 0
            r8.a = r0
            r8.f505e = r0
            r8.h = r0
            r8.f504d = r0
            r8.c = r0
            r8.b = r0
            r8.i = r0
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.effect.c.<init>():void");
    }

    public static c a() {
        if (k == null) {
            synchronized (c.class) {
                if (k == null) {
                    k = new c();
                }
            }
        }
        return k;
    }

    public static void a(b.a aVar) {
        a().c((b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite"));
    }

    private synchronized void c(b.a aVar) {
        a aVar2;
        Object newProxyInstance;
        b.a aVar3 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        AVLog.f("VideoEffectUtilsWrapper", "Add listener: " + aVar3);
        if (f(aVar3) != null) {
            AVLog.c("VideoEffectUtilsWrapper", "Already exist listener");
            return;
        }
        if (this.c != null && aVar3 != null && (newProxyInstance = Proxy.newProxyInstance(c.class.getClassLoader(), new Class[]{this.b}, (aVar2 = new a(this, aVar3)))) != null) {
            try {
                AVLog.e("VideoEffectUtilsWrapper", "Add listener " + newProxyInstance);
                this.c.invoke(null, newProxyInstance);
                aVar2.a(new WeakReference<>(newProxyInstance));
                synchronized (this.l) {
                    this.l.add(aVar2);
                }
            } catch (Throwable th) {
                AVLog.h("VideoEffectUtilsWrapper", "AddListener failed " + Log.getStackTraceString(th));
            }
        }
    }

    public static void b(b.a aVar) {
        a().d((b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite"));
    }

    private synchronized void d(b.a aVar) {
        a e2;
        b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        AVLog.e("VideoEffectUtilsWrapper", "Remove listener: " + aVar2);
        if (this.f504d != null && (e2 = e(aVar2)) != null) {
            try {
                AVLog.e("VideoEffectUtilsWrapper", "Remove listener " + e2.a());
                this.f504d.invoke(null, e2.a());
                e2.a((WeakReference<Object>) null);
            } catch (Throwable th) {
                AVLog.e("VideoEffectUtilsWrapper", "RemoveListener failed " + Log.getStackTraceString(th));
            }
        }
    }

    private a e(b.a aVar) {
        a f2 = f((b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite"));
        if (f2 != null) {
            synchronized (this.l) {
                this.l.remove(f2);
            }
        }
        return f2;
    }

    private a f(b.a aVar) {
        b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        synchronized (this.l) {
            Iterator<a> it = this.l.iterator();
            while (it.hasNext()) {
                a aVar3 = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
                if (aVar3.a(aVar2)) {
                    return aVar3;
                }
            }
            return null;
        }
    }

    public static List<String> b() {
        try {
            return (List) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.bef.effectsdk.EffectSDKBuildConfig", "com.byted.broadcast.lite").getMethod("getEffectLibs", new Class[0]).invoke(null, new Object[0]), List.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            com.ss.avframework.utils.b.a(6, "VideoEffectUtilsWrapper", Log.getStackTraceString(th), th);
            return null;
        }
    }
}
