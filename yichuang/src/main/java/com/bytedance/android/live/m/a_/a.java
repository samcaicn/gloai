package com.bytedance.android.live.m.a_;

import com.bytedance.android.live.base.IService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: ServiceProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private final Map<Class<?>, b<?>> a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ServiceProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> {
        private InterfaceC0015a<T> a;
        private InterfaceC0015a.C0016a<T> b;
        private Object c;

        private b(InterfaceC0015a<T> interfaceC0015a) {
            this.a = (InterfaceC0015a) ZeusTransformUtils.wrapperContextForParams(interfaceC0015a, InterfaceC0015a.class, "com.byted.broadcast.lite");
        }
    }

    public static <T> void a(Class<T> cls, InterfaceC0015a<T> interfaceC0015a) {
        a().b(cls, (InterfaceC0015a) ZeusTransformUtils.wrapperContextForParams(interfaceC0015a, InterfaceC0015a.class, "com.byted.broadcast.lite"));
    }

    public static void a(InterfaceC0015a<IService> interfaceC0015a, Class... clsArr) {
        a().b((InterfaceC0015a<IService>) ZeusTransformUtils.wrapperContextForParams(interfaceC0015a, InterfaceC0015a.class, "com.byted.broadcast.lite"), clsArr);
    }

    public static <T> T a(Class<T> cls) {
        return (T) a().c(cls);
    }

    public static <T> boolean b(Class<T> cls) {
        return a().a.containsKey(cls);
    }

    private <T> void b(Class<T> cls, InterfaceC0015a<T> interfaceC0015a) {
        this.a.put(cls, new b<>((InterfaceC0015a) ZeusTransformUtils.wrapperContextForParams(interfaceC0015a, InterfaceC0015a.class, "com.byted.broadcast.lite")));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void b(InterfaceC0015a<IService> interfaceC0015a, Class... clsArr) {
        b bVar = new b((InterfaceC0015a) ZeusTransformUtils.wrapperContextForParams(interfaceC0015a, InterfaceC0015a.class, "com.byted.broadcast.lite"));
        for (Class cls : clsArr) {
            this.a.put(cls, bVar);
        }
    }

    private <T> T c(Class<T> cls) {
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.a.get(cls), b.class, "com.byted.broadcast.lite");
        if (bVar == null) {
            return null;
        }
        if (bVar.b == null) {
            bVar.b = bVar.a.setup(new InterfaceC0015a.C0016a<>());
        }
        if (bVar.c == null) {
            synchronized (a.class) {
                if (bVar.c == null) {
                    bVar.c = bVar.b.a();
                }
            }
        }
        return (T) bVar.c;
    }

    /* compiled from: ServiceProvider.java */
    /* renamed from: com.bytedance.android.live.m.a_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0015a<T> {
        C0016a<T> setup(C0016a<T> c0016a);

        /* compiled from: ServiceProvider.java */
        /* renamed from: com.bytedance.android.live.m.a_.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0016a<R> {
            volatile R a;

            private C0016a() {
            }

            public C0016a<R> a(R r) {
                this.a = r;
                return this;
            }

            R a() {
                return this.a;
            }
        }
    }

    private a() {
        this.a = new ConcurrentHashMap();
    }

    public static final a a() {
        return c.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ServiceProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c {
        private static final a a = new a();
    }
}
