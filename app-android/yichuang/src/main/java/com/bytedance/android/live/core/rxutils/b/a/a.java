package com.bytedance.android.live.core.rxutils.b.a;

import io.reactivex.Observable;
import io.reactivex.functions.Predicate;

/* compiled from: TakeUntilGenerator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> Observable<T> a(Observable<T> observable, final T t) {
        return observable.filter(new Predicate() { // from class: com.bytedance.android.live.core.rxutils.b.a.-$$Lambda$a$MH-RsTbrRIcu1cSXtv8cTj1yepI
            public final boolean test(Object obj) {
                boolean a2;
                a2 = a.a(t, obj);
                return a2;
            }
        }).take(1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(Object obj, Object obj2) throws Exception {
        return obj2.equals(obj);
    }
}
