package com.bytedance.android.live.core.rxutils.autodispose;

import io.reactivex.CompletableConverter;
import io.reactivex.FlowableConverter;
import io.reactivex.MaybeConverter;
import io.reactivex.ObservableConverter;
import io.reactivex.SingleConverter;
import io.reactivex.parallel.ParallelFlowableConverter;

/* compiled from: AutoDisposeConverter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface f<T> extends CompletableConverter<t>, FlowableConverter<T, v<T>>, MaybeConverter<T, x<T>>, ObservableConverter<T, y<T>>, SingleConverter<T, ac<T>>, ParallelFlowableConverter<T, aa<T>> {
}
