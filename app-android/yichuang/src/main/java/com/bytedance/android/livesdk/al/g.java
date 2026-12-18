package com.bytedance.android.livesdk.al;

import com.bytedance.android.live.room.o;
import com.bytedance.android.livesdk.al.a;
import com.bytedance.android.livesdk.al.g;
import com.bytedance.android.livesdk.al.i;
import com.bytedance.android.livesdk.chatroom.record.LiveRecordService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.BroadcastToolbarConfig;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IBroadcastToolbarConfig;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IInteractGameToolbarConfig;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.InteractGameToolbarConfig;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.af;
import com.bytedance.android.livesdk.live.d.a_;
import com.bytedance.android.livesdk.schema.LiveActionHandlerImpl;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: LiveImplProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g {
    private static volatile g a;
    private final Map<Class<?>, a<?>> b = new ConcurrentHashMap();

    static /* synthetic */ a a(g gVar, Class cls, b bVar) {
        return gVar.a(cls, (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
    }

    private g() {
        a(Gson.class, new com.bytedance.android.livesdk.live.d.b());
        a(com.bytedance.android.livesdk.live.d.a_.class, new a.C0170a());
        a(o.class, new af.a());
        a(IBroadcastToolbarConfig.class, new BroadcastToolbarConfig.a());
        a(IInteractGameToolbarConfig.class, new InteractGameToolbarConfig.a());
        a(com.bytedance.android.livesdk.schema.interfaces.b.class, (b) new LiveActionHandlerImpl.a());
        a(glide.class, new i.a());
        a(ILiveRecordService.class, new LiveRecordService.a());
        ((i) ZeusTransformUtils.preCheckCast(c(glide.class), i.class, "com.byted.broadcast.lite")).a(new c());
        a(com.bytedance.android.livesdk.al.c.class, new a.C0040a());
        ((com.bytedance.android.livesdk.al.a) ZeusTransformUtils.preCheckCast(c(com.bytedance.android.livesdk.al.c.class), com.bytedance.android.livesdk.al.a.class, "com.byted.broadcast.lite")).a(new c());
    }

    public static <T> T a(Class<T> cls) {
        return (T) a().c(cls);
    }

    public static <T> T b(Class<T> cls) {
        return (T) a().d(cls);
    }

    /* compiled from: LiveImplProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b<T> {
        a<T> setup(a<T> aVar);

        /* compiled from: LiveImplProvider.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a<R> {
            volatile R a;
            volatile boolean b;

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

    /* compiled from: LiveImplProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c {
        private g a;

        private c(g gVar) {
            this.a = gVar;
        }

        public <T> a<T> a(Class<T> cls, b<T> bVar) {
            return g.a(this.a, cls, (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
        }
    }

    private static g a() {
        if (a == null) {
            synchronized (g.class) {
                if (a == null) {
                    a = new g();
                }
            }
        }
        return a;
    }

    private <T> T c(Class<T> cls) {
        return (T) a((Class) cls, true);
    }

    private <T> T d(Class<T> cls) {
        return (T) a((Class) cls, false);
    }

    private <T> T a(final Class<T> cls, boolean z) {
        a<T> e = e(cls);
        if (e == null) {
            if (!z) {
                return null;
            }
            e = b(cls, new b() { // from class: com.bytedance.android.livesdk.al.-$$Lambda$g$4Y_79sMMEOSA2GxscUWcgmVWvTo
                @Override // com.bytedance.android.livesdk.al.g.b
                public final g.b.a setup(g.b.a aVar) {
                    g.b.a a2;
                    a2 = g.a(cls, aVar);
                    return a2;
                }
            });
        }
        if (((a) e).b == null || !((a) e).b.b) {
            ((a) e).b = ((a) e).a.setup(new b.a<>());
        }
        if (((a) e).b.b) {
            if (((a) e).c == null) {
                synchronized (g.class) {
                    if (((a) e).c == null) {
                        ((a) e).c = ((a) e).b.b();
                    }
                }
            }
            return (T) ((a) e).c;
        }
        T t = (T) ((a) e).b.b();
        ((a) e).b = null;
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b.a a(Class cls, b.a aVar) {
        try {
            return aVar.a(cls.newInstance());
        } catch (IllegalAccessException unused) {
            throw new RuntimeException("Requested class isn't registered in LiveImplProvider and its nullary constructor isn't accessible: " + cls.getName() + ".\n Forgot to register in LiveImplProvider or FlavorImplProvider?");
        } catch (InstantiationException unused2) {
            throw new RuntimeException("Requested class isn't registered in LiveImplProvider and doesn't have public non-param constructor: " + cls.getName() + ".\n Forgot to register in LiveImplProvider or FlavorImplProvider?");
        }
    }

    private <T> a<T> a(Class<T> cls, b<T> bVar) {
        a<T> aVar = new a<>((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
        this.b.put(cls, aVar);
        return aVar;
    }

    private <T> a<T> b(Class<T> cls, b<T> bVar) {
        a<T> aVar = new a<>((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
        ((a) aVar).b = ((a) aVar).a.setup(new b.a<>());
        ((a) aVar).c = ((a) aVar).a.setup(((a) aVar).b).b();
        this.b.put(cls, aVar);
        return aVar;
    }

    private <T> a<T> e(Class<T> cls) {
        return (a) ZeusTransformUtils.preCheckCast(this.b.get(cls), a.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveImplProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> {
        private b<T> a;
        private b.a<T> b;
        private Object c;

        private a(b<T> bVar) {
            this.a = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        }
    }
}
