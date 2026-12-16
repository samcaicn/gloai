package k.a.w;

import java.util.concurrent.Callable;
import k.a.m;

/* compiled from: Schedulers.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public static final m a;
    public static final m b;
    public static final m c;

    /* compiled from: Schedulers.java */
    /* renamed from: k.a.w.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class C0027a {
        public static final m a = new k.a.t.g.a();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class b implements Callable<m> {
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public m call() {
            return C0027a.a;
        }
    }

    /* compiled from: Schedulers.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class c implements Callable<m> {
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public m call() {
            return d.a;
        }
    }

    /* compiled from: Schedulers.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class d {
        public static final m a = new k.a.t.g.b();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class e {
        public static final m a = new k.a.t.g.c();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class f implements Callable<m> {
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public m call() {
            return e.a;
        }
    }

    /* compiled from: Schedulers.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class g {
        public static final m a = new k.a.t.g.f();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class h implements Callable<m> {
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public m call() {
            return g.a;
        }
    }

    static {
        k.a.v.a.h(new h());
        a = k.a.v.a.e(new b());
        b = k.a.v.a.f(new c());
        c = k.a.t.g.g.d();
        k.a.v.a.g(new f());
    }

    public static m a() {
        return k.a.v.a.p(a);
    }

    public static m b() {
        return k.a.v.a.r(b);
    }

    public static m c() {
        return c;
    }
}
