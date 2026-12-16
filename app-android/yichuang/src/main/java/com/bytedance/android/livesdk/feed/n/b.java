package com.bytedance.android.livesdk.feed.n;

import com.bytedance.android.livesdk.feed.n.b;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: FeedImplProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    private static volatile b a;
    private final Map<Class<?>, a<?>> b = new ConcurrentHashMap();

    private b() {
        a(com.bytedance.android.livesdk.feed.c.b.class, new com.bytedance.android.livesdk.feed.n.a());
        a(com.bytedance.android.livesdk.feed.g.a.class, new e());
        a(Gson.class, new com.bytedance.android.livesdk.feed.m.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T a(Class<T> cls) {
        return (T) a().b(cls);
    }

    /* compiled from: FeedImplProvider.java */
    /* renamed from: com.bytedance.android.livesdk.feed.n.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0104b<T> {
        a<T> setup(a<T> aVar);

        /* compiled from: FeedImplProvider.java */
        /* renamed from: com.bytedance.android.livesdk.feed.n.b$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a<R> {
            R a;
            boolean b;

            private a() {
            }

            public a<R> a(R r) {
                this.a = r;
                return this;
            }

            public a<R> a() {
                this.b = true;
                return this;
            }

            R b() {
                return this.a;
            }
        }
    }

    private static b a() {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b();
                }
            }
        }
        return a;
    }

    private <T> T b(Class<T> cls) {
        return (T) a((Class) cls, true);
    }

    private <T> T a(final Class<T> cls, boolean z) {
        a<T> c = c(cls);
        if (c == null) {
            if (!z) {
                return null;
            }
            c = a(cls, new InterfaceC0104b() { // from class: com.bytedance.android.livesdk.feed.n.-$$Lambda$b$BBZxBs0phD9sdd15Zp9g88OoVFk
                @Override // com.bytedance.android.livesdk.feed.n.b.InterfaceC0104b
                public final b.InterfaceC0104b.a setup(b.InterfaceC0104b.a aVar) {
                    b.InterfaceC0104b.a a2;
                    a2 = b.a(cls, aVar);
                    return a2;
                }
            });
        }
        InterfaceC0104b.a<T> upVar = ((a) c).a.setup(new InterfaceC0104b.a<>());
        if (!upVar.b) {
            return upVar.b();
        }
        if (((a) c).b == null) {
            synchronized (b.class) {
                if (((a) c).b == null) {
                    ((a) c).b = upVar.b();
                }
            }
        }
        return (T) ((a) c).b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC0104b.a a(Class cls, InterfaceC0104b.a aVar) {
        try {
            return aVar.a(cls.newInstance());
        } catch (IllegalAccessException unused) {
            throw new RuntimeException("Requested class isn't registered in FeedImplProvider and its nullary constructor isn't accessible: " + cls.getName() + ".\n Forgot to register in FeedImplProvider or FlavorImplProvider?");
        } catch (InstantiationException unused2) {
            throw new RuntimeException("Requested class isn't registered in FeedImplProvider and doesn't have public non-param constructor: " + cls.getName() + ".\n Forgot to register in FeedImplProvider or FlavorImplProvider?");
        }
    }

    private <T> a<T> a(Class<T> cls, InterfaceC0104b<T> interfaceC0104b) {
        a<T> aVar = new a<>((InterfaceC0104b) ZeusTransformUtils.wrapperContextForParams(interfaceC0104b, InterfaceC0104b.class, "com.byted.broadcast.lite"));
        this.b.put(cls, aVar);
        return aVar;
    }

    private <T> a<T> c(Class<T> cls) {
        return (a) ZeusTransformUtils.preCheckCast(this.b.get(cls), a.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FeedImplProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> {
        private InterfaceC0104b<T> a;
        private Object b;

        private a(InterfaceC0104b<T> interfaceC0104b) {
            this.a = (InterfaceC0104b) ZeusTransformUtils.wrapperContextForParams(interfaceC0104b, InterfaceC0104b.class, "com.byted.broadcast.lite");
        }
    }
}
