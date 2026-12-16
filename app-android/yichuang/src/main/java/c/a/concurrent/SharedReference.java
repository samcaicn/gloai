package c.a.concurrent;

import kotlin.Metadata;

/* compiled from: SharedReference.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004J \u0010\u0007\u001a\u00020\b\"\u0004\b\u0001\u0010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\t0\u000bJ\u000b\u0010\f\u001a\u00028\u0000¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0005\u001a\u00028\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lbytekn/foundation/concurrent/SharedReference;", "V", "", "initialValue", "(Ljava/lang/Object;)V", "actualValue", "Ljava/lang/Object;", "access", "", "R", "block", "Lkotlin/Function1;", "get", "()Ljava/lang/Object;", "set", "value_", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SharedReference<V> {

    /* renamed from: a, reason: collision with root package name */
    private V f189a;

    public SharedReference(V v) {
        this.f189a = v;
    }

    public final V a() {
        return this.f189a;
    }

    public final void a(V v) {
        this.f189a = v;
    }
}
