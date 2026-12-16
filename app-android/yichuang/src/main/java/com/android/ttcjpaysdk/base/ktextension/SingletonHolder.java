package com.android.ttcjpaysdk.base.ktextension;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.k;

/* compiled from: SingletonExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u000b\u0010\u000e\u001a\u00028\u0000¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00028\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00028\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/android/ttcjpaysdk/base/ktextension/SingletonHolder;", "T", "", "creator", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "instanceNone", "getInstanceNone", "()Ljava/lang/Object;", "instanceNone$delegate", "Lkotlin/Lazy;", "instanceSyn", "getInstanceSyn", "instanceSyn$delegate", "getInstance", "getUnSafeInstance", "base-context_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class SingletonHolder<T> {
    static final /* synthetic */ h[] $$delegatedProperties = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(SingletonHolder.class), "instanceSyn", "getInstanceSyn()Ljava/lang/Object;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(SingletonHolder.class), "instanceNone", "getInstanceNone()Ljava/lang/Object;")), h.class, "com.byted.broadcast.lite")};
    private final Function0<T> creator;
    private final g instanceNone$delegate;
    private final g instanceSyn$delegate;

    private final T getInstanceNone() {
        g gVar = this.instanceNone$delegate;
        h hVar = $$delegatedProperties[1];
        return (T) gVar.a();
    }

    private final T getInstanceSyn() {
        g gVar = this.instanceSyn$delegate;
        h hVar = $$delegatedProperties[0];
        return (T) gVar.a();
    }

    public SingletonHolder(Function0<? extends T> function0) {
        Function0<T> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        l.d(function02, "creator");
        this.creator = function02;
        this.instanceSyn$delegate = kotlin.h.a(k.a, (Function0) ZeusTransformUtils.preCheckCast(new SingletonHolder$instanceSyn$2(this), Function0.class, "com.byted.broadcast.lite"));
        this.instanceNone$delegate = kotlin.h.a(k.c, (Function0) ZeusTransformUtils.preCheckCast(new SingletonHolder$instanceNone$2(this), Function0.class, "com.byted.broadcast.lite"));
    }

    public final T getInstance() {
        return getInstanceSyn();
    }

    public final T getUnSafeInstance() {
        return getInstanceNone();
    }
}
