package com.bytedance.android.live.core.rxutils.autodispose;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;

/* compiled from: AndroidLifecycleScopeProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a implements com.bytedance.android.live.core.rxutils.autodispose.b_.d<Lifecycle.Event> {

    /* renamed from: a, reason: collision with root package name */
    private static final com.bytedance.android.live.core.rxutils.autodispose.b_.a<Lifecycle.Event> f3412a = new com.bytedance.android.live.core.rxutils.autodispose.b_.a() { // from class: com.bytedance.android.live.core.rxutils.autodispose.-$$Lambda$a$5Fap79zk6GlzFaQwg0ymFmp90Mk
        @Override // com.bytedance.android.live.core.rxutils.autodispose.b_.a
        public final Object apply(Object obj) {
            Lifecycle.Event a2;
            a2 = a.a((Lifecycle.Event) obj);
            return a2;
        }
    };

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.android.live.core.rxutils.autodispose.b_.a<Lifecycle.Event> f3413b;

    /* renamed from: c, reason: collision with root package name */
    private final LifecycleEventsObservable f3414c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AndroidLifecycleScopeProvider.java */
    /* renamed from: com.bytedance.android.live.core.rxutils.autodispose.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3415a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            f3415a = iArr;
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3415a[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3415a[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3415a[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3415a[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3415a[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Lifecycle.Event a(Lifecycle.Event event) throws z {
        int i = AnonymousClass1.f3415a[event.ordinal()];
        if (i == 1) {
            return Lifecycle.Event.ON_DESTROY;
        }
        if (i == 2) {
            return Lifecycle.Event.ON_STOP;
        }
        if (i == 3) {
            return Lifecycle.Event.ON_PAUSE;
        }
        if (i == 4) {
            return Lifecycle.Event.ON_STOP;
        }
        throw new com.bytedance.android.live.core.rxutils.autodispose.b_.b("Lifecycle has ended! Last event was " + event);
    }

    public static a a(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        return a(((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite")).getLifecycle(), event);
    }

    public static a a(Lifecycle lifecycle, Lifecycle.Event event) {
        return a(lifecycle, new C0101a(event));
    }

    public static a a(Lifecycle lifecycle, com.bytedance.android.live.core.rxutils.autodispose.b_.a<Lifecycle.Event> aVar) {
        return new a(lifecycle, (com.bytedance.android.live.core.rxutils.autodispose.b_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.rxutils.autodispose.b_.a.class, "com.byted.broadcast.lite"));
    }

    private a(Lifecycle lifecycle, com.bytedance.android.live.core.rxutils.autodispose.b_.a<Lifecycle.Event> aVar) {
        com.bytedance.android.live.core.rxutils.autodispose.b_.a<Lifecycle.Event> aVar2 = (com.bytedance.android.live.core.rxutils.autodispose.b_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.rxutils.autodispose.b_.a.class, "com.byted.broadcast.lite");
        this.f3414c = new LifecycleEventsObservable(lifecycle);
        this.f3413b = aVar2;
    }

    @Override // com.bytedance.android.live.core.rxutils.autodispose.b_.d
    public Observable<Lifecycle.Event> a() {
        return this.f3414c;
    }

    @Override // com.bytedance.android.live.core.rxutils.autodispose.b_.d
    public com.bytedance.android.live.core.rxutils.autodispose.b_.a<Lifecycle.Event> b() {
        return this.f3413b;
    }

    @Override // com.bytedance.android.live.core.rxutils.autodispose.b_.d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Lifecycle.Event d() {
        this.f3414c.b();
        return this.f3414c.a();
    }

    @Override // com.bytedance.android.live.core.rxutils.autodispose.b_.d, com.bytedance.android.live.core.rxutils.autodispose.ab
    public CompletableSource requestScope() {
        return com.bytedance.android.live.core.rxutils.autodispose.b_.e.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AndroidLifecycleScopeProvider.java */
    /* renamed from: com.bytedance.android.live.core.rxutils.autodispose.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class C0101a implements com.bytedance.android.live.core.rxutils.autodispose.b_.a<Lifecycle.Event> {

        /* renamed from: a, reason: collision with root package name */
        private final Lifecycle.Event f3417a;

        @Override // com.bytedance.android.live.core.rxutils.autodispose.b_.a
        public /* synthetic */ Lifecycle.Event apply(Lifecycle.Event event) throws z {
            return a((Lifecycle.Event) ZeusTransformUtils.preCheckCast(event, Lifecycle.Event.class, "com.byted.broadcast.lite"));
        }

        C0101a(Lifecycle.Event event) {
            this.f3417a = event;
        }

        public Lifecycle.Event a(Lifecycle.Event event) throws z {
            return this.f3417a;
        }
    }
}
