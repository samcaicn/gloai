package com.bytedance.android.livesdk.utils.c;

import io.reactivex.Observable;
import io.reactivex.ObservableConverter;

/* compiled from: ObservableWapperConverter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c<T> implements ObservableConverter<T, b<T>> {
    public static <T> c<T> a() {
        return new c<>();
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public b<T> apply(Observable<T> observable) {
        return b.a(observable);
    }
}
