package com.bytedance.android.livesdk.utils.c;

import io.reactivex.Single;
import io.reactivex.SingleConverter;

/* compiled from: SingleWrapperConverter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e<T> implements SingleConverter<T, d<T>> {
    public static <T> e<T> a() {
        return new e<>();
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public d<T> apply(Single<T> single) {
        return d.a(single);
    }
}
