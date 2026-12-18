package com.bytedance.android.live.core.rxutils.autodispose.b_;

import com.bytedance.android.live.core.rxutils.autodispose.ab;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.annotations.CheckReturnValue;

/* compiled from: LifecycleScopeProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface d<E> extends ab {
    @CheckReturnValue
    Observable<E> a();

    @CheckReturnValue
    a<E> b();

    E d();

    @Override // com.bytedance.android.live.core.rxutils.autodispose.ab
    CompletableSource requestScope();

    /* compiled from: LifecycleScopeProvider.java */
    /* renamed from: com.bytedance.android.live.core.rxutils.autodispose.b_.d$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final /* synthetic */ class CC {
    }
}
