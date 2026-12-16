package com.facebook.common.internal;

/* compiled from: Suppliers.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l {
    public static final k<Boolean> a = new k<Boolean>() { // from class: com.facebook.common.internal.l.2
        @Override // com.facebook.common.internal.k
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return true;
        }
    };
    public static final k<Boolean> b = new k<Boolean>() { // from class: com.facebook.common.internal.l.3
        @Override // com.facebook.common.internal.k
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return false;
        }
    };

    public static <T> k<T> a(final T t) {
        return new k<T>() { // from class: com.facebook.common.internal.l.1
            @Override // com.facebook.common.internal.k
            public T get() {
                return (T) t;
            }
        };
    }
}
