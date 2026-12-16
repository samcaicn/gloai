package com.facebook.b;

import com.facebook.common.internal.k;

/* compiled from: DataSources.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    public static <T> c<T> a(Throwable th) {
        h k = h.k();
        k.a(th);
        return k;
    }

    public static <T> k<c<T>> b(final Throwable th) {
        return new k<c<T>>() { // from class: com.facebook.b.d.1
            @Override // com.facebook.common.internal.k
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public c<T> get() {
                return d.a(th);
            }
        };
    }
}
