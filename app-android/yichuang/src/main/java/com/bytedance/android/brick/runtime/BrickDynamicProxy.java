package com.bytedance.android.brick.runtime;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BrickDynamicProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u0011J\"\u0010\u0012\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00052\u0006\u0010\u0010\u001a\u00020\u0006J\u001a\u0010\u0014\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0005J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0006R\u001e\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/brick/runtime/BrickDynamicProxy;", "", "()V", "handlers", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Ljava/lang/reflect/InvocationHandler;", "strictMode", "", "getStrictMode", "()Z", "setStrictMode", "(Z)V", "createInstance", "T", "apiClass", "handler", "(Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;", "registerHandler", "", "unregisterHandler", "brick-runtime"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.brick.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class BrickDynamicProxy {

    /* renamed from: a, reason: collision with root package name */
    public static final BrickDynamicProxy f1923a = new BrickDynamicProxy();

    /* renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap<Class<?>, InvocationHandler> f1924b = new ConcurrentHashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private static boolean f1925c;

    private BrickDynamicProxy() {
    }

    public static final /* synthetic */ ConcurrentHashMap a(BrickDynamicProxy brickDynamicProxy) {
        return f1924b;
    }

    public final void a(boolean z) {
        f1925c = z;
    }

    public final boolean a() {
        return f1925c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BrickDynamicProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u00032\u000e\u0010\u0004\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00060\u00062,\u0010\u0007\u001a(\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0014\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\b0\bH\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "T", "proxy", "method", "Ljava/lang/reflect/Method;", "args", "", "invoke", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.brick.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f1926a;

        a(Class cls) {
            this.f1926a = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            InvocationHandler invocationHandler = (InvocationHandler) ZeusTransformUtils.preCheckCast(BrickDynamicProxy.a(BrickDynamicProxy.f1923a).get(this.f1926a), InvocationHandler.class, "com.byted.broadcast.lite");
            if (invocationHandler != null) {
                return invocationHandler.invoke(obj, method, objArr);
            }
            if (BrickDynamicProxy.f1923a.a()) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Method called from DynamicProxy: " + method + ", please check!"), Throwable.class, "com.byted.broadcast.lite"));
            }
            return c.a(method);
        }
    }

    public static /* synthetic */ Object a(BrickDynamicProxy brickDynamicProxy, Class cls, InvocationHandler invocationHandler, int i, Object obj) {
        InvocationHandler invocationHandler2 = (InvocationHandler) ZeusTransformUtils.wrapperContextForParams(invocationHandler, InvocationHandler.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            invocationHandler2 = (InvocationHandler) ZeusTransformUtils.preCheckCast(new a(cls), InvocationHandler.class, "com.byted.broadcast.lite");
        }
        return brickDynamicProxy.a(cls, invocationHandler2);
    }

    public final <T> T a(Class<T> cls, InvocationHandler invocationHandler) {
        InvocationHandler invocationHandler2 = (InvocationHandler) ZeusTransformUtils.wrapperContextForParams(invocationHandler, InvocationHandler.class, "com.byted.broadcast.lite");
        l.d(cls, "apiClass");
        l.d(invocationHandler2, "handler");
        if (cls.isInterface()) {
            return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, invocationHandler2);
        }
        return null;
    }

    public final <T> void b(Class<T> cls, InvocationHandler invocationHandler) {
        InvocationHandler invocationHandler2 = (InvocationHandler) ZeusTransformUtils.wrapperContextForParams(invocationHandler, InvocationHandler.class, "com.byted.broadcast.lite");
        l.d(cls, "apiClass");
        l.d(invocationHandler2, "handler");
        ((Map) ZeusTransformUtils.preCheckCast(f1924b, Map.class, "com.byted.broadcast.lite")).put(cls, invocationHandler2);
    }
}
