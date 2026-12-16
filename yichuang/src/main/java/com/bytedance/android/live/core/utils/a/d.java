package com.bytedance.android.live.core.utils.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.NoSuchElementException;
import java.util.Objects;

/* compiled from: Optional.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class d<T> {

    /* renamed from: a, reason: collision with root package name */
    private static final d<?> f3599a = new d<>();

    /* renamed from: b, reason: collision with root package name */
    private final T f3600b;

    private d() {
        this.f3600b = null;
    }

    public static <T> d<T> a() {
        return (d<T>) f3599a;
    }

    private d(T t) {
        Objects.requireNonNull(t);
        this.f3600b = t;
    }

    public static <T> d<T> a(T t) {
        return new d<>(t);
    }

    public static <T> d<T> b(T t) {
        return t == null ? a() : a(t);
    }

    public T b() {
        T t = this.f3600b;
        if (t != null) {
            return t;
        }
        throw new NoSuchElementException("No value present");
    }

    public boolean c() {
        return this.f3600b != null;
    }

    public void a(a<? super T> aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        T t = this.f3600b;
        if (t != null) {
            aVar2.accept(t);
        }
    }

    public <U> d<U> a(b<? super T, ? extends U> bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        Objects.requireNonNull(bVar2);
        if (!c()) {
            return a();
        }
        return b(bVar2.apply(this.f3600b));
    }

    public T c(T t) {
        T t2 = this.f3600b;
        return t2 != null ? t2 : t;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, d.class)) {
            return false;
        }
        return c.a(this.f3600b, ((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite")).f3600b);
    }

    public int hashCode() {
        return c.a(this.f3600b);
    }

    public String toString() {
        T t = this.f3600b;
        return t != null ? String.format("Optional[%s]", t) : "Optional.empty";
    }
}
